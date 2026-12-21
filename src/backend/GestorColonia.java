package backend;

public class GestorColonia extends Utilizador{

    private static final long serialVersionUID = 1L;//usado para serializar
    private static int totalIdGestor = 0;//contador de IDs para cada gestor criado
    private int missoesSupervisionadasHistorico = 0;//contador de missões supervisionadas pelo gestor, para guardar o histórico 
    // de missões supervisionadas pelo gestor, mesmo que este seja removido da colónia

    private int idGestor;
    private Colonia colonia;

    public GestorColonia(String nome, String email, String password){//construtor do gestor, que chama o construtor da classe Utilizador para inicializar os atributos herdados

        super(nome, email, password);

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

    public void setColonia(Colonia colonia){
        this.colonia = colonia;
    }

    static void setTotalIdGestor(int total){
        totalIdGestor = total;
    }

    void atribuirId(){//atribui um id unico a cada gestor criado, se o id do gestor for 0, significa que este ainda não tem um id atribuido

        if (idGestor == 0){
            totalIdGestor++;
            idGestor = totalIdGestor;
        }
    }

    // Estatísticas

    public int calcularMissoesSupervisionadas(){

    int total = missoesSupervisionadasHistorico;

    if (colonia != null){

        for (Missao missao : colonia.getMissoes()){//percorre todas as missões da colónia do gestor, e verifica se o gestor
        //  é o gestor responsável pela missão, se for, incrementa o contador de missões supervisionadas

            if (missao.getGestorResponsavel() == this){
                total++;
            }
        }
    }

    return total;
}
    
    void guardarMissoesSupervisionadasHistorico(int quantidade){//incrementa o contador de missões supervisionadas pelo gestor, mesmo que este seja removido da colónia
        missoesSupervisionadasHistorico += quantidade;
    }
}
