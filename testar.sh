#!/bin/sh
set -eu
cd "$(dirname "$0")"
for pasta in [0-9][0-9]-*; do
    echo "=== $pasta ==="
    mkdir -p "$pasta/out"
    javac -encoding UTF-8 -d "$pasta/out" "$pasta"/*.java
    classe=Main
    if [ -f "$pasta/Teste.java" ]; then classe=Teste; fi
    java -cp "$pasta/out" "$classe"
done
echo 'Todos os exercicios passaram.'
