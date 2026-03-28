//> using file ../src/typelevel.scala
//> using file ../src/macromonad.scala

package bench.stressmacro

import typelevel.*

type Wrap[A] = TSome[A]

// Composing type-level functions via FlatMap — each builds on the last
type F1[A] = TSome[A]
type F2[A] = FlatMap[F1[A], F1]
type F3[A] = FlatMap[F2[A], F1]
type F4[A] = FlatMap[F3[A], F1]
type F5[A] = FlatMap[F4[A], F1]
type F6[A] = FlatMap[F5[A], F1]
type F7[A] = FlatMap[F6[A], F1]
type F8[A] = FlatMap[F7[A], F1]
type F9[A] = FlatMap[F8[A], F1]
type F10[A] = FlatMap[F9[A], F1]

@main def stressMacro(): Unit =
  // Basic reduction — macro style
  MacroMonad.proveLaw[F10[Int], TSome[Int]]

  // Nested associativity with composed functions
  MacroMonad.proveLaw[FlatMap[FlatMap[TSome[Int], F5], F5], FlatMap[TSome[Int], [A] =>> FlatMap[F5[A], F5]]]
  MacroMonad.proveLaw[FlatMap[FlatMap[TSome[Int], F10], F10], FlatMap[TSome[Int], [A] =>> FlatMap[F10[A], F10]]]

  println("Stress macro test passed")
