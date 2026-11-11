public class GestorColonia extends Utilizador{
    private static int totalIdGestor=0;// id unico de gestor
	private int idGestor;
    private int nMissoesSupervisionadas;
    
    public GestorColonia(String nome, String email, int nMissoesSupervisionadas){
        super(nome, email);
        totalIdGestor++;
        this.idGestor=totalIdGestor;
        this.nMissoesSupervisionadas=nMissoesSupervisionadas;
    }
    
    //getter
    public int getIdGestor(){
        return idGestor;
    }
    public int getNMissoesSupervisionadas(){
        return nMissoesSupervisionadas;
    }
    
    //setter
    public void setNMissoesSupervisionadas(int nMissoesSupervisionadas){
        this.nMissoesSupervisionadas = nMissoesSupervisionadas;
    }
    
}
