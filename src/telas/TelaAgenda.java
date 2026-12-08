
package telas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import modelo.Animal;
import modelo.Atendimento;
import modelo.Profissional;
import negocio.Clinica;
import servico.Servico;
import servico.Cirurgia;
import servico.Internacao;

public class TelaAgenda extends JPanel {
    private final Clinica clinica;

    // CORES
    private Color laranja = new Color(238, 137, 55);
    private Color fundo = new Color(249, 247, 243);
    private Color texto = new Color(55, 55, 55);

    // CAMPOS
    private JComboBox<Animal> cbAnimal = new JComboBox<>();
    private JComboBox<Profissional> cbProfissional = new JComboBox<>();
    private JComboBox<Servico> cbServico = new JComboBox<>();

    private JTextField txtData = new JTextField();
    private JTextField txtHora = new JTextField();
    private JTextField txtDataFim = new JTextField();
    private JTextField txtHoraFim = new JTextField();
    private JTextField txtSala = new JTextField();
    private JTextField txtDias = new JTextField();
    private JTextField txtHoras = new JTextField();
    private JTextField txtMateriais = new JTextField();

    // TABELA
    private DefaultTableModel modelo = new DefaultTableModel(
        new String[]{"ID", "Início", "Fim", "Sala", "Animal", "Profissional", "Serviço", "Status", "Valor estimado (R$)"}, 0
    ) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };

    private JTable tabela = new JTable(modelo);

    public TelaAgenda(Clinica clinica) {
        this.clinica = clinica;
        cbAnimal.setRenderer(criarRenderizador());
        cbProfissional.setRenderer(criarRenderizador());
        cbServico.setRenderer(criarRenderizador());

        setLayout(new BorderLayout(15, 20));
        setBackground(Color.WHITE);

        // FORMULÁRIO
        JPanel form = new JPanel(new GridLayout(0, 4, 15, 12));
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

        form.add(new JLabel("Dias previstos (internação)"));
        form.add(txtDias);
        form.add(new JLabel("Horas previstas (cirurgia)"));
        form.add(txtHoras);
        form.add(new JLabel("Materiais previstos (R$)"));
        form.add(txtMateriais);
        cbServico.addActionListener(e -> atualizarCamposValor());
        atualizarCamposValor();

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

        btnCancelar.addActionListener(e -> cancelar());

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
            Servico servico = (Servico) cbServico.getSelectedItem();
            int dias = 0;
            double horas = 0;
            double materiais = 0;
            if (servico instanceof Internacao) {
                dias = Integer.parseInt(txtDias.getText().trim());
                if (dias <= 0) throw new IllegalArgumentException("Informe dias previstos maiores que zero.");
            } else if (servico instanceof Cirurgia) {
                horas = Double.parseDouble(txtHoras.getText().trim().replace(',', '.'));
                materiais = Double.parseDouble(txtMateriais.getText().trim().replace(',', '.'));
                if (!Double.isFinite(horas) || horas <= 0 || !Double.isFinite(materiais) || materiais < 0)
                    throw new IllegalArgumentException("Informe horas maiores que zero e custo de materiais válido.");
            }
            Atendimento atendimento = clinica.agendar((Animal) cbAnimal.getSelectedItem(),
                    (Profissional) cbProfissional.getSelectedItem(), servico, sala, inicio, fim);
            atendimento.setDiasInternacao(dias);
            atendimento.setHorasCirurgia(horas);
            atendimento.setCustoMateriais(materiais);
            JOptionPane.showMessageDialog(this, String.format("Atendimento agendado. Valor estimado: R$ %.2f", atendimento.calcularValor()));
            atualizar();
            limpar();
        } catch (DateTimeParseException erro) {
            JOptionPane.showMessageDialog(this, "Informe datas válidas (dd/mm/aaaa) e horários válidos (hh:mm).");
        } catch (NumberFormatException erro) {
            JOptionPane.showMessageDialog(this, "Informe valores numéricos válidos para a estimativa.");
        } catch (IllegalArgumentException | IllegalStateException erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage());
        }
    }

    // ALTERAR STATUS
    private void cancelar() {

        int linha = tabela.getSelectedRow();

        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um agendamento.");
            return;
        }

        try {
            clinica.cancelar((int) modelo.getValueAt(linha, 0));
            atualizar();
        } catch (IllegalArgumentException | IllegalStateException erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage());
        }
    }

    public void atualizar() {
        cbAnimal.removeAllItems();
        for (Animal animal : clinica.listarAnimais()) cbAnimal.addItem(animal);
        cbProfissional.removeAllItems();
        for (Profissional profissional : clinica.listarProfissionais()) cbProfissional.addItem(profissional);
        cbServico.removeAllItems();
        for (Servico servico : clinica.listarServicos()) cbServico.addItem(servico);

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        modelo.setRowCount(0);
        for (Atendimento atendimento : clinica.listarAtendimentos()) {
            modelo.addRow(new Object[]{atendimento.getId(), atendimento.getInicio().format(formato),
                    atendimento.getFim().format(formato), atendimento.getSala(), atendimento.getAnimal().getNome(),
                    atendimento.getProfissional().getNome(), atendimento.getServico().getNome(), atendimento.getStatus(), valorEstimado(atendimento)});
        }
    }

    private void atualizarCamposValor() {
        Servico servico = (Servico) cbServico.getSelectedItem();
        txtDias.setEnabled(servico instanceof Internacao);
        txtHoras.setEnabled(servico instanceof Cirurgia);
        txtMateriais.setEnabled(servico instanceof Cirurgia);
    }

    private String valorEstimado(Atendimento atendimento) {
        if (Atendimento.REALIZADO.equals(atendimento.getStatus()))
            return String.format("%.2f", atendimento.getValorFinal());
        try {
            return String.format("%.2f", atendimento.calcularValor());
        } catch (IllegalArgumentException erro) {
            return "Não informado";
        }
    }

    private <T> ListCellRenderer<? super T> criarRenderizador() {
        return new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> lista, Object valor, int indice,
                    boolean selecionado, boolean foco) {
                super.getListCellRendererComponent(lista, valor, indice, selecionado, foco);
                if (valor instanceof Animal) {
                    Animal animal = (Animal) valor;
                    setText(animal.getNome() + " (ID: " + animal.getId() + ")");
                } else if (valor instanceof Profissional) {
                    Profissional profissional = (Profissional) valor;
                    setText(profissional.getNome() + " (ID: " + profissional.getId() + ")");
                } else if (valor instanceof Servico) {
                    Servico servico = (Servico) valor;
                    String nome = servico.getNome();
                    if (servico instanceof servico.Vacinacao) {
                        nome += " - " + ((servico.Vacinacao) servico).getVacina().getNome();
                    }
                    setText(nome);
                }
                return this;
            }
        };
    }

    // LIMPAR CAMPOS
    private void limpar() {

        txtData.setText("");
        txtHora.setText("");
        txtDataFim.setText("");
        txtHoraFim.setText("");
        txtSala.setText("");
        txtDias.setText("");
        txtHoras.setText("");
        txtMateriais.setText("");
    }
}
