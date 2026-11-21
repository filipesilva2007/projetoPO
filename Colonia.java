import java.util.ArrayList;
import java.util.List;

public class Colonia{
	private static int totalId=0;
	private int id;
	private String nome;
	private String planeta;
	private int nMissoesConcluidas;
	private List<Habitante> habitantes;
	
	public Colonia (String nome, String planeta, int nMissoesConcluidas){
		this.id=totalId;
		totalId++;
		this.nome=nome;
		this.planeta=planeta;
		this.nMissoesConcluidas=nMissoesConcluidas;
		habitantes = new ArrayList<>();
	}
	
	//getters
	
	public int getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

    public String getPlaneta(){
        return planeta;
    }

    public List<Habitante> getHabitantes(){
        return habitantes;
    }

    public int getNMissoesConcluidas(){
        return nMissoesConcluidas;
    }
	
	//setters
	
	public void setNome(String nome){
        this.nome = nome;
    }

    public void setPlaneta(String planeta){
        this.planeta = planeta;
    }

    public void setNMissoesConcluidas(int numeroMissoesConcluidas){
        this.nMissoesConcluidas = numeroMissoesConcluidas;
    }
	public void novaMissaoConcluida(){//Adicionar uma nova missao que tenha sido concluida
        this.nMissoesConcluidas++;
	}
	
	public void adicionarHabitante(Habitante habitante){
    for (int i = 0; i < habitantes.size(); i++) { //percorrer a lista de habitantes para verificar se o habitante já existe
        Habitante h = habitantes.get(i);// habitantes h fica temporariamente com o habitante da lista de habitantes na posição i
        
        // Comparamos o id temporario da variavel h com o id do habitante que queremos adicionar, se forem iguais significa que o habitante já existe na colonia
        if (h.getIdHabitante() == habitante.getIdHabitante()){ 
            System.out.println("Esse habitante já existe nesta colónia!");
            return; // Sai assim que encontra um habitante igual
        }
    }
    
    // Se percorrer a lista toda sem encontrar nenhum igual adiciona o habitante a colonia
    habitantes.add(habitante);
    System.out.println("Habitante adicionado com sucesso!");
	}
	
	public boolean removerHabitante(Habitante habitante){//remover habitante da colonia
        return habitantes.remove(habitante);
    }
	@Override
    public String toString() {
        return "Colónia [ID=" + id + ", Nome=" + nome + ", Planeta=" + planeta + ", Habitantes=" + habitantes.size() + ", Missões Concluídas=" + nMissoesConcluidas + "]";
		//imprimimos colonia de forma certa com o toString
	}
}