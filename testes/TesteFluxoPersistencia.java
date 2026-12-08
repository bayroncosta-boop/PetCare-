import java.time.LocalDateTime;
import java.util.List;
import modelo.Animal;
import modelo.Atendimento;
import modelo.Profissional;
import modelo.Vacina;
import negocio.Clinica;
import persistencia.Persistencia;
import servico.Consulta;
import servico.Vacinacao;

public class TesteFluxoPersistencia {
    private static void verificar(boolean condicao) {
        if (!condicao) throw new AssertionError("Falha ao verificar os dados persistidos.");
    }

    public static void main(String[] args) throws Exception {
        String caminho = args[1];
        Persistencia persistencia = new Persistencia();

        if (args[0].equals("salvar")) {
            Clinica clinica = new Clinica();
            clinica.cadastrarTutor("Ana", "123");
            clinica.cadastrarAnimal("Rex", "Cachorro", "Médio", clinica.listarTutores().get(0).getId());
            clinica.cadastrarProfissional("Maria", List.of("CONSULTA", "VACINACAO"));
            Animal animal = clinica.listarAnimais().get(0);
            Profissional profissional = clinica.listarProfissionais().get(0);

            Consulta consulta = new Consulta();
            consulta.setEspeciesPermitidas("Cachorro");
            clinica.cadastrarServico(consulta);
            Vacina vacina = new Vacina("Antirrábica", 365, List.of("Cachorro"));
            clinica.cadastrarVacina(vacina);
            Vacinacao vacinacao = new Vacinacao(vacina, 80);
            vacinacao.setEspeciesPermitidas("Cachorro");
            clinica.cadastrarServico(vacinacao);

            LocalDateTime inicio = LocalDateTime.of(2030, 1, 1, 10, 0);
            clinica.agendar(animal, profissional, consulta, "Sala 1", inicio, inicio.plusHours(1));
            Atendimento atendimento = clinica.listarAtendimentos().get(0);
            atendimento.setDescricaoAtendimento("Consulta de rotina");
            clinica.realizarAtendimento(atendimento.getId());
            clinica.registrarPagamento(atendimento.getId(), 50, 2, "Cartão");
            clinica.agendar(animal, profissional, vacinacao, "Sala 1", inicio.plusHours(1), inicio.plusHours(2));
            clinica.realizarAtendimento(clinica.listarAtendimentos().get(1).getId());
            persistencia.salvar(clinica, caminho);
            System.out.println("Dados gravados. Execute a etapa carregar em outro processo.");
        } else {
            Clinica clinica = persistencia.carregar(caminho);
            Animal animal = clinica.listarAnimais().get(0);
            Atendimento atendimento = clinica.listarAtendimentos().get(0);
            verificar(clinica.listarTutores().get(0) == animal.getTutor());
            verificar(clinica.listarProfissionais().size() == 1 && clinica.listarServicos().size() == 2);
            verificar(clinica.listarVacinas().size() == 1 && clinica.listarAtendimentos().size() == 2);
            verificar(atendimento.getStatus().equals(Atendimento.REALIZADO));
            verificar(atendimento.getDescricaoAtendimento().equals("Consulta de rotina"));
            verificar(atendimento.getPagamento().calcularSaldoDevedor() == 50);
            verificar(clinica.consultarHistorico(animal).size() == 2);
            verificar(clinica.consultarHistoricoVacinal(animal).size() == 1);
            clinica.pagarParcela(atendimento.getId(), 50);
            clinica.cadastrarTutor("Bruno", "456");
            verificar(clinica.listarTutores().get(1).getId() > animal.getTutor().getId());
            persistencia.salvar(clinica, caminho);
            Clinica novamente = persistencia.carregar(caminho);
            verificar(novamente.listarAtendimentos().get(0).getPagamento().estaQuitado());
            verificar(novamente.listarTutores().size() == 2);
            System.out.println("Dados, relacionamentos, pagamento e IDs preservados.");
        }
    }
}
