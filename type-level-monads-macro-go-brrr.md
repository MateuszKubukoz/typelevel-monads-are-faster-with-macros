# Type-level monads in Scala 3, and why macros make them faster

It is a truth universally acknowledged that a Scala developer in possession of a match type must be in want of a monad. I'm going to build one, verify its laws at compile time, and then — because I am who I am — I'm going to make it faster with macros and benchmark it on a warm Bloop with 100 observations and Student's t-distribution confidence intervals.

If this sounds like overkill, you may not have been to Scalar recently enough.

## The type-level Option

We need a type to be monadic over. `Option` is the simplest thing that could possibly work:

```scala
package typelevel

sealed trait TOption
sealed trait TSome[A] extends TOption
sealed trait TNone extends TOption
```

Now, `pure` and `flatMap`. At the type level these are just type-level functions — match types:

```scala
type Pure[A] = TSome[A]

type FlatMap[M <: TOption, F[_] <: TOption] <: TOption = M match
  case TSome[a] => F[a]
  case TNone    => TNone
```

Does it work?

```scala
summon[FlatMap[TSome[Int], TSome] =:= TSome[Int]]
summon[FlatMap[TNone, TSome] =:= TNone]
summon[Pure[String] =:= TSome[String]]
```

It does. We have type-level monadic operations. Let's move on before anyone asks why.

## The laws

A monad without laws is just a type constructor with aspirations. Let's verify the three laws.

**Left identity:** `flatMap(pure(a), f) == f(a)`

```scala
type F[A] = TSome[A]

summon[FlatMap[Pure[Int], F] =:= F[Int]]
```

**Right identity:** `flatMap(m, pure) == m`

```scala
summon[FlatMap[TSome[Int], Pure] =:= TSome[Int]]
summon[FlatMap[TNone, Pure] =:= TNone]
```

**Associativity:** `flatMap(flatMap(m, f), g) == flatMap(m, a => flatMap(f(a), g))`

```scala
type G[A] = TSome[A]

summon[
  FlatMap[FlatMap[TSome[Int], F], G]
    =:=
  FlatMap[TSome[Int], [A] =>> FlatMap[F[A], G]]
]
```

This all compiles. The match type reducer handles it. I expected associativity to be the one where it falls over — nested match type reduction is, shall we say, *aspirationally* confluent — but no, it just works. We'll come back to this.

## The macro reducer

Here's the thing though: the fact that it works *today*, on *this* compiler version, for *these* types, doesn't mean it will keep working. Match type reduction is iterative. The compiler unfolds one layer, checks bounds, unfolds the next, checks again. For deeply nested `FlatMap` chains this can be slow, or it can simply give up after hitting the recursion limit.

What if we just... did the reduction ourselves? At compile time. In a macro. One pass, direct evaluation, hand the compiler back the final type.

```scala
package typelevel

import scala.quoted.*

object MacroMonad:

  transparent inline def reduce[M <: TOption]: Any = ${ reduceImpl[M] }

  private def normalize(using q: Quotes)(tpe: q.reflect.TypeRepr): q.reflect.TypeRepr =
    import q.reflect.*
    val tSome = TypeRepr.of[TSome].typeSymbol
    val tNone = TypeRepr.of[TNone]

    tpe.dealias.simplified match
      case applied @ AppliedType(tycon, List(inner))
        if tycon.typeSymbol == tSome =>
          AppliedType(tycon, List(normalize(inner)))

      case t if t <:< tNone => tNone

      case AppliedType(tycon, List(m, f))
        if tycon.typeSymbol.name == "FlatMap" =>
          val normM = normalize(m)
          normM.dealias match
            case AppliedType(tc, List(inner)) if tc.typeSymbol == tSome =>
              val fApplied = f match
                case tl: TypeLambda =>
                  tl.appliedTo(List(inner))
                case other =>
                  other.appliedTo(inner)
              normalize(fApplied)
            case t if t <:< tNone =>
              tNone
            case other =>
              report.errorAndAbort(
                s"Cannot reduce type-level flatMap: stuck on ${other.show}"
              )

      case other => other

  private def reduceImpl[M <: TOption : Type](using q: Quotes): Expr[Any] =
    import q.reflect.*
    val result = normalize(TypeRepr.of[M])
    result.asType match
      case '[t] => '{ null.asInstanceOf[t] }
```

