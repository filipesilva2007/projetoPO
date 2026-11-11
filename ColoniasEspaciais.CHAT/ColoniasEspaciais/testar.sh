#!/bin/sh
# Compila e corre os testes automaticos do back-end
./compilar.sh || exit 1
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp out teste.TestesSistema
