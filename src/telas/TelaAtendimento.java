
package telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TelaAtendimento extends JPanel {

    // CORES
    private Color laranja = new Color(238, 137, 55);
    private Color fundo = new Color(249, 247, 243);
    private Color texto = new Color(55, 55, 55);

    // CAMPOS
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

    private JTextArea txtQueixa = new JTextArea(3, 20);
    private JTextArea txtDiagnostico = new JTextArea(3, 20);
    private JTextArea txtTratamento = new JTextArea(3, 20);

    // TABELA
    private DefaultTableModel modelo = new DefaultTableModel(
        new String[]{"Data", "Animal", "Profissional", "Tipo",
            "Diagnóstico", "Valor (R$)", "Retorno"}, 0
    );

    private JTable tabela = new JTable(modelo);

    public TelaAtendimento() {

        setLayout(new BorderLayout(15, 20));
        setBackground(Color.WHITE);

        // DADOS DO ATENDIMENTO
        JPanel form = new JPanel(new GridLayout(0, 4, 12, 10));
        form.setBackground(fundo);
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        form.add(new JLabel("Animal"));
        form.add(cbAnimal);

        form.add(new JLabel("Profissional"));
        form.add(cbProfissional);

        form.add(new JLabel("Serviço"));
        form.add(cbServico);

        form.add(new JLabel("Tipo de atendimento"));
        form.add(cbTipo);

        form.add(new JLabel("Data"));
        form.add(txtData);

        form.add(new JLabel("Valor (R$)"));
        form.add(txtValor);

        form.add(new JLabel("Peso (kg)"));
        form.add(txtPeso);

        form.add(new JLabel("Temperatura (°C)"));
        form.add(txtTemperatura);

        form.add(new JLabel("Data de retorno"));
        form.add(txtRetorno);

        // INFORMAÇÕES CLÍNICAS
        JPanel clinico = new JPanel(new GridLayout(1, 3, 12, 10));
        clinico.setBackground(Color.WHITE);

        clinico.add(criarCampo("Queixa / Motivo", txtQueixa));
        clinico.add(criarCampo("Diagnóstico", txtDiagnostico));
        clinico.add(criarCampo("Tratamento / Prescrição", txtTratamento));

        // FORMULÁRIO COMPLETO
        JPanel formulario = new JPanel(new BorderLayout(0, 15));
        formulario.setBackground(Color.WHITE);

        JLabel tituloForm = new JLabel("Dados do atendimento");
        tituloForm.setFont(new Font("Arial", Font.BOLD, 17));
        tituloForm.setForeground(texto);

        JPanel dados = new JPanel(new BorderLayout(0, 10));
        dados.setBackground(Color.WHITE);
        dados.add(tituloForm, BorderLayout.NORTH);
        dados.add(form, BorderLayout.CENTER);

        formulario.add(dados, BorderLayout.NORTH);
        formulario.add(clinico, BorderLayout.CENTER);

        // BOTÕES
        JButton btnRegistrar = new JButton("Registrar");
        JButton btnLimpar = new JButton("Limpar");

        btnRegistrar.addActionListener(e -> registrar());
        btnLimpar.addActionListener(e -> limpar());

        btnRegistrar.setBackground(laranja);
        btnRegistrar.setForeground(Color.WHITE);

        btnLimpar.setBackground(fundo);
        btnLimpar.setForeground(texto);

        btnRegistrar.setFocusPainted(false);
        btnLimpar.setFocusPainted(false);

        JPanel botoesForm = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoesForm.setBackground(Color.WHITE);
        botoesForm.add(btnLimpar);
        botoesForm.add(btnRegistrar);

        formulario.add(botoesForm, BorderLayout.SOUTH);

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
        JButton btnDetalhes = new JButton("Ver detalhes");
        JButton btnRemover = new JButton("Remover");

        btnDetalhes.addActionListener(e -> verDetalhes());
        btnRemover.addActionListener(e -> remover());

        btnDetalhes.setBackground(laranja);
        btnDetalhes.setForeground(Color.WHITE);

        btnRemover.setBackground(fundo);
        btnRemover.setForeground(texto);

        JPanel botoesTabela = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoesTabela.setBackground(Color.WHITE);
        botoesTabela.add(btnDetalhes);
        botoesTabela.add(btnRemover);

        // TABELA COMPLETA
        JPanel painelTabela = new JPanel(new BorderLayout(0, 10));
        painelTabela.setBackground(Color.WHITE);

        JLabel tituloTabela = new JLabel("Atendimentos registrados");
        tituloTabela.setFont(new Font("Arial", Font.BOLD, 17));
        tituloTabela.setForeground(texto);

        painelTabela.add(tituloTabela, BorderLayout.NORTH);
        painelTabela.add(new JScrollPane(tabela), BorderLayout.CENTER);
        painelTabela.add(botoesTabela, BorderLayout.SOUTH);

        // ORGANIZAÇÃO FINAL
        add(formulario, BorderLayout.NORTH);
        add(painelTabela, BorderLayout.CENTER);
    }

    // CRIAR CAMPO DE TEXTO MAIOR
    private JPanel criarCampo(String nome, JTextArea campo) {

        JPanel painel = new JPanel(new BorderLayout(0, 5));
        painel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel(nome);
        titulo.setFont(new Font("Arial", Font.BOLD, 12));
        titulo.setForeground(texto);

        campo.setLineWrap(true);
        campo.setWrapStyleWord(true);
        campo.setFont(new Font("Arial", Font.PLAIN, 13));
        campo.setBorder(BorderFactory.createEmptyBorder(7, 7, 7, 7));

        painel.add(titulo, BorderLayout.NORTH);
        painel.add(new JScrollPane(campo), BorderLayout.CENTER);

        return painel;
    }

    // DATA ATUAL
    private static String hoje() {
        return new SimpleDateFormat("dd/MM/yyyy").format(new Date());
    }

    // REGISTRAR ATENDIMENTO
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
            JOptionPane.showMessageDialog(this, "Data inválida.");
            return;
        }

        if (!retorno.isEmpty() &&
            !retorno.matches("\\d{2}/\\d{2}/\\d{4}")) {

            JOptionPane.showMessageDialog(this, "Retorno inválido.");
            return;
        }

        try {

            if (!txtValor.getText().trim().isEmpty())
                valor = Double.parseDouble(txtValor.getText().trim().replace(",", "."));

            if (!txtPeso.getText().trim().isEmpty())
                Double.parseDouble(txtPeso.getText().trim().replace(",", "."));

            if (!txtTemperatura.getText().trim().isEmpty())
                Double.parseDouble(txtTemperatura.getText().trim().replace(",", "."));

        } catch (NumberFormatException e) {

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

    // VER DETALHES
    private void verDetalhes() {

        int linha = tabela.getSelectedRow();

        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um atendimento.");
            return;
        }

        String detalhes = "";

        for (int i = 0; i < modelo.getColumnCount(); i++) {
            detalhes += modelo.getColumnName(i) + ": "
                + modelo.getValueAt(linha, i) + "\n";
        }

        JOptionPane.showMessageDialog(this, detalhes);
    }

    // REMOVER
    private void remover() {

        int linha = tabela.getSelectedRow();

        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um atendimento.");
            return;
        }

        modelo.removeRow(linha);
    }

    // LIMPAR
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
