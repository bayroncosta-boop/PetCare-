package telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TelaAtendimento extends JPanel {

    private JComboBox<String> cbAnimal = new JComboBox<>();
    private JComboBox<String> cbProfissional = new JComboBox<>();
    private JComboBox<String> cbServico = new JComboBox<>();
    private JComboBox<String> cbTipo = new JComboBox<>(new String[]{
        "Consulta", "Retorno", "Vacinação", "Cirurgia",
        "Internação", "Banho e Tosa", "Emergência"
    });

    private JTextField txtData = new JTextField(hoje());
    private JTextField txtPeso = new JTextField();
    private JTextField txtTemperatura = new JTextField();
    private JTextField txtValor = new JTextField();
    private JTextField txtRetorno = new JTextField();

    private JTextArea txtQueixa = new JTextArea(2, 20);
    private JTextArea txtDiagnostico = new JTextArea(2, 20);
    private JTextArea txtTratamento = new JTextArea(2, 20);

    private DefaultTableModel modelo = new DefaultTableModel(
        new String[]{"Data", "Animal", "Profissional", "Tipo",
                     "Diagnóstico", "Valor (R$)", "Retorno"}, 0);
    private JTable tabela = new JTable(modelo);

    public TelaAtendimento() {
        setLayout(new BorderLayout(10, 10));

        // Formulário
        JPanel form = new JPanel(new GridLayout(0, 2, 5, 5));
        form.add(new JLabel("Animal"));
        form.add(cbAnimal);
        form.add(new JLabel("Profissional"));
        form.add(cbProfissional);
        form.add(new JLabel("Serviço"));
        form.add(cbServico);
        form.add(new JLabel("Tipo de atendimento"));
        form.add(cbTipo);
        form.add(new JLabel("Data (dd/mm/aaaa)"));
        form.add(txtData);
        form.add(new JLabel("Valor cobrado (R$)"));
        form.add(txtValor);
        form.add(new JLabel("Peso atual (kg)"));
        form.add(txtPeso);
        form.add(new JLabel("Temperatura (°C)"));
        form.add(txtTemperatura);
        form.add(new JLabel("Data de retorno (dd/mm/aaaa)"));
        form.add(txtRetorno);
        form.add(new JLabel("Queixa / Motivo"));
        form.add(new JScrollPane(txtQueixa));
        form.add(new JLabel("Diagnóstico"));
        form.add(new JScrollPane(txtDiagnostico));
        form.add(new JLabel("Tratamento / Prescrição"));
        form.add(new JScrollPane(txtTratamento));

        JButton btnRegistrar = new JButton("Registrar");
        JButton btnLimpar = new JButton("Limpar");
        btnRegistrar.addActionListener(e -> registrar());
        btnLimpar.addActionListener(e -> limpar());

        JPanel botoesForm = new JPanel();
        botoesForm.add(btnLimpar);
        botoesForm.add(btnRegistrar);

        JPanel topo = new JPanel(new BorderLayout());
        topo.add(form, BorderLayout.CENTER);
        topo.add(botoesForm, BorderLayout.SOUTH);

        // Botões da tabela
        JButton btnDetalhes = new JButton("Ver detalhes");
        JButton btnRemover = new JButton("Remover");
        btnDetalhes.addActionListener(e -> verDetalhes());
        btnRemover.addActionListener(e -> remover());

        JPanel botoesTabela = new JPanel();
        botoesTabela.add(btnDetalhes);
        botoesTabela.add(btnRemover);

        JPanel centro = new JPanel(new BorderLayout());
        centro.add(new JScrollPane(tabela), BorderLayout.CENTER);
        centro.add(botoesTabela, BorderLayout.SOUTH);

        add(new JScrollPane(topo), BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
    }

    private static String hoje() {
        return new SimpleDateFormat("dd/MM/yyyy").format(new Date());
    }

    private void registrar() {
        String data = txtData.getText().trim();
        String retorno = txtRetorno.getText().trim();
        String diagnostico = txtDiagnostico.getText().trim();
        double valor = 0;

        if (diagnostico.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o diagnóstico.");
            return;
        }
        if (!data.matches("\\d{2}/\\d{2}/\\d{4}")) {
            JOptionPane.showMessageDialog(this, "Data inválida. Use dd/mm/aaaa.");
            return;
        }
        if (!retorno.isEmpty() && !retorno.matches("\\d{2}/\\d{2}/\\d{4}")) {
            JOptionPane.showMessageDialog(this, "Retorno inválido. Use dd/mm/aaaa.");
            return;
        }

        try {
            if (!txtValor.getText().trim().isEmpty())
                valor = Double.parseDouble(txtValor.getText().trim().replace(",", "."));
            if (!txtPeso.getText().trim().isEmpty())
                Double.parseDouble(txtPeso.getText().trim().replace(",", "."));
            if (!txtTemperatura.getText().trim().isEmpty())
                Double.parseDouble(txtTemperatura.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Valor, peso ou temperatura inválidos.");
            return;
        }

        modelo.addRow(new Object[]{
            data,
            cbAnimal.getSelectedItem(),
            cbProfissional.getSelectedItem(),
            cbTipo.getSelectedItem(),
            diagnostico.replace("\n", " "),
            String.format("%.2f", valor),
            retorno.isEmpty() ? "-" : retorno
        });
        limpar();
    }

    private void verDetalhes() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um atendimento.");
            return;
        }
        String texto = "";
        for (int c = 0; c < modelo.getColumnCount(); c++) {
            texto += modelo.getColumnName(c) + ": " + modelo.getValueAt(linha, c) + "\n";
        }
        JOptionPane.showMessageDialog(this, texto);
    }

    private void remover() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um atendimento.");
            return;
        }
        modelo.removeRow(linha);
    }

    private void limpar() {
        txtData.setText(hoje());
        txtPeso.setText("");
        txtTemperatura.setText("");
        txtValor.setText("");
        txtRetorno.setText("");
        txtQueixa.setText("");
        txtDiagnostico.setText("");
        txtTratamento.setText("");
        cbTipo.setSelectedIndex(0);
    }
}