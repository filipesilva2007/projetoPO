package ui;

import java.io.InputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Collections;
import java.util.Scanner;

/** Entrada e saida em modo texto, com leitura validada (repete ate o valor ser aceitavel). */
public class Consola {
    private static final String LINHA = String.join("", Collections.nCopies(64, "="));

    private final Scanner entrada;
    private final PrintStream saida;

    public Consola(InputStream in, PrintStream out) {
        this.entrada = new Scanner(in);
        this.saida = out;
    }

    // ---------------------------------------------------------------- saida

    public void escrever(String texto) {
        saida.print(texto);
    }

    public void escreverLinha(String texto) {
        saida.println(texto);
    }

    public void linhaVazia() {
        saida.println();
    }

    public void titulo(String texto) {
        saida.println();
        saida.println(LINHA);
        saida.println(" " + texto);
        saida.println(LINHA);
    }

    public void sucesso(String texto) {
        saida.println("[OK] " + texto);
    }

    public void erro(String texto) {
        saida.println("[ERRO] " + texto);
    }

    public void aviso(String texto) {
        saida.println("[!] " + texto);
    }

    // ---------------------------------------------------------------- entrada

    /** Le uma linha tal como foi escrita. */
    public String lerLinha(String pergunta) {
        saida.print(pergunta);
        saida.flush();
        if (!entrada.hasNextLine()) {
            throw new EntradaTerminadaException();
        }
        return entrada.nextLine();
    }

    /** Le texto obrigatorio (repete enquanto estiver vazio). */
    public String lerTexto(String pergunta) {
        while (true) {
            String linha = lerLinha(pergunta).trim();
            if (!linha.isEmpty()) {
                return linha;
            }
            erro("Este campo é obrigatório.");
        }
    }

    /** Mostra o valor atual; se o utilizador carregar so em Enter, mantem-no. */
    public String lerTextoOuManter(String rotulo, String atual) {
        String linha = lerLinha(rotulo + " [" + atual + "]: ").trim();
        return linha.isEmpty() ? atual : linha;
    }

    public int lerInteiro(String pergunta, int min, int max) {
        while (true) {
            String linha = lerLinha(pergunta).trim();
            try {
                int valor = Integer.parseInt(linha);
                if (valor >= min && valor <= max) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // cai para a mensagem de erro abaixo
            }
            erro("Introduza um número entre " + min + " e " + max + ".");
        }
    }

    public boolean confirmar(String pergunta) {
        while (true) {
            String linha = lerLinha(pergunta + " (s/n): ").trim().toLowerCase();
            if (linha.equals("s") || linha.equals("sim")) {
                return true;
            }
            if (linha.equals("n") || linha.equals("nao") || linha.equals("não")) {
                return false;
            }
            erro("Responda 's' ou 'n'.");
        }
    }

    /** Le uma data no formato dd/MM/aaaa; Enter devolve a data de hoje. */
    public LocalDate lerDataOuHoje(String pergunta) {
        while (true) {
            String linha = lerLinha(pergunta + " (dd/MM/aaaa, Enter = hoje): ").trim();
            if (linha.isEmpty()) {
                return LocalDate.now();
            }
            try {
                return LocalDate.parse(linha, Apresentacao.DATA);
            } catch (DateTimeParseException e) {
                erro("Data inválida. Exemplo: 25/12/2026.");
            }
        }
    }

    public void pausa() {
        lerLinha("\nPrima Enter para continuar...");
    }
}
