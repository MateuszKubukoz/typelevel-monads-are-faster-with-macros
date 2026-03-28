//> using file ../src/typelevel.scala

package bench.matchtypes

import typelevel.*

// Some type-level functions to make things interesting
type Wrap[A] = TSome[A]
type Rewrap[A] = TSome[A]
type Id[A] = TSome[A]

@main def benchMatchTypes(): Unit =
  // --- Deep chains ---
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

  // Force reduction via summon
  summon[Chain1 =:= TSome[Int]]
  summon[Chain2 =:= TSome[Int]]
  summon[Chain3 =:= TSome[Int]]
  summon[Chain4 =:= TSome[Int]]
  summon[Chain5 =:= TSome[Int]]
  summon[Chain6 =:= TSome[Int]]
  summon[Chain7 =:= TSome[Int]]
  summon[Chain8 =:= TSome[Int]]
  summon[Chain9 =:= TSome[Int]]
  summon[Chain10 =:= TSome[Int]]
  summon[Chain11 =:= TSome[Int]]
  summon[Chain12 =:= TSome[Int]]
  summon[Chain13 =:= TSome[Int]]
  summon[Chain14 =:= TSome[Int]]
  summon[Chain15 =:= TSome[Int]]
  summon[Chain16 =:= TSome[Int]]
  summon[Chain17 =:= TSome[Int]]
  summon[Chain18 =:= TSome[Int]]
  summon[Chain19 =:= TSome[Int]]
  summon[Chain20 =:= TSome[Int]]
  summon[Chain21 =:= TSome[Int]]
  summon[Chain22 =:= TSome[Int]]
  summon[Chain23 =:= TSome[Int]]
  summon[Chain24 =:= TSome[Int]]
  summon[Chain25 =:= TSome[Int]]
  summon[Chain26 =:= TSome[Int]]
  summon[Chain27 =:= TSome[Int]]
  summon[Chain28 =:= TSome[Int]]
  summon[Chain29 =:= TSome[Int]]
  summon[Chain30 =:= TSome[Int]]

  // Associativity checks at various depths
  type F[A] = TSome[A]
  type G[A] = TSome[A]

  summon[FlatMap[FlatMap[Chain5, F], G] =:= FlatMap[Chain5, [A] =>> FlatMap[F[A], G]]]
  summon[FlatMap[FlatMap[Chain10, F], G] =:= FlatMap[Chain10, [A] =>> FlatMap[F[A], G]]]
  summon[FlatMap[FlatMap[Chain15, F], G] =:= FlatMap[Chain15, [A] =>> FlatMap[F[A], G]]]
  summon[FlatMap[FlatMap[Chain20, F], G] =:= FlatMap[Chain20, [A] =>> FlatMap[F[A], G]]]
  summon[FlatMap[FlatMap[Chain25, F], G] =:= FlatMap[Chain25, [A] =>> FlatMap[F[A], G]]]
  summon[FlatMap[FlatMap[Chain30, F], G] =:= FlatMap[Chain30, [A] =>> FlatMap[F[A], G]]]

  println("Match type benchmark compiled successfully")
