import java.time.LocalDate;

public class RegistroVacinal {
     private Animal animal;
     private Vacina vacina;
     private LocalDate dataAplicacao;
     private LocalDate dataVencimento;

     // formato que a data deve ser passado: LocalDate data = LocalDate.of(2026, 12, 6);
     public RegistroVacinal(Animal animal, Vacina vacina, LocalDate dataAplicacao, LocalDate dataVencimento) {
          this.animal = animal;
          this.vacina = vacina;
          this.dataAplicacao = dataAplicacao;
          this.dataVencimento = dataVencimento;
     }

     public boolean estaVencida() {
          return dataVencimento.isBefore(LocalDate.now());
     }
// verifica se a vacina vai verncer no periodo de hoje ate o dia fornecido
     public boolean estaAVencer(int dias) {
          LocalDate hoje = LocalDate.now();
          return !dataVencimento.isBefore(hoje) && !dataVencimento.isAfter(hoje.plusDays(dias));
     }
}
