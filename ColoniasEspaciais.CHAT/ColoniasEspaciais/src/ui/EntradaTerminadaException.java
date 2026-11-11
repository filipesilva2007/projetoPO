package ui;

/** Lancada quando a entrada de dados acaba (Ctrl+D / fim do ficheiro de entrada). */
public class EntradaTerminadaException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public EntradaTerminadaException() {
        super("A entrada de dados terminou.");
    }
}
