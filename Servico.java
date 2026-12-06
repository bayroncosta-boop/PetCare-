import java.util.List;

public abstract class Servico {
    private  String nome; 
    private List<String> especiesPermitidas;
    public Servico(String nome, List<String> especiesPermitidas) {
        this.nome = nome;
        this.especiesPermitidas = especiesPermitidas;
        
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public List<String> getEspeciesPermitidas() {
        return especiesPermitidas;
    }
    public void setEspeciesPermitidas(List<String> especiesPermitidas) {
        this.especiesPermitidas = especiesPermitidas;
    } 

    public boolean verificarCompatibilidade(Animal animal){
        for(String especie : especiesPermitidas){
            if(especie.equalsIgnoreCase(animal.getEspecie())){
                return  true; 
            }
        }
        return false;
    }
    public boolean calcularValor(Atendimento atendimento){
        return false;
    }
}
