#!/bin/sh
# Compila todo o projeto para a pasta out/
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java") && echo "Compilado com sucesso."
