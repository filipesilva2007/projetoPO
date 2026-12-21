package backend;

import java.io.FileInputStream;//ler ficheiro
import java.io.FileOutputStream;//escrever ficheiro
import java.io.ObjectInputStream;//desserializar objetos
import java.io.ObjectOutputStream;//serializar objetos
import java.io.IOException;
import java.io.Serializable;

public class Persistencia{

    // Guardar o sistema e os contadores num ficheiro
    public static void guardarSistema(Sistema sistema, String caminho) throws IOException{

        DadosPersistencia dados = new DadosPersistencia(sistema);//empacota o sistema e os contadores estáticos

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(caminho))){

            out.writeObject(dados);//escreve o metodo no ficheiro
        }
    }

    // Carregar o sistema e restaurar os contadores
    public static Sistema carregarSistema(String caminho) throws IOException, ClassNotFoundException{

        DadosPersistencia dados;

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(caminho))){// permite ler o ficheiro

            dados = (DadosPersistencia) in.readObject();// converte o ficheiro guardado 
        }

        // Restaurar os contadores
        Colonia.setTotalId(dados.getTotalIdColonia());
        Habitante.setTotalIdHabitante(dados.getTotalIdHabitante());
        GestorColonia.setTotalIdGestor(dados.getTotalIdGestor());
        Missao.setTotalIdMissao(dados.getTotalIdMissao());
        Descoberta.setTotalIdDescoberta(dados.getTotalIdDescoberta());

        return dados.getSistema();//devolve os restantes dados ao sistema
    }
}

// Classe auxiliar para guardar os dados
class DadosPersistencia implements Serializable{

    private static final long serialVersionUID = 1L;//usado para serializar

    private Sistema sistema;//sistema que vamos percistir 

    //copiamos os contentores de ids
    private int totalIdColonia;
    private int totalIdHabitante;
    private int totalIdGestor;
    private int totalIdMissao;
    private int totalIdDescoberta;

    public DadosPersistencia(Sistema sistema){

        this.sistema = sistema;

        // Guardar o valor atual de cada contador
        this.totalIdColonia = Colonia.getTotalId();
        this.totalIdHabitante = Habitante.getTotalIdHabitante();
        this.totalIdGestor = GestorColonia.getTotalIdGestor();
        this.totalIdMissao = Missao.getTotalIdMissao();
        this.totalIdDescoberta = Descoberta.getTotalIdDescoberta();
    }

    public Sistema getSistema() {
        return sistema;
    }

    public int getTotalIdColonia() {
        return totalIdColonia;
    }

    public int getTotalIdHabitante() {
        return totalIdHabitante;
    }

    public int getTotalIdGestor() {
        return totalIdGestor;
    }

    public int getTotalIdMissao() {
        return totalIdMissao;
    }

    public int getTotalIdDescoberta() {
        return totalIdDescoberta;
    }
}
