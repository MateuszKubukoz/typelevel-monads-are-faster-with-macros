//> using jar ../lib/typelevel-monads.jar

package bench.macrosprecompiled

import typelevel.*

@main def benchMacrosPrecompiled(): Unit =
  // Some type-level functions
  type Wrap[A] = TSome[A]
  type Rewrap[A] = TSome[A]
  type Id[A] = TSome[A]

  // --- Deep chains (same as match type bench) ---
  type Chain1 = FlatMap[TSome[Int], Wrap]
  type Chain2 = FlatMap[FlatMap[TSome[Int], Wrap], Rewrap]
  type Chain3 = FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id]
  type Chain4 = FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap]
  type Chain5 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap]
  type Chain6 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id]
  type Chain7 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap]
  type Chain8 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap]
  type Chain9 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id]
  type Chain10 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap]
  type Chain11 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap]
  type Chain12 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id]
  type Chain13 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap]
  type Chain14 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap]
  type Chain15 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id]
  type Chain16 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap]
  type Chain17 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap]
  type Chain18 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id]
  type Chain19 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap]
  type Chain20 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap]
  type Chain21 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id]
  type Chain22 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap]
  type Chain23 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap]
  type Chain24 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id]
  type Chain25 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap]
  type Chain26 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap]
  type Chain27 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id]
  type Chain28 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap]
  type Chain29 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap]
  type Chain30 = FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[FlatMap[TSome[Int], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id], Wrap], Rewrap], Id]

  // Force reduction via macro
  MacroMonad.proveLaw[Chain1, TSome[Int]]
  MacroMonad.proveLaw[Chain2, TSome[Int]]
  MacroMonad.proveLaw[Chain3, TSome[Int]]
  MacroMonad.proveLaw[Chain4, TSome[Int]]
  MacroMonad.proveLaw[Chain5, TSome[Int]]
  MacroMonad.proveLaw[Chain6, TSome[Int]]
  MacroMonad.proveLaw[Chain7, TSome[Int]]
  MacroMonad.proveLaw[Chain8, TSome[Int]]
  MacroMonad.proveLaw[Chain9, TSome[Int]]
  MacroMonad.proveLaw[Chain10, TSome[Int]]
  MacroMonad.proveLaw[Chain11, TSome[Int]]
  MacroMonad.proveLaw[Chain12, TSome[Int]]
  MacroMonad.proveLaw[Chain13, TSome[Int]]
  MacroMonad.proveLaw[Chain14, TSome[Int]]
  MacroMonad.proveLaw[Chain15, TSome[Int]]
  MacroMonad.proveLaw[Chain16, TSome[Int]]
  MacroMonad.proveLaw[Chain17, TSome[Int]]
  MacroMonad.proveLaw[Chain18, TSome[Int]]
  MacroMonad.proveLaw[Chain19, TSome[Int]]
  MacroMonad.proveLaw[Chain20, TSome[Int]]
  MacroMonad.proveLaw[Chain21, TSome[Int]]
  MacroMonad.proveLaw[Chain22, TSome[Int]]
  MacroMonad.proveLaw[Chain23, TSome[Int]]
  MacroMonad.proveLaw[Chain24, TSome[Int]]
  MacroMonad.proveLaw[Chain25, TSome[Int]]
  MacroMonad.proveLaw[Chain26, TSome[Int]]
  MacroMonad.proveLaw[Chain27, TSome[Int]]
  MacroMonad.proveLaw[Chain28, TSome[Int]]
  MacroMonad.proveLaw[Chain29, TSome[Int]]
  MacroMonad.proveLaw[Chain30, TSome[Int]]

  // Associativity checks at various depths
  type F[A] = TSome[A]
  type G[A] = TSome[A]

  MacroMonad.proveLaw[FlatMap[FlatMap[Chain5, F], G], FlatMap[Chain5, [A] =>> FlatMap[F[A], G]]]
  MacroMonad.proveLaw[FlatMap[FlatMap[Chain10, F], G], FlatMap[Chain10, [A] =>> FlatMap[F[A], G]]]
  MacroMonad.proveLaw[FlatMap[FlatMap[Chain15, F], G], FlatMap[Chain15, [A] =>> FlatMap[F[A], G]]]
  MacroMonad.proveLaw[FlatMap[FlatMap[Chain20, F], G], FlatMap[Chain20, [A] =>> FlatMap[F[A], G]]]
  MacroMonad.proveLaw[FlatMap[FlatMap[Chain25, F], G], FlatMap[Chain25, [A] =>> FlatMap[F[A], G]]]
  MacroMonad.proveLaw[FlatMap[FlatMap[Chain30, F], G], FlatMap[Chain30, [A] =>> FlatMap[F[A], G]]]

  println("Macro benchmark (precompiled) compiled successfully")
