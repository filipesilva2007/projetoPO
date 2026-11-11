@echo off
chcp 65001 > nul
call compilar.bat
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp out teste.TestesSistema
