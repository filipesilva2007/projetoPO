
package backend;

public class GestorColonia extends Utilizador {

    private static final long serialVersionUID = 1L;
    private static int totalIdGestor = 0;
    private int missoesSupervisionadasHistorico = 0;

    private int idGestor;
    private Colonia colonia;

    public GestorColonia(String nome, String email, String password) {

        super(nome, email, password);

        totalIdGestor++;
        this.idGestor = totalIdGestor;
    }

    // Getters

    public int getIdGestor() {
        return idGestor;
    }

    public Colonia getColonia() {
        return colonia;
    }

    static int getTotalIdGestor() {
        return totalIdGestor;
    }

    // Setters

    public void setColonia(Colonia colonia) {
        this.colonia = colonia;
    }

    static void setTotalIdGestor(int total) {
        totalIdGestor = total;
    }

    // Estatísticas

    public int calcularMissoesSupervisionadas() {

    int total = missoesSupervisionadasHistorico;

    if (colonia != null) {
        for (Missao missao : colonia.getMissoes()) {
            if (missao.getGestorResponsavel() == this) {
                total++;
            }
        }

        total = 0;

        for (Missao missao : colonia.getMissoes()) {

            if (missao.getGestorResponsavel() == this) {
                total++;
            }
        }

        return total;
    }
    return total;
    }
    
    void guardarMissoesSupervisionadasHistorico(int quantidade) {
        missoesSupervisionadasHistorico += quantidade;
    }
}
