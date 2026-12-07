
package telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TelaRelatorio extends JPanel {

    // CORES
    private Color laranja = new Color(238, 137, 55);
    private Color fundo = new Color(249, 247, 243);
    private Color texto = new Color(55, 55, 55);

    // FILTROS
    private JTextField txtInicio = new JTextField(8);
    private JTextField txtFim = new JTextField(8);

    private JComboBox<String> cbTipo = new JComboBox<>(new String[]{
        "Todos", "Consulta", "Retorno", "Vacinação", "Cirurgia",
        "Internação", "Banho e Tosa", "Emergência"
    });

    // TOTAL DO RELATÓRIO
    private JLabel lblTotal = new JLabel(
        "Total: 0 atendimentos | R$ 0,00"
    );

    // TABELA
    private DefaultTableModel modelo = new DefaultTableModel(
        new String[]{"Data", "Animal", "Profissional", "Tipo", "Valor (R$)"}, 0
    ) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };

    private JTable tabela = new JTable(modelo);

    // REGISTROS RECEBIDOS DE OUTRAS TELAS
    private List<String[]> registros = new ArrayList<>();

    private SimpleDateFormat formato =
        new SimpleDateFormat("dd/MM/yyyy");

    public TelaRelatorio() {

        setLayout(new BorderLayout(15, 20));
        setBackground(Color.WHITE);

        formato.setLenient(false);

        // CABEÇALHO
        JLabel titulo = new JLabel("Relatórios de atendimentos");
        titulo.setFont(new Font("Arial", Font.BOLD, 19));
        titulo.setForeground(texto);

        JLabel descricao = new JLabel(
            "Consulte os atendimentos por período e tipo de serviço."
        );
        descricao.setForeground(Color.GRAY);

        JPanel cabecalho = new JPanel();
        cabecalho.setLayout(new BoxLayout(cabecalho, BoxLayout.Y_AXIS));
        cabecalho.setBackground(Color.WHITE);

        cabecalho.add(titulo);
        cabecalho.add(Box.createVerticalStrut(5));
        cabecalho.add(descricao);

        // PAINEL DOS FILTROS
        JPanel filtros = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        filtros.setBackground(fundo);
        filtros.setBorder(new EmptyBorder(5, 5, 5, 5));

        JButton btnGerar = new JButton("Gerar relatório");
        JButton btnLimpar = new JButton("Limpar");

        btnGerar.addActionListener(e -> gerar());
        btnLimpar.addActionListener(e -> limpar());

        btnGerar.setBackground(laranja);
        btnGerar.setForeground(Color.WHITE);

        btnLimpar.setBackground(Color.WHITE);
        btnLimpar.setForeground(texto);

        btnGerar.setFocusPainted(false);
        btnLimpar.setFocusPainted(false);

        txtInicio.setPreferredSize(new Dimension(100, 32));
        txtFim.setPreferredSize(new Dimension(100, 32));

        filtros.add(new JLabel("De:"));
        filtros.add(txtInicio);
        filtros.add(new JLabel("Até:"));
        filtros.add(txtFim);
        filtros.add(new JLabel("Tipo:"));
        filtros.add(cbTipo);
        filtros.add(btnGerar);
        filtros.add(btnLimpar);

        // TABELA
        tabela.setRowHeight(35);
        tabela.setFont(new Font("Arial", Font.PLAIN, 13));
        tabela.setForeground(texto);
        tabela.setSelectionBackground(new Color(255, 239, 222));
        tabela.setSelectionForeground(texto);
        tabela.setGridColor(new Color(235, 230, 222));
        tabela.setShowVerticalLines(false);

        tabela.getTableHeader().setBackground(fundo);
        tabela.getTableHeader().setForeground(texto);
        tabela.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );
        tabela.getTableHeader().setPreferredSize(
            new Dimension(0, 38)
        );

        // PAINEL DA TABELA
        JPanel painelTabela = new JPanel(new BorderLayout(0, 10));
        painelTabela.setBackground(Color.WHITE);

        JLabel tituloTabela = new JLabel("Resultado do relatório");
        tituloTabela.setFont(new Font("Arial", Font.BOLD, 17));
        tituloTabela.setForeground(texto);

        painelTabela.add(tituloTabela, BorderLayout.NORTH);
        painelTabela.add(new JScrollPane(tabela), BorderLayout.CENTER);

        // PAINEL DO TOTAL
        JPanel painelTotal = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelTotal.setBackground(fundo);
        painelTotal.setBorder(new EmptyBorder(10, 10, 10, 10));

        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotal.setForeground(laranja);

        painelTotal.add(lblTotal);

        // ORGANIZAÇÃO FINAL
        JPanel topo = new JPanel(new BorderLayout(0, 12));
        topo.setBackground(Color.WHITE);

        topo.add(cabecalho, BorderLayout.NORTH);
        topo.add(filtros, BorderLayout.CENTER);

        add(topo, BorderLayout.NORTH);
        add(painelTabela, BorderLayout.CENTER);
        add(painelTotal, BorderLayout.SOUTH);
    }

    // RECEBER REGISTROS DE OUTRAS TELAS
    public void adicionarRegistro(
        String data,
        String animal,
        String profissional,
        String tipo,
        String valor
    ) {

        registros.add(new String[]{
            data, animal, profissional, tipo, valor
        });
    }

    // GERAR RELATÓRIO
    private void gerar() {

        Date inicio = null;
        Date fim = null;

        try {

            if (!txtInicio.getText().trim().isEmpty()) {
                inicio = formato.parse(txtInicio.getText().trim());
            }

            if (!txtFim.getText().trim().isEmpty()) {
                fim = formato.parse(txtFim.getText().trim());
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                this, "Data inválida. Use o formato dd/mm/aaaa."
            );
            return;
        }

        if (inicio != null && fim != null && inicio.after(fim)) {
            JOptionPane.showMessageDialog(
                this, "A data inicial não pode ser maior que a final."
            );
            return;
        }

        String tipo = (String) cbTipo.getSelectedItem();

        int quantidade = 0;
        double total = 0;

        modelo.setRowCount(0);

        for (String[] registro : registros) {

            try {

                Date data = formato.parse(registro[0]);

                if (inicio != null && data.before(inicio)) {
                    continue;
                }

                if (fim != null && data.after(fim)) {
                    continue;
                }

                if (!tipo.equals("Todos") && !tipo.equals(registro[3])) {
                    continue;
                }

                total += Double.parseDouble(
                    registro[4].replace(",", ".")
                );

                quantidade++;

                modelo.addRow(registro);

            } catch (Exception ex) {
                // Ignora registros com informações inválidas.
            }
        }

        lblTotal.setText(
            "Total: " + quantidade +
            " atendimentos | R$ " +
            String.format("%.2f", total)
        );
    }

    // LIMPAR FILTROS
    private void limpar() {

        txtInicio.setText("");
        txtFim.setText("");

        cbTipo.setSelectedIndex(0);

        modelo.setRowCount(0);

        lblTotal.setText("Total: 0 atendimentos | R$ 0,00");
    }
}
