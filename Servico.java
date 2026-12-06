import java.util.List;

public abstract class Servico {

    private String nome;
    private List<String> especiesPermitidas;

    public Servico(String nome) {
        this.nome = nome;
    }

    public String getnome(){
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
        return  false;
    }
    public abstract double calcularValor(Atendimento atendimento);

    public double calcularValor(Animal animal, int diasInternacao, double custoMateriais, double horasCirurgia) {

        throw new UnsupportedOperationException("Unimplemented method 'calcularValor'");
    }

}