We pattern match on the `TypeRepr`. When we see `FlatMap[TSome[a], f]`, we apply `f` to `a` and keep reducing. When we see `FlatMap[TNone, _]`, we short-circuit. Everything else is already in normal form.

We're writing an interpreter for a type-level language, hosted inside the macro system, which runs at compile time, to produce types that the compiler then type-checks. It's turtles all the way down, but each individual turtle is very simple.

## Proving laws, rejecting violations

Reducing is only half the fun. We also want to *prove* the monad laws — compute both sides, compare, emit a compile error if they differ:

```scala
  inline def proveLaw[L <: TOption, R <: TOption]: Unit =
    ${ proveLawImpl[L, R] }

  private def proveLawImpl[L <: TOption : Type, R <: TOption : Type](
    using q: Quotes
  ): Expr[Unit] =
    import q.reflect.*

    val left  = normalize(TypeRepr.of[L])
    val right = normalize(TypeRepr.of[R])

    if left =:= right then
      '{ () }
    else
      report.errorAndAbort(
        s"""|Monad law violation!
            |  Left side reduced to:  ${left.show}
            |  Right side reduced to: ${right.show}
            |  These are not the same type. The monad is a lie.
            |""".stripMargin
      )
```

If it compiles, it's proven. If it doesn't, you get told exactly why.

```scala
type F[A] = TSome[A]
type G[A] = TSome[A]

// Left identity
MacroMonad.proveLaw[FlatMap[Pure[Int], F], F[Int]]

// Right identity
MacroMonad.proveLaw[FlatMap[TSome[Int], Pure], TSome[Int]]

// Associativity
MacroMonad.proveLaw[
  FlatMap[FlatMap[TSome[Int], F], G],
  FlatMap[TSome[Int], [A] =>> FlatMap[F[A], G]]
]
```

And just as importantly, we can verify that the macro *rejects* things it should reject. This is the type-level equivalent of testing your error paths, and I genuinely think `typeCheckErrors` is underrated for this:

```scala
// TSome[Int] != TSome[String]
scala.compiletime.testing.typeCheckErrors("""
  MacroMonad.proveLaw[TSome[Int], TSome[String]]
""") match
  case errors if errors.nonEmpty =>
    assert(errors.exists(_.message.contains("Monad law violation")))
  case _ =>
    throw AssertionError("Expected compile error")

// FlatMap[TSome[Int], [A] =>> TNone] is TNone, not TSome[Int]
scala.compiletime.testing.typeCheckErrors("""
  MacroMonad.proveLaw[
    FlatMap[TSome[Int], [A] =>> TNone],
    TSome[Int]
  ]
""") match
  case errors if errors.nonEmpty =>
    assert(errors.exists(_.message.contains("Monad law violation")))
  case _ =>
    throw AssertionError("Expected compile error")
```

All of this compiles and runs. The proofs work. The counter-examples are rejected.

## The benchmark

Now for the part you're actually here for. The claim is that macros should be faster. The reasoning is sound: direct tree traversal in O(n) vs iterative match type reduction with re-checking at each step. The question is whether it holds up empirically.

I built a proper benchmark. Three test categories, each exercising different patterns of type-level computation:

- **30-deep FlatMap chains** with associativity checks at depths 5, 10, 15, 20, 25, 30
- **Composed type-level functions** (F1 through F10, each built from nested FlatMap of the previous)
- **Peano-recursive chains** (type-level natural numbers driving FlatMap depth via a recursive match type)

Each category tested three ways: pure match types via `summon`, macros compiled from source, and macros from a pre-compiled jar. I used scala-cli with Bloop (warm JVM, no `--server=false`). 50 warmup rounds. 100 measured observations with a clean before each compilation. Student's t-distribution for 95% confidence intervals.

