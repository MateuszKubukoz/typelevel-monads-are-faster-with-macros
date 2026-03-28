package typelevel

import scala.quoted.*

object MacroMonad:

  // The nuclear option: manually reduce type-level monadic expressions
  transparent inline def reduce[M <: TOption]: Any = ${ reduceImpl[M] }

  private def normalize(using q: Quotes)(tpe: q.reflect.TypeRepr): q.reflect.TypeRepr =
    import q.reflect.*
    val tSome = TypeRepr.of[TSome].typeSymbol
    val tNone = TypeRepr.of[TNone]

    tpe.dealias.simplified match
      // TSome[x] is already in normal form
      case applied @ AppliedType(tycon, List(inner))
        if tycon.typeSymbol == tSome =>
          AppliedType(tycon, List(normalize(inner)))

      // TNone is already in normal form
      case t if t <:< tNone => tNone

      // FlatMap[M, F] — do the reduction ourselves
      case AppliedType(tycon, List(m, f))
        if tycon.typeSymbol.name == "FlatMap" =>
          val normM = normalize(m)
          normM.dealias match
            case AppliedType(tc, List(inner)) if tc.typeSymbol == tSome =>
              // TSome[a].flatMap(f) => f(a) — then normalize the result
              val fApplied = f match
                case tl: TypeLambda =>
                  // If F is a type lambda [X] =>> ..., apply it
                  tl.appliedTo(List(inner))
                case other =>
                  other.appliedTo(inner)
              normalize(fApplied)
            case t if t <:< tNone =>
              // TNone.flatMap(f) => TNone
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

  // Prove two type-level expressions are equal by reducing both
  // and comparing. Emits a compile error if they differ.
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
