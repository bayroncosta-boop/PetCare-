package telas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.Atendimento;
import modelo.RegistroVacinal;
import negocio.Clinica;

public class TelaRelatorio extends JPanel {
    private final Clinica clinica;
    private final DateTimeFormatter data = DateTimeFormatter.ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);
    private final JTextField inicio = new JTextField(10);
    private final JTextField fim = new JTextField(10);
    private final JComboBox<String> tipo = new JComboBox<>();
    private final JLabel total = new JLabel("Total: R$ 0,00");
    private final DefaultTableModel faturamento = modelo("Data", "Animal", "Profissional", "Serviço", "Valor (R$)");
    private final DefaultTableModel vacinas = modelo("Animal", "Tutor", "Telefone", "Vacina", "Vencimento", "Situação");
    private final JComboBox<String> situacao = new JComboBox<>(new String[] {"Vencidas", "A vencer"});
    private final JSpinner dias = new JSpinner(new SpinnerNumberModel(30, 0, 3650, 1));

    public TelaRelatorio(Clinica clinica) {
        this.clinica = clinica;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Faturamento", criarFaturamento());
        abas.addTab("Vacinas", criarVacinas());
        add(abas, BorderLayout.CENTER);
        atualizar();
    }

    private static DefaultTableModel modelo(String... colunas) {
        return new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };
    }

    private JPanel criarFaturamento() {
        JPanel filtros = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filtros.add(new JLabel("De (dd/mm/aaaa):")); filtros.add(inicio);
        filtros.add(new JLabel("Até:")); filtros.add(fim);
        filtros.add(new JLabel("Serviço:")); filtros.add(tipo);
        JButton gerar = new JButton("Gerar relatório");
        gerar.addActionListener(e -> gerarFaturamento());
        filtros.add(gerar);
        JTable tabela = new JTable(faturamento);
        tabela.setRowHeight(30);
        JPanel painel = new JPanel(new BorderLayout(0, 10));
        painel.add(filtros, BorderLayout.NORTH);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        total.setFont(new Font("Arial", Font.BOLD, 18));
        total.setForeground(new Color(180, 85, 20));
        total.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
        painel.add(total, BorderLayout.SOUTH);
        return painel;
    }

    private JPanel criarVacinas() {
        JPanel filtros = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filtros.add(new JLabel("Situação:")); filtros.add(situacao);
        filtros.add(new JLabel("Dias para vencer:")); filtros.add(dias);
        dias.setEnabled(false);
        situacao.addActionListener(e -> dias.setEnabled(situacao.getSelectedIndex() == 1));
        JButton listar = new JButton("Listar");
        listar.addActionListener(e -> listarVacinas());
        filtros.add(listar);
        JTable tabela = new JTable(vacinas);
        tabela.setRowHeight(30);
        JPanel painel = new JPanel(new BorderLayout(0, 10));
        painel.add(filtros, BorderLayout.NORTH);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        return painel;
    }

    public void atualizar() {
        Object selecionado = tipo.getSelectedItem();
        tipo.removeAllItems();
        tipo.addItem("Todos");
        clinica.listarServicos().stream().map(servico -> servico.getNome()).distinct().sorted()
                .forEach(tipo::addItem);
        if (selecionado != null) tipo.setSelectedItem(selecionado);
        listarVacinas();
        if (!inicio.getText().isBlank() && !fim.getText().isBlank()) gerarFaturamento();
    }

    private void gerarFaturamento() {
        LocalDate dataInicio;
        LocalDate dataFim;
        try {
            dataInicio = LocalDate.parse(inicio.getText().trim(), data);
            dataFim = LocalDate.parse(fim.getText().trim(), data);
        } catch (DateTimeParseException erro) {
            JOptionPane.showMessageDialog(this, "Informe as datas no formato dd/mm/aaaa.");
            return;
        }
        if (dataInicio.isAfter(dataFim)) {
            JOptionPane.showMessageDialog(this, "A data inicial não pode ser posterior à final.");
            return;
        }
        String servico = (String) tipo.getSelectedItem();
        double soma = 0;
        faturamento.setRowCount(0);
        for (Atendimento atendimento : clinica.listarAtendimentos()) {
            LocalDate dia = atendimento.getInicio().toLocalDate();
            if (!Atendimento.REALIZADO.equals(atendimento.getStatus()) || dia.isBefore(dataInicio)
                    || dia.isAfter(dataFim) || !("Todos".equals(servico) || atendimento.getServico().getNome().equals(servico))) {
                continue;
            }
            soma += atendimento.getValorFinal();
            faturamento.addRow(new Object[] {dia.format(data), atendimento.getAnimal().getNome(),
                    atendimento.getProfissional().getNome(), atendimento.getServico().getNome(),
                    String.format("%.2f", atendimento.getValorFinal())});
        }
        total.setText(String.format("Total de atendimentos realizados: %d | Valor: R$ %.2f", faturamento.getRowCount(), soma));
    }

    private void listarVacinas() {
        vacinas.setRowCount(0);
        boolean vencidas = situacao.getSelectedIndex() == 0;
        List<RegistroVacinal> registros = vencidas ? clinica.listarVacinasVencidas()
                : clinica.listarVacinasAVencer((int) dias.getValue());
        for (RegistroVacinal registro : registros) {
            vacinas.addRow(new Object[] {registro.getAnimal().getNome(), registro.getAnimal().getTutor().getNome(),
                    registro.getAnimal().getTutor().getTelefone(), registro.getVacina().getNome(),
                    registro.getDataVencimento().format(data), vencidas ? "Vencida" : "A vencer"});
        }
    }
}
