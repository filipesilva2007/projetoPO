package backend;
//import java.util.ArrayList;
//import java.util.List;

public class GestorColonia extends Utilizador {

    private static int totalIdGestor = 0;
    private int idGestor;
    private Colonia colonia;

    public GestorColonia(String nome, String email, String password) {
        super(nome, email, password);
        totalIdGestor++;
        this.idGestor = totalIdGestor;
    }

    // Getters

    public int getIdGestor(){
        return idGestor;
    }

    public Colonia getColonia(){
        return colonia;
    }

    static int getTotalIdGestor(){
        return totalIdGestor;
    }

    // Setters

    public void setColonia(Colonia colonia) {
        this.colonia = colonia;
    }

    static void setTotalIdGestor(int totalIdGestor) {
        GestorColonia.totalIdGestor = totalIdGestor;
    }

    // Estatísticas

    public int calcularMissoesSupervisionadas() {
    if (colonia == null) {
        return 0;
    }
    int total = 0;
    for (Missao missao : colonia.getMissoes()) {
        if (missao.getGestorResponsavel() != null &&
            missao.getGestorResponsavel().equals(this)) {
            total++;
        }
    }
    return total;
}
}
