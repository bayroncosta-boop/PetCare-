import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.Animal;
import modelo.Atendimento;
import modelo.RegistroVacinal;
import modelo.Vacina;
import negocio.Clinica;
import servico.Consulta;
import telas.TelaHistorico;
import telas.TelaRelatorio;
import telas.TelaAtendimento;

public class TesteHistoricoRelatorio {
    private static Object campo(Object objeto, String nome) throws Exception {
        Field campo = objeto.getClass().getDeclaredField(nome);
        campo.setAccessible(true);
        return campo.get(objeto);
    }

    private static void verificar(boolean condicao) {
        if (!condicao) throw new AssertionError("Falha no histórico ou relatório.");
    }

    public static void main(String[] args) throws Exception {
        Clinica clinica = new Clinica();
        clinica.cadastrarTutor("Ana", "123");
        clinica.cadastrarAnimal("Rex", "Cachorro", "Médio", clinica.listarTutores().get(0).getId());
        clinica.cadastrarProfissional("Maria", List.of("CONSULTA"));
        Animal animal = clinica.listarAnimais().get(0);
        Consulta consulta = new Consulta();
        consulta.setEspeciesPermitidas("Cachorro");
        clinica.cadastrarServico(consulta);
        LocalDateTime inicio = LocalDate.now().atTime(10, 0);
        clinica.agendar(animal, clinica.listarProfissionais().get(0), consulta, "1", inicio, inicio.plusHours(1));
        Atendimento atendimento = clinica.listarAtendimentos().get(0);
        Vacina vacina = new Vacina("Teste", 30, List.of("Cachorro"));
        clinica.registrarVacinacao(new RegistroVacinal(animal, vacina, LocalDate.now().minusDays(60)));

        SwingUtilities.invokeAndWait(() -> {
            try {
                TelaAtendimento telaAtendimento = new TelaAtendimento(clinica);
                JTable tabela = (JTable) campo(telaAtendimento, "tabela");
                verificar(tabela.getRowCount() == 1 && tabela.getValueAt(0, 5).equals(Atendimento.AGENDADO));
                tabela.setRowSelectionInterval(0, 0);
                verificar(((JTextArea) campo(telaAtendimento, "descricao")).isEnabled());
                atendimento.setDescricaoAtendimento("Consulta de rotina");
                clinica.realizarAtendimento(atendimento.getId());
                telaAtendimento.atualizar();
                verificar(tabela.getValueAt(0, 5).equals(Atendimento.REALIZADO));
                verificar(((JTextField) campo(telaAtendimento, "valorPago")).isEnabled());
                clinica.registrarPagamento(atendimento.getId(), 100, 1, "Dinheiro");
                telaAtendimento.atualizar();
                verificar(!((JTextField) campo(telaAtendimento, "valorPago")).isEnabled());

                TelaHistorico historico = new TelaHistorico(clinica);
                DefaultTableModel atendimentos = (DefaultTableModel) campo(historico, "atendimentos");
                DefaultTableModel vacinasHistorico = (DefaultTableModel) campo(historico, "vacinas");
                verificar(atendimentos.getRowCount() == 1 && atendimentos.getValueAt(0, 3).equals("Consulta de rotina"));
                verificar(vacinasHistorico.getRowCount() == 1 && vacinasHistorico.getValueAt(0, 3).equals("Vencida"));

                TelaRelatorio relatorio = new TelaRelatorio(clinica);
                DefaultTableModel vacinasRelatorio = (DefaultTableModel) campo(relatorio, "vacinas");
                verificar(vacinasRelatorio.getRowCount() == 1 && vacinasRelatorio.getValueAt(0, 0).equals("Rex"));
                String hoje = LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                ((JTextField) campo(relatorio, "inicio")).setText(hoje);
                ((JTextField) campo(relatorio, "fim")).setText(hoje);
                relatorio.atualizar();
                DefaultTableModel faturamento = (DefaultTableModel) campo(relatorio, "faturamento");
                verificar(faturamento.getRowCount() == 1 && faturamento.getValueAt(0, 3).equals("CONSULTA"));
                verificar(((JLabel) campo(relatorio, "total")).getText().contains("100"));
            } catch (Exception erro) {
                throw new RuntimeException(erro);
            }
        });
        System.out.println("Histórico e relatórios conferidos.");
    }
}
