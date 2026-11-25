import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("-----COLÓNIA------");
        Colonia c1 = new Colonia("Nova Esperança", "Marte", 0);
        System.out.println(c1);

        System.out.println("\n-----HABITANTES-----");
        Cientista ana = new Cientista("Ana Silva", "ana@colonia.pt", "Geóloga", "Geologia");
        Engenheiro rui = new Engenheiro("Rui Costa", "rui@colonia.pt", "Mecânico", "Robótica");
        Explorador eva = new Explorador("Eva Lopes", "eva@colonia.pt", "Piloto", "Cratera Norte");

        c1.adicionarHabitante(ana);
        c1.adicionarHabitante(rui);
        c1.adicionarHabitante(eva);
        c1.adicionarHabitante(ana); // repetido: deve avisar
        System.out.println(c1);

        System.out.println("Remover Rui: " + c1.removerHabitante(rui));
        System.out.println("Remover Rui outra vez: " + c1.removerHabitante(rui));

        // Polimorfismo: uma lista de Habitante com tipos diferentes
        List<Habitante> todos = new ArrayList<>();
        todos.add(ana);
        todos.add(rui);
        todos.add(eva);
        for (Habitante h : todos) {
            System.out.println("#" + h.getIdHabitante() + " " + h.getNome() + " (" + h.getProfissao() + ")");
        }

        System.out.println("\n---GESTOR E ADMIN----");
        GestorColonia gil = new GestorColonia("Gil Gestor", "gil@colonia.pt", 0);
        AdminColonia admin = new AdminColonia("Admin", "admin@colonia.pt");
        System.out.println("Gestor #" + gil.getIdGestor() + " " + gil.getNome());
        System.out.println("Admin #" + admin.getIdAdmin() + " " + admin.getNome());

        System.out.println("\n=== MISSÃO ===");
        Missao m = new Missao("Cratera Norte", "Recolher amostras", gil);
        m.adicionarParticipante(ana);
        m.adicionarParticipante(eva);
        m.adicionarParticipante(ana); // repetido
        m.removerParticipante(rui);   // não está na equipa
        m.setEstado("em curso");
        System.out.println(m);

        System.out.println("\n=== DESCOBERTA ===");
        Descoberta d = new Descoberta(m, ana, "Recurso", "21/11/2026", "Gelo subterrâneo");
        System.out.println(d);
    }
}
