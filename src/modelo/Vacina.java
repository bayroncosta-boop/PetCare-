package modelo;

import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.Locale;

import java.io.Serializable;
public class Vacina  implements Serializable {
     private static final long serialVersionUID = 1L;
     
     private String nome;
     private int validadeVacina;
     private List<String> especiesPermitidas;
     private Map<String, Integer> validadePorEspecie = new HashMap<>();

     public Vacina(String nome, int validadeVacina, List<String> especiesPermitidas) {
          this.nome = nome;
          this.validadeVacina = validadeVacina;
          this.especiesPermitidas = new ArrayList<>();
          for (String especie : especiesPermitidas) {
               this.especiesPermitidas.add(Especie.validar(especie));
          }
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
     public void setValidadeParaEspecie(String especie, int dias) {
          especie = Especie.validar(especie);
          if (dias <= 0) {
               throw new IllegalArgumentException("Espécie ou validade inválida para a vacina.");
          }
          validadePorEspecie.put(especie.toLowerCase(Locale.ROOT), dias);
     }
     public int getValidadeParaEspecie(String especie) {
          return validadePorEspecie.getOrDefault(Especie.validar(especie).toLowerCase(Locale.ROOT), validadeVacina);
     }
     public String getNome(){
          return nome;
     }
     public List<String> getEspeciesPermitidas() {
          return new ArrayList<>(especiesPermitidas);
     }
}
