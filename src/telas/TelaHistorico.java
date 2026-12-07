package telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.regex.Pattern;

public class TelaHistorico extends JPanel {

    private JTextField txtBusca = new JTextField(20);

    private DefaultTableModel modelo = new DefaultTableModel(
        new String[]{"Data", "Animal", "Profissional", "Tipo",
                     "Diagnóstico", "Valor (R$)"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private JTable tabela = new JTable(modelo);
    private TableRowSorter<DefaultTableModel> filtro = new TableRowSorter<>(modelo);

    public TelaHistorico() {
        setLayout(new BorderLayout(10, 10));
        tabela.setRowSorter(filtro);

        // Busca
        JButton btnBuscar = new JButton("Buscar");
        JButton btnLimpar = new JButton("Limpar");
        btnBuscar.addActionListener(e -> buscar());
        btnLimpar.addActionListener(e -> {
            txtBusca.setText("");
            buscar();
        });

        JPanel topo = new JPanel();
        topo.add(new JLabel("Buscar (animal, tipo, diagnóstico...)"));
        topo.add(txtBusca);
        topo.add(btnBuscar);
        topo.add(btnLimpar);

        // Botão da tabela
        JButton btnDetalhes = new JButton("Ver detalhes");
        btnDetalhes.addActionListener(e -> verDetalhes());

        JPanel base = new JPanel();
        base.add(btnDetalhes);

        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(base, BorderLayout.SOUTH);
    }

    // Use este método para enviar registros de outras telas
    public void adicionarRegistro(String data, String animal, String profissional,
                                  String tipo, String diagnostico, String valor) {
        modelo.addRow(new Object[]{data, animal, profissional, tipo, diagnostico, valor});
    }

    private void buscar() {
        String texto = txtBusca.getText().trim();
        if (texto.isEmpty()) {
            filtro.setRowFilter(null);
        } else {
            filtro.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(texto)));
        }
    }

    private void verDetalhes() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um registro.");
            return;
        }
        linha = tabela.convertRowIndexToModel(linha);

        String texto = "";
        for (int c = 0; c < modelo.getColumnCount(); c++) {
            texto += modelo.getColumnName(c) + ": " + modelo.getValueAt(linha, c) + "\n";
        }
        JOptionPane.showMessageDialog(this, texto);
    }
}