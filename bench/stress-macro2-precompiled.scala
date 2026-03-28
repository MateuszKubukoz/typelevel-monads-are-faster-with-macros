//> using jar ../lib/typelevel-monads.jar

package bench.stressmacro2pre

import typelevel.*

// Peano naturals
sealed trait Nat
sealed trait Zero extends Nat
sealed trait Succ[N <: Nat] extends Nat

type _0 = Zero
type _1 = Succ[_0]
type _2 = Succ[_1]
type _3 = Succ[_2]
type _4 = Succ[_3]
type _5 = Succ[_4]
type _10 = Succ[Succ[Succ[Succ[Succ[_5]]]]]

// Recursive type-level FlatMap chain using Peano depth
type DeepChain[N <: Nat, A] <: TOption = N match
  case Zero    => TSome[A]
  case Succ[n] => FlatMap[DeepChain[n, A], TSome]

@main def stressMacro2Precompiled(): Unit =
  // Macro-powered reduction of Peano-recursive FlatMap chains
  MacroMonad.proveLaw[DeepChain[_1, Int], TSome[Int]]
  MacroMonad.proveLaw[DeepChain[_2, Int], TSome[Int]]
  MacroMonad.proveLaw[DeepChain[_3, Int], TSome[Int]]
  MacroMonad.proveLaw[DeepChain[_5, Int], TSome[Int]]
  MacroMonad.proveLaw[DeepChain[_10, Int], TSome[Int]]

  println("Stress macro 2 (precompiled) test passed")
