//> using scala 3.8.1
//> using dep "org.apache.commons:commons-math3:3.6.1"


import scala.sys.process.*
import org.apache.commons.math3.stat.descriptive.DescriptiveStatistics
import org.apache.commons.math3.distribution.TDistribution

case class BenchTarget(name: String, file: String)

val targets = List(
  BenchTarget("30-deep chains / match types",           "bench/bench-match-types.scala"),
  BenchTarget("30-deep chains / macros (from source)",  "bench/bench-macros.scala"),
  BenchTarget("30-deep chains / macros (precompiled)",  "bench/bench-macros-precompiled.scala"),
  BenchTarget("Composed fns / match types",             "bench/stress-match.scala"),
  BenchTarget("Composed fns / macros (from source)",    "bench/stress-macro.scala"),
  BenchTarget("Composed fns / macros (precompiled)",    "bench/stress-macro-precompiled.scala"),
  BenchTarget("Peano recursive / match types",          "bench/stress-match2.scala"),
  BenchTarget("Peano recursive / macros (from source)", "bench/stress-macro2.scala"),
  BenchTarget("Peano recursive / macros (precompiled)", "bench/stress-macro2-precompiled.scala"),
)

def clean(file: String): Unit =
  Seq("scala-cli", "clean", file).!!
  ()

def compile(file: String): Unit =
  Seq("scala-cli", "compile", file).!!
  ()

def timedCompile(file: String): Double =
  val start = System.nanoTime()
  compile(file)
  val end = System.nanoTime()
  (end - start) / 1_000_000.0 // ms

def warmUp(warmupRuns: Int): Unit =
  println(s"=== WARMUP PHASE: $warmupRuns rounds ===")
  for i <- 1 to warmupRuns do
    if i % 10 == 0 || i == 1 then print(s"  warmup $i/$warmupRuns...")
    for t <- targets do
      clean(t.file)
      compile(t.file)
    if i % 10 == 0 || i == 1 then println(" done")

def benchmark(runs: Int): Map[String, DescriptiveStatistics] =
  println(s"\n=== BENCHMARK PHASE: $runs runs per target ===")
  val stats = targets.map(t => t.name -> new DescriptiveStatistics()).toMap

  for i <- 1 to runs do
    if i % 10 == 0 || i == 1 then print(s"  run $i/$runs...")
    for t <- targets do
      clean(t.file)
      val ms = timedCompile(t.file)
      stats(t.name).addValue(ms)
    if i % 10 == 0 || i == 1 then println(" done")

  stats

def confidenceInterval(stats: DescriptiveStatistics, confidence: Double = 0.95): (Double, Double) =
  val n = stats.getN
  val mean = stats.getMean
  val stdErr = stats.getStandardDeviation / Math.sqrt(n.toDouble)
  val tDist = new TDistribution(n.toDouble - 1)
  val tValue = tDist.inverseCumulativeProbability(1.0 - (1.0 - confidence) / 2.0)
  val margin = tValue * stdErr
  (mean - margin, mean + margin)

def report(stats: Map[String, DescriptiveStatistics]): Unit =
  println("\n" + "=" * 100)
  println("  TYPE-LEVEL MONADS BENCHMARK REPORT")
  println("  \"You might have probably had an idea about possibility of monads on the type level")
  println("   but what you didn't know is that you can use macros to make them 100x faster\"")
  println("=" * 100)

  val header = "%-45s %10s %10s %22s %10s %10s %10s %10s".format(
    "Target", "Mean (ms)", "StdDev", "95% CI", "Min", "Max", "P50", "P99"
  )
  println(s"\n$header")
  println("-" * header.length)

  // Group by test category for comparison
  val groups = List(
    ("30-deep chains", List(
      "30-deep chains / match types",
      "30-deep chains / macros (from source)",
      "30-deep chains / macros (precompiled)"
    )),
    ("Composed fns", List(
      "Composed fns / match types",
      "Composed fns / macros (from source)",
      "Composed fns / macros (precompiled)"
    )),
    ("Peano recursive", List(
      "Peano recursive / match types",
      "Peano recursive / macros (from source)",
      "Peano recursive / macros (precompiled)"
    ))
  )

  for (groupName, names) <- groups do
    for name <- names do
      val s = stats(name)
      val (ciLo, ciHi) = confidenceInterval(s)
      val ci = "[%.1f, %.1f]".format(ciLo, ciHi)
      println("%-45s %10.1f %10.1f %22s %10.1f %10.1f %10.1f %10.1f".format(
        name, s.getMean, s.getStandardDeviation, ci, s.getMin, s.getMax, s.getPercentile(50), s.getPercentile(99)
      ))
    // Print speedup comparison
    val matchStats = stats(names.head)
    val precompiledStats = stats(names.last)
    val speedup = matchStats.getMean / precompiledStats.getMean
    val direction = if speedup > 1 then "FASTER" else "SLOWER"
    println("  --> precompiled macro is %.2fx %s than match types".format(speedup, direction))
    println()

  // Overall summary
  println("=" * 100)
  println("  SUMMARY")
  println("=" * 100)
  for (groupName, names) <- groups do
    val matchMean = stats(names.head).getMean
    val srcMean = stats(names(1)).getMean
    val preMean = stats(names.last).getMean
    val preVsMatch = matchMean / preMean
    val preVsSrc = srcMean / preMean
    println("  %-20s | match: %7.1f ms | macro(src): %7.1f ms | macro(jar): %7.1f ms | jar vs match: %.2fx | jar vs src: %.2fx".format(
      groupName, matchMean, srcMean, preMean, preVsMatch, preVsSrc
    ))

  println()
  println("  Methodology: scala-cli with bloop (warm JVM), clean before each compile.")
  println(s"  ${stats.values.head.getN} observations per target after warmup.")
  println("  95% confidence intervals computed via Student's t-distribution.")
  println()
  println("  Dedicated to the mass shared delusion that is type-level programming.")

@main def run(): Unit =
  val warmupRuns = 50
  val benchRuns = 100

  println("Type-Level Monads Benchmark")
  println(s"Targets: ${targets.size}")
  println(s"Warmup: $warmupRuns rounds, Benchmark: $benchRuns runs")
  println()

  warmUp(warmupRuns)
  val stats = benchmark(benchRuns)
  report(stats)
