package telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TelaRelatorio extends JPanel {

    private JTextField txtInicio = new JTextField(8);
    private JTextField txtFim = new JTextField(8);
    private JComboBox<String> cbTipo = new JComboBox<>(new String[]{
        "Todos", "Consulta", "Retorno", "Vacinação", "Cirurgia",
        "Internação", "Banho e Tosa", "Emergência"
    });
    private JLabel lblTotal = new JLabel("Total: 0 atendimentos | R$ 0,00");

    private DefaultTableModel modelo = new DefaultTableModel(
        new String[]{"Data", "Animal", "Profissional", "Tipo", "Valor (R$)"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private JTable tabela = new JTable(modelo);

    private List<String[]> registros = new ArrayList<>();
    private SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

    public TelaRelatorio() {
        setLayout(new BorderLayout(10, 10));
        formato.setLenient(false);

        // Filtros
        JButton btnGerar = new JButton("Gerar");
        JButton btnLimpar = new JButton("Limpar");
        btnGerar.addActionListener(e -> gerar());
        btnLimpar.addActionListener(e -> limpar());

        JPanel topo = new JPanel();
        topo.add(new JLabel("De (dd/mm/aaaa)"));
        topo.add(txtInicio);
        topo.add(new JLabel("Até"));
        topo.add(txtFim);
        topo.add(new JLabel("Tipo"));
        topo.add(cbTipo);
        topo.add(btnGerar);
        topo.add(btnLimpar);

        JPanel base = new JPanel();
        base.add(lblTotal);

        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(base, BorderLayout.SOUTH);
    }

    // Use este método para enviar registros de outras telas
    public void adicionarRegistro(String data, String animal, String profissional,
                                  String tipo, String valor) {
        registros.add(new String[]{data, animal, profissional, tipo, valor});
    }

    private void gerar() {
        Date inicio = null;
        Date fim = null;

        try {
            if (!txtInicio.getText().trim().isEmpty())
                inicio = formato.parse(txtInicio.getText().trim());
            if (!txtFim.getText().trim().isEmpty())
                fim = formato.parse(txtFim.getText().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Data inválida. Use dd/mm/aaaa.");
            return;
        }

        String tipo = (String) cbTipo.getSelectedItem();
        int quantidade = 0;
        double total = 0;
        modelo.setRowCount(0);

        for (String[] r : registros) {
            try {
                Date data = formato.parse(r[0]);
                if (inicio != null && data.before(inicio)) continue;
                if (fim != null && data.after(fim)) continue;
                if (!tipo.equals("Todos") && !tipo.equals(r[3])) continue;

                total += Double.parseDouble(r[4].replace(",", "."));
                quantidade++;
                modelo.addRow(r);
            } catch (Exception ex) {
                // ignora registros com data ou valor inválido
            }
        }

        lblTotal.setText("Total: " + quantidade + " atendimentos | R$ "
            + String.format("%.2f", total));
    }

    private void limpar() {
        txtInicio.setText("");
        txtFim.setText("");
        cbTipo.setSelectedIndex(0);
        modelo.setRowCount(0);
        lblTotal.setText("Total: 0 atendimentos | R$ 0,00");
    }
}