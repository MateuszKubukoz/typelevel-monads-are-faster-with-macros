#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR"

echo "=== Building precompiled macro library jar ==="
mkdir -p lib
scala-cli --power package src/ --library -o lib/typelevel-monads.jar -f --server=false
echo "  -> lib/typelevel-monads.jar"

echo ""
echo "=== Verifying all targets compile ==="
for f in bench/*.scala; do
  printf "  compiling %s... " "$f"
  scala-cli compile "$f" --server=false 2>/dev/null
  echo "ok"
done

echo ""
echo "=== Verifying tests pass ==="
scala-cli run src/ --server=false 2>/dev/null
echo "  -> all laws verified, all counter-examples rejected"

echo ""
echo "=== Ready to benchmark ==="
echo "Run: scala-cli run benchmark.scala"
