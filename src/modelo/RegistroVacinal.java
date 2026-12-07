package modelo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;

public class RegistroVacinal  implements Serializable{
     private static final long serialVersionUID = 1L;
     
     private Animal animal;
     private Vacina vacina;
     private LocalDate dataAplicacao;
     private LocalDate dataVencimento;

     // formato que a data deve ser passado: LocalDate data = LocalDate.of(2026, 12, 6);
     public RegistroVacinal(Animal animal, Vacina vacina, LocalDate dataAplicacao) {
          if (!vacina.verificarCompatibilidade(animal)) {
               throw new IllegalArgumentException("Vacina incompatível com a espécie.");
          }
          this.animal = animal;
          this.vacina = vacina;
          this.dataAplicacao = dataAplicacao;
          this.dataVencimento = dataAplicacao.plusDays(vacina.getValidadeParaEspecie(animal.getEspecie()));
     }

     public boolean estaVencida() {
          return dataVencimento.isBefore(LocalDate.now());
     }
// verifica se a vacina vai verncer no periodo de hoje ate o dia fornecido
     public boolean estaAVencer(int dias) {
          LocalDate hoje = LocalDate.now();
          return !dataVencimento.isBefore(hoje) && !dataVencimento.isAfter(hoje.plusDays(dias));
     }

     public Animal getAnimal() {
          return animal;
     }
     public Vacina getVacina(){
          return vacina;
     }
     public LocalDate getDataAplicacao(){
          return dataAplicacao;
     }
     public LocalDate getDataVencimento() {
          return dataVencimento;
     }
     
}
