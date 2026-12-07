package telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaAgenda extends JPanel {

    private JComboBox<String> cbAnimal = new JComboBox<>();
    private JComboBox<String> cbProfissional = new JComboBox<>();
    private JComboBox<String> cbServico = new JComboBox<>();
    private JComboBox<String> cbStatus = new JComboBox<>(new String[]{
        "Agendado", "Confirmado", "Concluído", "Cancelado"
    });
    private JTextField txtData = new JTextField();
    private JTextField txtHora = new JTextField();

    private DefaultTableModel modelo = new DefaultTableModel(
        new String[]{"Data", "Hora", "Animal", "Profissional", "Serviço", "Status"}, 0);
    private JTable tabela = new JTable(modelo);

    public TelaAgenda() {
        setLayout(new BorderLayout(10, 10));

        // Formulário
        JPanel form = new JPanel(new GridLayout(6, 2, 5, 5));
        form.add(new JLabel("Animal"));
        form.add(cbAnimal);
        form.add(new JLabel("Profissional"));
        form.add(cbProfissional);
        form.add(new JLabel("Serviço"));
        form.add(cbServico);
        form.add(new JLabel("Data (dd/mm/aaaa)"));
        form.add(txtData);
        form.add(new JLabel("Hora (hh:mm)"));
        form.add(txtHora);
        form.add(new JLabel("Status"));
        form.add(cbStatus);

        JButton btnAgendar = new JButton("Agendar");
        JButton btnLimpar = new JButton("Limpar");
        btnAgendar.addActionListener(e -> agendar());
        btnLimpar.addActionListener(e -> limpar());

        JPanel botoesForm = new JPanel();
        botoesForm.add(btnLimpar);
        botoesForm.add(btnAgendar);

        JPanel topo = new JPanel(new BorderLayout());
        topo.add(form, BorderLayout.CENTER);
        topo.add(botoesForm, BorderLayout.SOUTH);

        // Botões da tabela
        JButton btnConfirmar = new JButton("Confirmar");
        JButton btnCancelar = new JButton("Cancelar");
        JButton btnRemover = new JButton("Remover");
        btnConfirmar.addActionListener(e -> mudarStatus("Confirmado"));
        btnCancelar.addActionListener(e -> mudarStatus("Cancelado"));
        btnRemover.addActionListener(e -> remover());

        JPanel botoesTabela = new JPanel();
        botoesTabela.add(btnConfirmar);
        botoesTabela.add(btnCancelar);
        botoesTabela.add(btnRemover);

        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(botoesTabela, BorderLayout.SOUTH);
    }

    private void agendar() {
        String data = txtData.getText().trim();
        String hora = txtHora.getText().trim();

        if (!data.matches("\\d{2}/\\d{2}/\\d{4}")) {
            JOptionPane.showMessageDialog(this, "Data inválida. Use dd/mm/aaaa.");
            return;
        }
        if (!hora.matches("([01]\\d|2[0-3]):[0-5]\\d")) {
            JOptionPane.showMessageDialog(this, "Hora inválida. Use hh:mm.");
            return;
        }

        modelo.addRow(new Object[]{
            data, hora,
            cbAnimal.getSelectedItem(),
            cbProfissional.getSelectedItem(),
            cbServico.getSelectedItem(),
            cbStatus.getSelectedItem()
        });
        limpar();
    }

    private void mudarStatus(String status) {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um agendamento.");
            return;
        }
        modelo.setValueAt(status, linha, 5);
    }

    private void remover() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um agendamento.");
            return;
        }
        modelo.removeRow(linha);
    }

    private void limpar() {
        txtData.setText("");
        txtHora.setText("");
        cbStatus.setSelectedIndex(0);
    }
}