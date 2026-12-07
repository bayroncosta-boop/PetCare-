import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import modelo.Animal;
import modelo.Atendimento;
import modelo.Profissional;
import modelo.Tutor;
import modelo.Vacina;
import negocio.Clinica;
import persistencia.Persistencia;
import servico.Consulta;
import servico.Vacinacao;

public class TestePersistenciaCompleta {
    private static void verificar(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new AssertionError(mensagem);
        }
    }

    public static void main(String[] args) throws Exception {
        Path arquivo = Files.createTempFile("petcare-teste-", ".dat");
        try {
            Clinica clinica = new Clinica();
            clinica.cadastrarTutor("Ana", "99999-9999");
            Tutor tutor = clinica.listarTutores().get(0);
            clinica.cadastrarAnimal("Rex", "Cachorro", "Médio", tutor.getId());
            Animal animal = clinica.listarAnimais().get(0);
            clinica.cadastrarProfissional("Maria", List.of("CONSULTA", "VACINACAO"));
            Profissional profissional = clinica.listarProfissionais().get(0);

            Consulta consulta = new Consulta();
            consulta.setEspeciesPermitidas("Cachorro");
            clinica.cadastrarServico(consulta);
            LocalDateTime inicio = LocalDateTime.of(2030, 1, 1, 10, 0);
            clinica.agendar(animal, profissional, consulta, "Sala 1", inicio, inicio.plusHours(1));
            Atendimento atendimento = clinica.listarAtendimentos().get(0);
            atendimento.setDescricaoAtendimento("Consulta de rotina");
            clinica.realizarAtendimento(atendimento.getId());
            clinica.registrarPagamento(atendimento.getId(), 100, 1, "Dinheiro");

            Vacina vacina = new Vacina("Antirrábica", 365, List.of("Cachorro"));
            clinica.cadastrarVacina(vacina);
            Vacinacao vacinacao = new Vacinacao(vacina, 80);
            vacinacao.setEspeciesPermitidas("Cachorro");
            clinica.cadastrarServico(vacinacao);
            clinica.agendar(animal, profissional, vacinacao, "Sala 1", inicio.plusHours(1), inicio.plusHours(2));
            clinica.realizarAtendimento(clinica.listarAtendimentos().get(1).getId());

            Persistencia persistencia = new Persistencia();
            persistencia.salvar(clinica, arquivo.toString());
            Clinica carregada = persistencia.carregar(arquivo.toString());

            Tutor tutorCarregado = carregada.listarTutores().get(0);
            Animal animalCarregado = carregada.listarAnimais().get(0);
            Profissional profissionalCarregado = carregada.listarProfissionais().get(0);
            Atendimento atendimentoCarregado = carregada.listarAtendimentos().get(0);
            verificar(tutorCarregado.getNome().equals("Ana"), "Tutor não foi carregado.");
            verificar(animalCarregado.getTutor() == tutorCarregado, "Vínculo entre animal e tutor foi perdido.");
            verificar(tutorCarregado.getAnimais().contains(animalCarregado), "Animal não está associado ao tutor.");
            verificar(atendimentoCarregado.getAnimal() == animalCarregado, "Animal do atendimento não foi preservado.");
            verificar(atendimentoCarregado.getProfissional() == profissionalCarregado, "Profissional do atendimento não foi preservado.");
            verificar(atendimentoCarregado.getDescricaoAtendimento().equals("Consulta de rotina"), "Descrição não foi preservada.");
            verificar(atendimentoCarregado.getPagamento().estaQuitado(), "Pagamento não foi preservado.");
            verificar(carregada.consultarHistorico(animalCarregado).size() == 2, "Histórico não foi preservado.");
            verificar(carregada.consultarHistoricoVacinal(animalCarregado).size() == 1, "Registro vacinal não foi preservado.");
            verificar(carregada.listarVacinas().size() == 1 && carregada.listarServicos().size() == 2, "Cadastros não foram preservados.");

            System.out.println("Teste concluído: dados e relacionamentos foram preservados.");
        } finally {
            Files.deleteIfExists(arquivo);
        }
    }
}
