package ui;

import java.nio.file.Path;
import java.nio.file.Paths;

import negocio.Persistencia;

/**
 * Arranque do programa. Uso: java -cp out ui.Main [ficheiro-de-dados]
 * Por omissao os dados ficam em dados/sistema.dat.
 */
public class Main {
    public static void main(String[] args) {
        Path ficheiro = Paths.get(args.length > 0 ? args[0] : "dados/sistema.dat");
        new Aplicacao(new Consola(System.in, System.out), new Persistencia(ficheiro)).executar();
    }
}
