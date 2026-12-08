import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import modelo.*;
import negocio.Clinica;
import servico.*;

public class TesteRegras {
    private static void conferir(boolean condicao) {
        if (!condicao) throw new AssertionError("Verificação falhou");
    }

    private static void rejeitar(Runnable acao) {
        try {
            acao.run();
        } catch (IllegalArgumentException | IllegalStateException esperado) {
            return;
        }
        throw new AssertionError("A operação deveria ter sido rejeitada");
    }

    public static void main(String[] args) {
        rejeitar(() -> new Pagamento(80, 20, 2, "Cartão"));
        rejeitar(() -> new Pagamento(100, 101, 1, "Dinheiro"));
        rejeitar(() -> new Pagamento(100, 50, 1, "Dinheiro"));
        rejeitar(() -> new Pagamento(Double.NaN, 0, 1, "Dinheiro"));
        Pagamento pagamento = new Pagamento(100, 50, 2, "Cartão");
        pagamento.registrarPagamento(50);
        conferir(pagamento.estaQuitado());

        Clinica clinica = new Clinica();
        clinica.cadastrarTutor("Ana", "123");
        int tutor = clinica.listarTutores().get(0).getId();
        clinica.cadastrarAnimal("Rex", "Cachorro", "Médio", tutor);
        clinica.cadastrarAnimal("Piu", "Ave", "Pequeno", tutor);
        Animal cao = clinica.listarAnimais().get(0);
        Animal ave = clinica.listarAnimais().get(1);
        rejeitar(() -> clinica.cadastrarAnimal("Coelho", "Coelho", "Pequeno", tutor));
        rejeitar(() -> new Vacina("Teste", 365, List.of("Coelho")));
        clinica.cadastrarProfissional("Maria", List.of("CONSULTA", "BANHO_E_TOSA", "VACINACAO", "CIRURGIA", "INTERNACAO"));
        Profissional profissional = clinica.listarProfissionais().get(0);
        Consulta consulta = new Consulta();
        rejeitar(() -> consulta.setEspeciesPermitidas("Outro"));
        consulta.setEspeciesPermitidas("Cachorro");
        BanhoETosa banho = new BanhoETosa("BANHO_E_TOSA", 100);
        banho.setEspeciesPermitidas("Cachorro");
        banho.setEspeciesPermitidas("Ave");
        clinica.cadastrarServico(consulta);
        clinica.cadastrarServico(banho);
        LocalDateTime inicio = LocalDateTime.of(2030, 1, 1, 10, 0);
        clinica.agendar(cao, profissional, consulta, "1", inicio, inicio.plusHours(1));
        rejeitar(() -> clinica.agendar(cao, profissional, consulta, "2", inicio, inicio.plusHours(1)));
        rejeitar(() -> clinica.agendar(ave, profissional, banho, "1", inicio.plusHours(1), inicio.plusHours(2)));
        clinica.agendar(cao, profissional, banho, "1", inicio.plusHours(1), inicio.plusHours(2));
        Atendimento primeiro = clinica.listarAtendimentos().get(0);
        Atendimento segundo = clinica.listarAtendimentos().get(1);
        conferir(segundo.calcularValor() == 150);
        rejeitar(() -> segundo.setPeriodo(inicio, inicio.plusMinutes(30)));
        conferir(segundo.getInicio().equals(inicio.plusHours(1)));
        clinica.realizarAtendimento(primeiro.getId());
        Atendimento retorno = clinica.agendarRetorno(primeiro.getId(), profissional, consulta, "1", inicio.plusHours(2), inicio.plusHours(3));
        conferir(retorno.getAtendimentoOrigem() == primeiro && retorno.getAnimal() == cao);

        Vacina vacina = new Vacina("Teste", 365, List.of("Cachorro", "Ave"));
        vacina.setValidadeParaEspecie("Ave", 180);
        RegistroVacinal registro = new RegistroVacinal(ave, vacina, LocalDate.of(2020, 1, 1));
        conferir(registro.getDataVencimento().equals(LocalDate.of(2020, 1, 1).plusDays(180)));
        clinica.registrarVacinacao(registro);
        conferir(clinica.listarVacinasVencidas().contains(registro));
        Vacina somenteCao = new Vacina("Cão", 365, List.of("Cachorro"));
        Vacinacao vacinacao = new Vacinacao(somenteCao, 80);
        vacinacao.setEspeciesPermitidas("Ave");
        conferir(!vacinacao.verificarCompatibilidade(ave));
        rejeitar(() -> new RegistroVacinal(ave, somenteCao, LocalDate.now()));
        Atendimento cirurgia = new Atendimento(cao, profissional, new Cirurgia(), "1", inicio, inicio.plusHours(1));
        rejeitar(cirurgia::realizar);
        Atendimento internacao = new Atendimento(cao, profissional, new Internacao(), "1", inicio, inicio.plusHours(1));
        rejeitar(internacao::realizar);
        System.out.println("Testes de regras concluídos.");
    }
}
