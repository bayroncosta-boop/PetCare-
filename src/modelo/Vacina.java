package modelo;

import java.util.List;

public class Vacina {
     private String nome;
     private int validadeVacina;
     private List<String> especiesPermitidas;

     public Vacina(String nome, int validadeVacina, List<String> especiesPermitidas) {
          this.nome = nome;
          this.validadeVacina = validadeVacina;
          this.especiesPermitidas = especiesPermitidas;
     }

     public boolean verificarCompatibilidade(Animal animal) {
          for (String especie : especiesPermitidas) {
               if (especie.equalsIgnoreCase(animal.getEspecie())) {
                    return true;
               }
          }
          return false;
     }
     public int getValidadeVacina(){
          return validadeVacina;
     }
     public String getNome(){
          return nome;
     }
}
