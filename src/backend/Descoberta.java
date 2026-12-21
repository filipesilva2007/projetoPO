package backend;

import java.time.LocalDate;//importa a classe LocalDate para trabalhar com datas,retirado de IA
import java.io.Serializable;

public class Descoberta implements Serializable{

    private static final long serialVersionUID = 1L;//usado para serializar

    private static int totalIdDescoberta = 0;//total de descobertas criadas

    private int idDescoberta;//id unico que vamos atribuir a cada descoberta criada
    private Missao missaoAssociada;
    private Habitante habitanteResponsavel;
    private String tipoDescoberta;
    private LocalDate data;//retirado de IA, para trabalhar com datas, assim podemos guardar a data da descoberta
    private String descricao;

    // Construtor

    public Descoberta(Missao missaoAssociada,Habitante habitanteResponsavel,String tipoDescoberta,LocalDate data,String descricao){

        totalIdDescoberta++;
        this.idDescoberta = totalIdDescoberta;
        this.missaoAssociada = missaoAssociada;
        this.habitanteResponsavel = habitanteResponsavel;
        this.tipoDescoberta = tipoDescoberta;
        this.data = data;
        this.descricao = descricao;
    }

    // Getters

    public int getIdDescoberta(){
        return idDescoberta;
    }

    public Missao getMissaoAssociada(){
        return missaoAssociada;
    }

    public Habitante getHabitanteResponsavel(){
        return habitanteResponsavel;
    }

    public String getTipoDescoberta(){
        return tipoDescoberta;
    }

    public LocalDate getData(){
        return data;
    }

    public String getDescricao(){
        return descricao;
    }

    // Getter e setter do contador de IDs

    static int getTotalIdDescoberta(){
        return totalIdDescoberta;
    }

    static void setTotalIdDescoberta(int totalIdDescoberta){
        Descoberta.totalIdDescoberta = totalIdDescoberta;//permite alterar o contador de IDs, caso seja necessário
    }

    // Setter

    public void setDescricao(String descricao){
        this.descricao = descricao;//permite alterar a descrição da descoberta
    }

    // toString

    @Override
    public String toString(){//sobrescreve o metodo toString para retornar uma string com as informações da descoberta
        return "Descoberta [ID=" + idDescoberta
                + ", Tipo=" + tipoDescoberta
                + ", Missão=" + missaoAssociada.getDesignacao()
                + ", Responsável=" + habitanteResponsavel.getNome() 
                + ", Data=" + data
                + ", Descrição=" + descricao + "]";
    }
}
