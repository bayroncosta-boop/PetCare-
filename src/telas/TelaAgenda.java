
package telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class TelaAgenda extends JPanel {

    // CORES
    private Color laranja = new Color(238, 137, 55);
    private Color fundo = new Color(249, 247, 243);
    private Color texto = new Color(55, 55, 55);

    // CAMPOS
    private JComboBox<String> cbAnimal = new JComboBox<>();
    private JComboBox<String> cbProfissional = new JComboBox<>();
    private JComboBox<String> cbServico = new JComboBox<>();

    private JTextField txtData = new JTextField();
    private JTextField txtHora = new JTextField();
    private JTextField txtDataFim = new JTextField();
    private JTextField txtHoraFim = new JTextField();
    private JTextField txtSala = new JTextField();

    // TABELA
    private DefaultTableModel modelo = new DefaultTableModel(
        new String[]{"Início", "Fim", "Sala", "Animal", "Profissional", "Serviço", "Status"}, 0
    ) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };

    private JTable tabela = new JTable(modelo);

    public TelaAgenda() {

        setLayout(new BorderLayout(15, 20));
        setBackground(Color.WHITE);

        // FORMULÁRIO
        JPanel form = new JPanel(new GridLayout(4, 4, 15, 12));
        form.setBackground(fundo);
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        form.add(new JLabel("Animal"));
        form.add(cbAnimal);

        form.add(new JLabel("Profissional"));
        form.add(cbProfissional);

        form.add(new JLabel("Serviço"));
        form.add(cbServico);

        form.add(new JLabel("Sala"));
        form.add(txtSala);

        form.add(new JLabel("Data de início (dd/mm/aaaa)"));
        form.add(txtData);

        form.add(new JLabel("Horário de início (hh:mm)"));
        form.add(txtHora);

        form.add(new JLabel("Data de término (dd/mm/aaaa)"));
        form.add(txtDataFim);

        form.add(new JLabel("Horário de término (hh:mm)"));
        form.add(txtHoraFim);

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
        JButton btnCancelar = new JButton("Cancelar");

        btnCancelar.addActionListener(e -> mudarStatus("Cancelado"));

        btnCancelar.setBackground(fundo);
        btnCancelar.setForeground(texto);

        JPanel botoesTabela = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoesTabela.setBackground(Color.WHITE);

        botoesTabela.add(btnCancelar);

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
        String dataFim = txtDataFim.getText().trim();
        String horaFim = txtHoraFim.getText().trim();
        String sala = txtSala.getText().trim();

        if (cbAnimal.getSelectedItem() == null || cbProfissional.getSelectedItem() == null
                || cbServico.getSelectedItem() == null || sala.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione animal, profissional e serviço e informe a sala.");
            return;
        }

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm")
                .withResolverStyle(ResolverStyle.STRICT);
        try {
            LocalDateTime inicio = LocalDateTime.parse(data + " " + hora, formato);
            LocalDateTime fim = LocalDateTime.parse(dataFim + " " + horaFim, formato);
            if (!fim.isAfter(inicio)) {
                JOptionPane.showMessageDialog(this, "O término deve ser depois do início.");
                return;
            }
        } catch (DateTimeParseException erro) {
            JOptionPane.showMessageDialog(this, "Informe datas válidas (dd/mm/aaaa) e horários válidos (hh:mm).");
            return;
        }

        modelo.addRow(new Object[]{
            data + " " + hora,
            dataFim + " " + horaFim,
            sala,
            cbAnimal.getSelectedItem(),
            cbProfissional.getSelectedItem(),
            cbServico.getSelectedItem(),
            "Agendado"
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

        modelo.setValueAt(status, linha, 6);
    }

    // LIMPAR CAMPOS
    private void limpar() {

        txtData.setText("");
        txtHora.setText("");
        txtDataFim.setText("");
        txtHoraFim.setText("");
        txtSala.setText("");
    }
}
