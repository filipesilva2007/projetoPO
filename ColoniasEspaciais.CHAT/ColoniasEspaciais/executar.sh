#!/bin/sh
# Executa o programa (compila primeiro se necessario). Os dados ficam em dados/sistema.dat
[ -d out/ui ] || ./compilar.sh || exit 1
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp out ui.Main "$@"
