package servico;

import modelo.Animal;
import modelo.Atendimento;
import modelo.Especie;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public abstract class Servico  implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private  String nome; 
    private List<String> especiesPermitidas  = new ArrayList<>();;

    public Servico(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }
    public List<String> getEspeciesPermitidas() {
        return new ArrayList<>(especiesPermitidas);
    }
    public void setEspeciesPermitidas(String especiePermitida) {
        this.especiesPermitidas.add(Especie.validar(especiePermitida));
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
