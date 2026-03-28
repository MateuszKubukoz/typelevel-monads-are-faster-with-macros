# Type-level monads in Scala 3, and why macros make them faster

A blogpost with compilable code and a reproducible benchmark.

Read the post: [type-level-monads-macro-go-brrr.md](type-level-monads-macro-go-brrr.md)

## Project structure

```
src/
  typelevel.scala       # TOption, TSome, TNone, Pure, FlatMap
  macromonad.scala      # MacroMonad.reduce, MacroMonad.proveLaw
  test.scala            # Law verification + compileError counter-examples
bench/
  bench-match-types.scala          # 30-deep chains, match types only
  bench-macros.scala               # 30-deep chains, macros from source
  bench-macros-precompiled.scala   # 30-deep chains, macros from jar
  stress-match.scala               # Composed functions, match types
  stress-macro.scala               # Composed functions, macros from source
  stress-macro-precompiled.scala   # Composed functions, macros from jar
  stress-match2.scala              # Peano recursive, match types
  stress-macro2.scala              # Peano recursive, macros from source
  stress-macro2-precompiled.scala  # Peano recursive, macros from jar
lib/                               # (generated) precompiled macro jar
benchmark.scala                    # Benchmark harness (50 warmup + 100 measured)
setup-bench.sh                     # Builds jar, verifies everything compiles
```

## Prerequisites

- [scala-cli](https://scala-cli.virtuslab.org/) 1.12+
- JDK 21+

## Running the tests

```bash
scala-cli run src/
```

This verifies all three monad laws via both `summon[=:=]` and `MacroMonad.proveLaw`, then checks that invalid claims are correctly rejected via `typeCheckErrors`.

## Running the benchmark

```bash
# 1. Build the precompiled jar and verify all targets
./setup-bench.sh

# 2. Run the benchmark (takes ~30 minutes)
scala-cli run benchmark.scala
```

The benchmark runs 9 compilation targets (3 test categories x 3 approaches) through 50 warmup rounds and 100 measured observations on a warm Bloop JVM. Results include mean, stddev, 95% CI, min, max, P50, and P99.

For meaningful results:
- Plug in your laptop (thermal throttling ruins everything)
- Close other heavy processes
- Don't touch the machine while it runs

## Results (M1 Pro, Scala 3.8.1)

```
30-deep chains       | match: 339.0 ms | macro(src): 408.5 ms | macro(jar): 330.7 ms | 1.03x
Composed fns         | match: 330.0 ms | macro(src): 393.6 ms | macro(jar): 320.6 ms | 1.03x
Peano recursive      | match: 331.3 ms | macro(src): 398.7 ms | macro(jar): 324.8 ms | 1.02x
```

Precompiled macros are ~3% faster than match types. We are off from the "100x" claim by approximately 97x.
