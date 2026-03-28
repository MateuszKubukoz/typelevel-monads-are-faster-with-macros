package typelevel

// Our type-level Option
sealed trait TOption
sealed trait TSome[A] extends TOption
sealed trait TNone extends TOption

// Pure: lift any type into our monad
type Pure[A] = TSome[A]

// FlatMap: the money shot
type FlatMap[M <: TOption, F[_] <: TOption] <: TOption = M match
  case TSome[a] => F[a]
  case TNone    => TNone
