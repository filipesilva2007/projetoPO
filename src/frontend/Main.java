package frontend;

import backend.AdminColonia;
import backend.Cientista;
import backend.Colonia;
import backend.Descoberta;
import backend.Engenheiro;
import backend.EstadoMissao;
import backend.Explorador;
import backend.GestorColonia;
import backend.Habitante;
import backend.Missao;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        // CRIAR COLONIA

        System.out.println("===== COLONIA =====");

        Colonia c1 = new Colonia("Nova Esperanca", "Marte");

        System.out.println(c1);


        // CRIAR HABITANTES

        System.out.println("\n===== HABITANTES =====");

        Cientista ana = new Cientista(
            "Ana Silva",
            "ana@colonia.pt",
            "Geologa",
            "Geologia"
        );

        Engenheiro rui = new Engenheiro(
            "Rui Costa",
            "rui@colonia.pt",
            "Mecanico",
            "Robotica"
        );

        Explorador eva = new Explorador(
            "Eva Lopes",
            "eva@colonia.pt",
            "Piloto",
            "Cratera Norte"
        );


        // ADICIONAR HABITANTES A COLONIA

        System.out.println("\n===== ADICIONAR HABITANTES =====");

        System.out.println(c1.adicionarHabitante(ana));
        System.out.println(c1.adicionarHabitante(rui));
        System.out.println(c1.adicionarHabitante(eva));

        // Testar duplicação
        System.out.println("Adicionar Ana novamente: " + c1.adicionarHabitante(ana));

        System.out.println(c1);


        // CONSULTAR HABITANTES

        System.out.println("\n===== LISTA DE HABITANTES =====");

        for (Habitante h : c1.getHabitantes()) {
            System.out.println(
                h.getIdHabitante() + " - " +
                h.getNome() + " - " +
                h.getProfissao()
            );
        }


        // CRIAR GESTOR

        System.out.println("\n===== GESTOR =====");

        GestorColonia gil = new GestorColonia(
            "Gil Gestor",
            "gil@colonia.pt"
        );

        gil.setColonia(c1);

        System.out.println("Gestor: " + gil.getNome());
        System.out.println("Colonia: " + gil.getColonia().getNome());


        // CRIAR ADMINISTRADOR

        System.out.println("\n===== ADMINISTRADOR =====");

        AdminColonia admin = new AdminColonia(
            "AdministradorJoao",
            "admin@colonia.pt"
        );

        System.out.println("Admin #" + admin.getIdAdmin() +" - " + admin.getNome());


        // CRIAR MISSAO

        System.out.println("\n===== MISSAO =====");

        Missao m = new Missao(
            "Exploracao Cratera Norte",
            "Recolher amostras do solo",
            gil);

        c1.adicionarMissao(m);
        System.out.println(m);


        // ADICIONAR PARTICIPANTES

        System.out.println("\n===== EQUIPA DA MISSAO =====");

        System.out.println("Adicionar Ana: " + m.adicionarParticipante(ana));
        System.out.println("Adicionar Eva: " + m.adicionarParticipante(eva));

        // Testar duplicação
        System.out.println("Adicionar Ana novamente: " + m.adicionarParticipante(ana));

        for (Habitante h : m.getEquipaParticipante()) {
            System.out.println(h.getNome());
        }


        // ALTERAR ESTADO DA MISSAO

        System.out.println("\n===== ESTADO DA MISSAO =====");

        m.alterarEstado(EstadoMissao.EM_CURSO);

        System.out.println("Estado: " + m.getEstado());


        // REGISTAR DESCOBERTA

        System.out.println("\n===== DESCOBERTA =====");

        Descoberta d = new Descoberta(m,ana,
            "Recurso natural",
            LocalDate.of(2026, 11, 21),
            "Gelo subterraneo encontrado na cratera"
        );

        System.out.println(
            "Adicionar descoberta: " + m.adicionarDescoberta(d)
        );

        System.out.println(d);


        // CONCLUIR MISSAO

        System.out.println("\n===== CONCLUIR MISSAO =====");

        m.alterarEstado(EstadoMissao.CONCLUIDA);

        System.out.println("Estado: " + m.getEstado());


        // CONSULTAR ESTATISTICAS

        System.out.println("\n===== ESTATISTICAS =====");

        System.out.println("Missoes realizadas por Ana: " + ana.calcularNumeroMissoes());
        System.out.println("Descobertas de Ana: " + ana.calcularNumeroDescobertas());
        System.out.println( "Missoes supervisionadas por Gil: " +gil.calcularMissoesSupervisionadas());
        System.out.println("Missoes concluidas na colonia: " +c1.calcularMissoesConcluidas());


        // TESTAR RELACAO ENTRE HABITANTE E COLONIA

        System.out.println("\n===== RELACOES =====");

        System.out.println("Colonia da Ana: " + ana.getColonia().getNome());
        System.out.println( "Missoes da Ana: " + ana.getMissoes().size());
System.out.println("Missoes da colonia: " + c1.getMissoes().size());
    }
}
