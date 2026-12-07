
package telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.regex.Pattern;

public class TelaHistorico extends JPanel {

    // CORES
    private Color laranja = new Color(238, 137, 55);
    private Color fundo = new Color(249, 247, 243);
    private Color texto = new Color(55, 55, 55);

    // BUSCA
    private JTextField txtBusca = new JTextField(20);

    // TABELA
    private DefaultTableModel modelo = new DefaultTableModel(
        new String[]{"Data", "Animal", "Profissional", "Tipo",
            "Diagnóstico", "Valor (R$)"}, 0) {

        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };

    private JTable tabela = new JTable(modelo);

    private TableRowSorter<DefaultTableModel> filtro =
        new TableRowSorter<>(modelo);

    public TelaHistorico() {

        setLayout(new BorderLayout(15, 20));
        setBackground(Color.WHITE);

        // CABEÇALHO DA BUSCA
        JPanel busca = new JPanel(new BorderLayout(10, 10));
        busca.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Pesquisar atendimentos");
        titulo.setFont(new Font("Arial", Font.BOLD, 17));
        titulo.setForeground(texto);

        JLabel descricao = new JLabel(
            "Busque registros por animal, tipo ou diagnóstico."
        );
        descricao.setForeground(Color.GRAY);

        JPanel informacao = new JPanel();
        informacao.setLayout(new BoxLayout(informacao, BoxLayout.Y_AXIS));
        informacao.setBackground(Color.WHITE);

        informacao.add(titulo);
        informacao.add(Box.createVerticalStrut(5));
        informacao.add(descricao);

        JButton btnBuscar = new JButton("Buscar");
        JButton btnLimpar = new JButton("Limpar");

        btnBuscar.addActionListener(e -> buscar());

        btnLimpar.addActionListener(e -> {
            txtBusca.setText("");
            buscar();
        });

        btnBuscar.setBackground(laranja);
        btnBuscar.setForeground(Color.WHITE);

        btnLimpar.setBackground(fundo);
        btnLimpar.setForeground(texto);

        btnBuscar.setFocusPainted(false);
        btnLimpar.setFocusPainted(false);

        JPanel campoBusca = new JPanel(new BorderLayout(10, 0));
        campoBusca.setBackground(Color.WHITE);

        txtBusca.setPreferredSize(new Dimension(200, 35));

        campoBusca.add(txtBusca, BorderLayout.CENTER);
        campoBusca.add(btnBuscar, BorderLayout.EAST);
        campoBusca.add(btnLimpar, BorderLayout.WEST);

        busca.add(informacao, BorderLayout.NORTH);
        busca.add(campoBusca, BorderLayout.CENTER);

        // TABELA
        tabela.setRowSorter(filtro);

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

        // BOTÃO DETALHES
        JButton btnDetalhes = new JButton("Ver detalhes");

        btnDetalhes.setBackground(laranja);
        btnDetalhes.setForeground(Color.WHITE);
        btnDetalhes.setFocusPainted(false);

        btnDetalhes.addActionListener(e -> verDetalhes());

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoes.setBackground(Color.WHITE);
        botoes.add(btnDetalhes);

        // TABELA COMPLETA
        JPanel painelTabela = new JPanel(new BorderLayout(0, 10));
        painelTabela.setBackground(Color.WHITE);

        JLabel tituloTabela = new JLabel("Registros de atendimentos");
        tituloTabela.setFont(new Font("Arial", Font.BOLD, 17));
        tituloTabela.setForeground(texto);

        painelTabela.add(tituloTabela, BorderLayout.NORTH);
        painelTabela.add(new JScrollPane(tabela), BorderLayout.CENTER);
        painelTabela.add(botoes, BorderLayout.SOUTH);

        // ORGANIZAÇÃO FINAL
        add(busca, BorderLayout.NORTH);
        add(painelTabela, BorderLayout.CENTER);
    }

    // ADICIONAR REGISTRO
    public void adicionarRegistro(
        String data,
        String animal,
        String profissional,
        String tipo,
        String diagnostico,
        String valor
    ) {

        modelo.addRow(new Object[]{
            data, animal, profissional, tipo, diagnostico, valor
        });
    }

    // BUSCAR
    private void buscar() {

        String texto = txtBusca.getText().trim();

        if (texto.isEmpty()) {
            filtro.setRowFilter(null);
        } else {
            filtro.setRowFilter(
                RowFilter.regexFilter(
                    "(?i)" + Pattern.quote(texto)
                )
            );
        }
    }

    // VER DETALHES
    private void verDetalhes() {

        int linha = tabela.getSelectedRow();

        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um registro.");
            return;
        }

        linha = tabela.convertRowIndexToModel(linha);

        String detalhes = "";

        for (int i = 0; i < modelo.getColumnCount(); i++) {

            detalhes += modelo.getColumnName(i) + ": "
                + modelo.getValueAt(linha, i) + "\n";
        }

        JOptionPane.showMessageDialog(this, detalhes);
    }
}
