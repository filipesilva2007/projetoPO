import java.util.ArrayList;
import java.util.List;

public class Colonia{
	private static int totalId=0;
	private int id=0;
	private String nome;
	private String planeta;
	private int nMissoesFeitas;
	private List<Habitante> habitantes;
	
	public Colonia (String nome, String email, String profissao, String planeta, int nMissoesFeitas){
		this.id=totalId++;
		totalId++;
		this.nome=nome;
		this.planeta=planeta;
		this.nMissoesFeitas=0;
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
        this.nMissoesConcluidas = nMissoesConcluidas;
    }
	public void novaMissaoConcluida(){//Adicionar uma nova missao que tenha sido concluida
        this.nMissoesConcluidas++;
	}
	
	public void adicionarHabitante(Habitante habitante){
		for (int i=0;i<habitantes.size();i++) { // Percorrer a lista
			Habitante h = habitantes.get(i);
        
			//h.getId->fica com o id de cada habitante a cada vez q o ciclo corre e percorre o id de todos os habitantes da colonia
			if (h.getId() == habitante.getId()){ //compara o id dos habitantes da colonia com oque queremos adicionar
				System.out.println("Esse habitante já existe!");
				return;//Sai assim q encontra o habitante que pretendemos adicionar
			}
		}
		//se percorremos a lista toda sem encontrar nenhum habitante com o mesmo id ent n é repetido e podemos adiciona-lo a colonia
		habitantes.add(habitante);
		System.out.println("Habitante adicionado com sucesso!");
	}
	
	public boolean removerHabitante(Habitante habitante){
        return habitantes.remove(habitante);
    }
	@Override
    public String toString() {
        return "Colónia [ID=" + id + ", Nome=" + nome + ", Planeta=" + planeta + ", Habitantes=" + habitantes.size() + ", Missões Concluídas=" + numeroMissoesConcluidas + "]";
		//imprimimos colonia de forma direita com o toString
	}
}