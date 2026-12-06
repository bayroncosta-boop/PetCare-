import modelo.Animal;
import modelo.Atendimento;
import modelo.Profissional;
import modelo.Tutor;
import modelo.Vacina;
import negocio.Clinica;
import servico.Consulta;
import servico.Vacinacao;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
     public static void main(String[] args) {
          Clinica clinica = new Clinica();

          // Cadastrar tutor, animal e profissional.
          clinica.cadastrarTutor("Ana", "99999-9999");
          Tutor tutor = clinica.listarTutores().get(0);
          clinica.cadastrarAnimal("Rex", "Cachorro", "Médio", tutor.getId());
          Animal animal = clinica.listarAnimais().get(0);
          clinica.cadastrarProfissional("Dra. Maria", List.of("CONSULTA", "VACINACAO"));
          Profissional profissional = clinica.listarProfissionais().get(0);

          // Cadastrar e agendar uma consulta.
          Consulta consulta = new Consulta();
          consulta.setEspeciesPermitidas("Cachorro");
          clinica.cadastrarServico(consulta);
          LocalDateTime inicio = LocalDateTime.now().plusDays(1);
          clinica.agendar(animal, profissional, consulta, "Sala 1", inicio, inicio.plusHours(1));
          Atendimento atendimento = clinica.listarAtendimentos().get(0);
          atendimento.setDescricaoAtendimento("Consulta de rotina.");
          clinica.realizarAtendimento(atendimento.getId());

          System.out.println("Tutor: " + tutor.getNome());
          System.out.println("Animal: " + animal.getNome());
          System.out.println("Atendimento: " + atendimento);
          System.out.println("Descrição: " + atendimento.getDescricaoAtendimento());
          System.out.println("Débito antes do pagamento: R$ " + clinica.consultarDebitos(tutor));

          // Registrar pagamento parcial e quitar o saldo.
          clinica.registrarPagamento(atendimento.getId(), 50.0, 2, "Cartão");
          System.out.println("Saldo após pagamento parcial: R$ " + clinica.consultarDebitos(tutor));
          clinica.pagarParcela(atendimento.getId(), 50.0);
          System.out.println("Pagamento quitado: " + atendimento.getPagamento().estaQuitado());

          // Agendar vacinação e consultar o registro criado.
          Vacina vacina = new Vacina("Antirrábica", 365, List.of("Cachorro"));
          clinica.cadastrarVacina(vacina);
          Vacinacao vacinacao = new Vacinacao(vacina, 80.0);
          vacinacao.setEspeciesPermitidas("Cachorro");
          clinica.cadastrarServico(vacinacao);
          clinica.agendar(animal, profissional, vacinacao, "Sala 1", inicio.plusHours(1), inicio.plusHours(2));
          Atendimento atendimentoVacina = clinica.listarAtendimentos().get(1);
          clinica.realizarAtendimento(atendimentoVacina.getId());
          System.out.println("Registros vacinais: " + clinica.consultarHistoricoVacinal(animal).size());
          System.out.println("Débito total do tutor: R$ " + clinica.consultarDebitos(tutor));
     }
}
