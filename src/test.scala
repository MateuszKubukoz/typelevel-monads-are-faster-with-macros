package typelevel

import typelevel.*

@main def test(): Unit =
  // --- Act 1: Basic match type reduction ---
  summon[FlatMap[TSome[Int], TSome] =:= TSome[Int]]     // ✅
  summon[FlatMap[TNone, TSome] =:= TNone]                // ✅
  summon[Pure[String] =:= TSome[String]]                 // ✅

  // --- Act 2: Law verification with summon ---
  type F[A] = TSome[A]
  type G[A] = TSome[A]

  // Left identity: flatMap(pure(a))(f) == f(a)
  summon[FlatMap[Pure[Int], F] =:= F[Int]]

  // Right identity: flatMap(m)(pure) == m
  summon[FlatMap[TSome[Int], Pure] =:= TSome[Int]]
  summon[FlatMap[TNone, Pure] =:= TNone]

  // --- Act 3: Macro reduction ---
  val x: TSome[Int] = MacroMonad.reduce[FlatMap[TSome[Int], TSome]]
  val y: TNone      = MacroMonad.reduce[FlatMap[TNone, TSome]]

  // Macro law verification
  // Left identity
  MacroMonad.proveLaw[
    FlatMap[Pure[Int], F],
    F[Int]
  ]

  // Right identity
  MacroMonad.proveLaw[
    FlatMap[TSome[Int], Pure],
    TSome[Int]
  ]

  // Associativity — the big one
  MacroMonad.proveLaw[
    FlatMap[FlatMap[TSome[Int], F], G],
    FlatMap[TSome[Int], [A] =>> FlatMap[F[A], G]]
  ]

  // --- Counter-examples: things that SHOULD NOT compile ---

  // TSome[Int] != TSome[String] — the macro should reject this
  scala.compiletime.testing.typeCheckErrors("""
    MacroMonad.proveLaw[TSome[Int], TSome[String]]
  """) match
    case errors if errors.nonEmpty =>
      assert(errors.exists(_.message.contains("Monad law violation")),
        s"Expected monad law violation error, got: ${errors.map(_.message)}")
    case _ =>
      throw AssertionError("Expected compile error for TSome[Int] vs TSome[String]")

  // TSome[Int] != TNone — obviously not equal
  scala.compiletime.testing.typeCheckErrors("""
    MacroMonad.proveLaw[TSome[Int], TNone]
  """) match
    case errors if errors.nonEmpty =>
      assert(errors.exists(_.message.contains("Monad law violation")),
        s"Expected monad law violation error, got: ${errors.map(_.message)}")
    case _ =>
      throw AssertionError("Expected compile error for TSome[Int] vs TNone")

  // A "bad monad" — flatMap that lies about associativity
  // FlatMap[TSome[Int], [A] =>> TNone] should give TNone, not TSome[Int]
  scala.compiletime.testing.typeCheckErrors("""
    MacroMonad.proveLaw[
      FlatMap[TSome[Int], [A] =>> TNone],
      TSome[Int]
    ]
  """) match
    case errors if errors.nonEmpty =>
      assert(errors.exists(_.message.contains("Monad law violation")),
        s"Expected monad law violation error, got: ${errors.map(_.message)}")
    case _ =>
      throw AssertionError("Expected compile error for TNone vs TSome[Int]")

  println("All type-level monad laws verified at compile time! 🎉")
  println("All counter-examples correctly rejected! 🚫")
