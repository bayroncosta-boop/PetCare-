package servico;

import modelo.Animal;
import modelo.Atendimento;
import java.util.ArrayList;
import java.util.List;

public abstract class Servico {
    private  String nome; 
    private List<String> especiesPermitidas  = new ArrayList<>();;

    public Servico(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }
    public List<String> getEspeciesPermitidas() {
        return especiesPermitidas;
    }
    public void setEspeciesPermitidas(String especiePermitida) {
        this.especiesPermitidas.add(especiePermitida);
    } 

    public boolean verificarCompatibilidade(Animal animal){
        for(String especie : especiesPermitidas){
            if(especie.equalsIgnoreCase(animal.getEspecie())){
                return  true; 
            }
        }
        return false;
    }

    public abstract double calcularValor(Atendimento atendimento);
}