The pre-compiled jar variant matters because that's what real-world usage looks like — you publish the macro library, users depend on the jar, they only pay for expansion. Benchmarking macros from source unfairly penalizes them with the cost of compiling the macro implementation itself, which happens once per library release, not once per downstream compile.

Here are the results:

```
====================================================================================================
  TYPE-LEVEL MONADS BENCHMARK REPORT
====================================================================================================

Target                                         Mean (ms)     StdDev                 95% CI
----------------------------------------------------------------------------------------------
30-deep chains / match types                       339.0       19.9         [335.1, 343.0]
30-deep chains / macros (from source)              408.5       28.6         [402.8, 414.1]
30-deep chains / macros (precompiled)              330.7       22.1         [326.3, 335.1]
  --> precompiled macro is 1.03x FASTER than match types

Composed fns / match types                         330.0       18.7         [326.3, 333.7]
Composed fns / macros (from source)                393.6       28.0         [388.0, 399.1]
Composed fns / macros (precompiled)                320.6       20.2         [316.6, 324.7]
  --> precompiled macro is 1.03x FASTER than match types

Peano recursive / match types                      331.3       19.1         [327.5, 335.1]
Peano recursive / macros (from source)             398.7       27.2         [393.3, 404.1]
Peano recursive / macros (precompiled)             324.8       20.3         [320.8, 328.9]
  --> precompiled macro is 1.02x FASTER than match types

====================================================================================================
  SUMMARY
====================================================================================================
  30-deep chains       | match: 339.0 ms | macro(src): 408.5 ms | macro(jar): 330.7 ms
  Composed fns         | match: 330.0 ms | macro(src): 393.6 ms | macro(jar): 320.6 ms
  Peano recursive      | match: 331.3 ms | macro(src): 398.7 ms | macro(jar): 324.8 ms

  M1 Pro, plugged in. scala-cli 1.12.2, Scala 3.8.1, Bloop (warm JVM).
  100 observations per target after 50 warmup rounds.
  95% confidence intervals via Student's t-distribution.
```

Three things jump out.

**Macros from source are ~20% slower.** This is expected. Macros need to be compiled before the code that uses them — two compilation phases instead of one. If you're vendoring the macro source into your project, you're paying for this on every compile. Don't do that.

**Pre-compiled macros are ~3% faster.** The confidence intervals don't overlap, so this is statistically significant. When the macro library is a jar on the classpath — as it would be in any real usage — the user's code only pays for macro expansion. One tree walk. The match type reducer, meanwhile, has to iteratively unfold and re-check at every step.

**The speedup is 1.03x, not 100x.** We are off by approximately 97x. In our defense, the match type reducer in Scala 3.8.1 is annoyingly competent. We threw 30-deep chains at it. Composed functions. Peano recursion. Associativity proofs. It reduced all of them without complaint. We genuinely tried to make it fail, and it wouldn't.

The asymptotic argument is real — O(n) direct evaluation will eventually beat iterative reduction with backtracking — but for practical type depths, the constant factors dominate. You'd probably need chains of several hundred FlatMaps before the difference becomes dramatic, and at that point you have other problems, most of them social.

## What I actually learned

I set out to prove that macros make type-level monads 100x faster. What I actually proved is that Martin and his team are, unfortunately for my narrative, too competent.

The macros *are* faster, but only when published as a library, and only by 3%. The real value of the macro approach isn't speed — it's control. You own the reduction strategy. You can normalize associativity chains that the compiler might not. You get better error messages when things go wrong. And you can verify both positive *and* negative cases with `typeCheckErrors`.

Should you do any of this in production? No.

Should you do this in a Scalar talk? You probably should, yes.

- Yours truly
  Mateusz Kubukoz


---

*All code is compilable via scala-cli. The benchmark script, all 9 test targets, and the macro library are available as standalone files. Run at your own risk and sanity.*

*Dedicated to the mass shared delusion that is type-level programming.*

*This is* _obviously_ *and* _trivially_ *a joke.*

_P.S. Next time I'll do an IO monad and you can't stop me._
