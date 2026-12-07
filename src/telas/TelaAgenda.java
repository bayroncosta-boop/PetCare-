
package telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaAgenda extends JPanel {

    // CORES
    private Color laranja = new Color(238, 137, 55);
    private Color fundo = new Color(249, 247, 243);
    private Color texto = new Color(55, 55, 55);

    // CAMPOS
    private JComboBox<String> cbAnimal = new JComboBox<>();
    private JComboBox<String> cbProfissional = new JComboBox<>();
    private JComboBox<String> cbServico = new JComboBox<>();

    private JComboBox<String> cbStatus = new JComboBox<>(
        new String[]{"Agendado", "Confirmado", "Concluído", "Cancelado"}
    );

    private JTextField txtData = new JTextField();
    private JTextField txtHora = new JTextField();

    // TABELA
    private DefaultTableModel modelo = new DefaultTableModel(
        new String[]{"Data", "Hora", "Animal", "Profissional", "Serviço", "Status"}, 0
    );

    private JTable tabela = new JTable(modelo);

    public TelaAgenda() {

        setLayout(new BorderLayout(15, 20));
        setBackground(Color.WHITE);

        // FORMULÁRIO
        JPanel form = new JPanel(new GridLayout(6, 2, 15, 12));
        form.setBackground(fundo);
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        form.add(new JLabel("Animal"));
        form.add(cbAnimal);

        form.add(new JLabel("Profissional"));
        form.add(cbProfissional);

        form.add(new JLabel("Serviço"));
        form.add(cbServico);

        form.add(new JLabel("Data (dd/mm/aaaa)"));
        form.add(txtData);

        form.add(new JLabel("Horário (hh:mm)"));
        form.add(txtHora);

        form.add(new JLabel("Status"));
        form.add(cbStatus);

        // BOTÕES DO FORMULÁRIO
        JButton btnLimpar = new JButton("Limpar");
        JButton btnAgendar = new JButton("Agendar");

        btnLimpar.addActionListener(e -> limpar());
        btnAgendar.addActionListener(e -> agendar());

        btnLimpar.setBackground(fundo);
        btnAgendar.setBackground(laranja);

        btnLimpar.setForeground(texto);
        btnAgendar.setForeground(Color.WHITE);

        btnLimpar.setFocusPainted(false);
        btnAgendar.setFocusPainted(false);

        JPanel botoesForm = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoesForm.setBackground(Color.WHITE);

        botoesForm.add(btnLimpar);
        botoesForm.add(btnAgendar);

        JPanel topo = new JPanel(new BorderLayout(0, 10));
        topo.setBackground(Color.WHITE);

        JLabel tituloForm = new JLabel("Novo agendamento");
        tituloForm.setFont(new Font("Arial", Font.BOLD, 17));
        tituloForm.setForeground(texto);

        topo.add(tituloForm, BorderLayout.NORTH);
        topo.add(form, BorderLayout.CENTER);
        topo.add(botoesForm, BorderLayout.SOUTH);

        // APARÊNCIA DA TABELA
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
        tabela.getTableHeader().setPreferredSize(new Dimension(0, 38));

        // BOTÕES DA TABELA
        JButton btnConfirmar = new JButton("Confirmar");
        JButton btnCancelar = new JButton("Cancelar");
        JButton btnRemover = new JButton("Remover");

        btnConfirmar.addActionListener(e -> mudarStatus("Confirmado"));
        btnCancelar.addActionListener(e -> mudarStatus("Cancelado"));
        btnRemover.addActionListener(e -> remover());

        btnConfirmar.setBackground(laranja);
        btnConfirmar.setForeground(Color.WHITE);

        btnCancelar.setBackground(fundo);
        btnCancelar.setForeground(texto);

        btnRemover.setBackground(fundo);
        btnRemover.setForeground(texto);

        JPanel botoesTabela = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoesTabela.setBackground(Color.WHITE);

        botoesTabela.add(btnConfirmar);
        botoesTabela.add(btnCancelar);
        botoesTabela.add(btnRemover);

        // ORGANIZAÇÃO FINAL
        JPanel painelTabela = new JPanel(new BorderLayout(0, 10));
        painelTabela.setBackground(Color.WHITE);

        JLabel tituloTabela = new JLabel("Agendamentos");
        tituloTabela.setFont(new Font("Arial", Font.BOLD, 17));
        tituloTabela.setForeground(texto);

        painelTabela.add(tituloTabela, BorderLayout.NORTH);
        painelTabela.add(new JScrollPane(tabela), BorderLayout.CENTER);
        painelTabela.add(botoesTabela, BorderLayout.SOUTH);

        add(topo, BorderLayout.NORTH);
        add(painelTabela, BorderLayout.CENTER);
    }

    // AGENDAR
    private void agendar() {

        String data = txtData.getText().trim();
        String hora = txtHora.getText().trim();

        if (!data.matches("\\d{2}/\\d{2}/\\d{4}")) {
            JOptionPane.showMessageDialog(this, "Data inválida. Use dd/mm/aaaa.");
            return;
        }

        if (!hora.matches("([01]\\d|2[0-3]):[0-5]\\d")) {
            JOptionPane.showMessageDialog(this, "Horário inválido. Use hh:mm.");
            return;
        }

        modelo.addRow(new Object[]{
            data,
            hora,
            cbAnimal.getSelectedItem(),
            cbProfissional.getSelectedItem(),
            cbServico.getSelectedItem(),
            cbStatus.getSelectedItem()
        });

        limpar();
    }

    // ALTERAR STATUS
    private void mudarStatus(String status) {

        int linha = tabela.getSelectedRow();

        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um agendamento.");
            return;
        }

        modelo.setValueAt(status, linha, 5);
    }

    // REMOVER
    private void remover() {

        int linha = tabela.getSelectedRow();

        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um agendamento.");
            return;
        }

        modelo.removeRow(linha);
    }

    // LIMPAR CAMPOS
    private void limpar() {

        txtData.setText("");
        txtHora.setText("");
        cbStatus.setSelectedIndex(0);
    }
}
