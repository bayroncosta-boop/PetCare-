package telas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.Atendimento;
import modelo.Pagamento;
import modelo.Profissional;
import negocio.Clinica;
import servico.Cirurgia;
import servico.Internacao;
import servico.Servico;

public class TelaAtendimento extends JPanel {
    private final Clinica clinica;
    private final DefaultTableModel modelo = new DefaultTableModel(
            new String[] {"ID", "Data e hora", "Animal", "Profissional", "Serviço", "Status", "Valor", "Saldo"}, 0) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };
    private final JTable tabela = new JTable(modelo);
    private final JTextArea descricao = new JTextArea(3, 20);
    private final JTextField dias = new JTextField();
    private final JTextField horas = new JTextField();
    private final JTextField materiais = new JTextField();
    private final JTextField valorPago = new JTextField();
    private final JSpinner parcelas = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
    private final JComboBox<String> forma = new JComboBox<>(new String[] {"Dinheiro", "Cartão", "Pix"});
    private final JLabel detalhesPagamento = new JLabel("Selecione um atendimento realizado.");
    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm")
            .withResolverStyle(ResolverStyle.STRICT);

    public TelaAtendimento(Clinica clinica) {
        this.clinica = clinica;
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setRowHeight(30);
        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) mostrarSelecao();
        });

        JPanel lista = new JPanel(new BorderLayout(0, 5));
        lista.add(new JLabel("Selecione um atendimento agendado ou realizado"), BorderLayout.NORTH);
        lista.add(new JScrollPane(tabela), BorderLayout.CENTER);
        JButton atualizar = new JButton("Atualizar lista");
        atualizar.addActionListener(e -> atualizar());
        lista.add(atualizar, BorderLayout.SOUTH);

        JPanel realizacao = new JPanel(new BorderLayout(5, 5));
        JPanel campos = new JPanel(new GridLayout(0, 2, 8, 8));
        campos.add(new JLabel("Dias de internação"));
        campos.add(dias);
        campos.add(new JLabel("Horas de cirurgia"));
        campos.add(horas);
        campos.add(new JLabel("Custo dos materiais (R$)"));
        campos.add(materiais);
        realizacao.add(campos, BorderLayout.NORTH);
        JPanel observacoes = new JPanel(new BorderLayout());
        observacoes.add(new JLabel("Observações / procedimentos realizados"), BorderLayout.NORTH);
        descricao.setLineWrap(true);
        descricao.setWrapStyleWord(true);
        observacoes.add(new JScrollPane(descricao), BorderLayout.CENTER);
        realizacao.add(observacoes, BorderLayout.CENTER);
        JButton realizar = new JButton("Concluir atendimento");
        realizar.addActionListener(e -> realizar());
        realizacao.add(realizar, BorderLayout.SOUTH);

        JPanel pagamento = new JPanel(new BorderLayout(5, 5));
        JPanel camposPagamento = new JPanel(new GridLayout(0, 2, 8, 8));
        camposPagamento.add(new JLabel("Forma de pagamento"));
        camposPagamento.add(forma);
        camposPagamento.add(new JLabel("Quantidade de parcelas"));
        camposPagamento.add(parcelas);
        camposPagamento.add(new JLabel("Valor a pagar agora (R$)"));
        camposPagamento.add(valorPago);
        pagamento.add(detalhesPagamento, BorderLayout.NORTH);
        JPanel areaPagamento = new JPanel(new BorderLayout());
        areaPagamento.add(camposPagamento, BorderLayout.NORTH);
        pagamento.add(areaPagamento, BorderLayout.CENTER);
        JButton pagar = new JButton("Registrar pagamento / parcela");
        pagar.addActionListener(e -> pagar());
        pagamento.add(pagar, BorderLayout.SOUTH);

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Realizar atendimento", realizacao);
        abas.addTab("Pagamento", pagamento);
        JButton retorno = new JButton("Agendar retorno do atendimento selecionado");
        retorno.addActionListener(e -> agendarRetorno());
        JPanel inferior = new JPanel(new BorderLayout(0, 5));
        inferior.add(abas, BorderLayout.CENTER);
        inferior.add(retorno, BorderLayout.SOUTH);
        JSplitPane divisao = new JSplitPane(JSplitPane.VERTICAL_SPLIT, lista, inferior);
        divisao.setResizeWeight(0.5);
        add(divisao, BorderLayout.CENTER);
        atualizar();
    }

    public void atualizar() {
        int id = tabela.getSelectedRow() < 0 ? -1 : (int) modelo.getValueAt(tabela.getSelectedRow(), 0);
        modelo.setRowCount(0);
        for (Atendimento atendimento : clinica.listarAtendimentos()) {
            if (Atendimento.CANCELADO.equals(atendimento.getStatus())) continue;
            double saldo = atendimento.getPagamento() == null ? atendimento.getValorFinal()
                    : atendimento.getPagamento().calcularSaldoDevedor();
            modelo.addRow(new Object[] {atendimento.getId(), atendimento.getInicio().format(formato),
                    atendimento.getAnimal().getNome(), atendimento.getProfissional().getNome(),
                    atendimento.getServico().getNome(), atendimento.getStatus(),
                    Atendimento.REALIZADO.equals(atendimento.getStatus()) ? String.format("%.2f", atendimento.getValorFinal()) : "-",
                    Atendimento.REALIZADO.equals(atendimento.getStatus()) ? String.format("%.2f", saldo) : "-"});
            if (atendimento.getId() == id) tabela.setRowSelectionInterval(modelo.getRowCount() - 1, modelo.getRowCount() - 1);
        }
        mostrarSelecao();
    }

    private Atendimento selecionado() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um atendimento.");
            return null;
        }
        return clinica.getAtendimento((int) modelo.getValueAt(linha, 0));
    }

    private void mostrarSelecao() {
        int linha = tabela.getSelectedRow();
        Atendimento atendimento = linha < 0 ? null : clinica.getAtendimento((int) modelo.getValueAt(linha, 0));
        boolean agendado = atendimento != null && Atendimento.AGENDADO.equals(atendimento.getStatus());
        dias.setEnabled(agendado && atendimento.getServico() instanceof Internacao);
        horas.setEnabled(agendado && atendimento.getServico() instanceof Cirurgia);
        materiais.setEnabled(agendado && atendimento.getServico() instanceof Cirurgia);
        descricao.setEnabled(agendado);
        descricao.setText(atendimento == null ? "" : atendimento.getDescricaoAtendimento());
        dias.setText(atendimento != null && atendimento.getDiasInternacao() > 0 ? String.valueOf(atendimento.getDiasInternacao()) : "");
        horas.setText(atendimento != null && atendimento.getHorasCirurgia() > 0 ? String.valueOf(atendimento.getHorasCirurgia()) : "");
        materiais.setText(atendimento != null && atendimento.getServico() instanceof Cirurgia ? String.valueOf(atendimento.getCustoMateriais()) : "");
        boolean realizado = atendimento != null && Atendimento.REALIZADO.equals(atendimento.getStatus());
        Pagamento pagamento = realizado ? atendimento.getPagamento() : null;
        boolean pendente = realizado && (pagamento == null || !pagamento.estaQuitado());
        valorPago.setEnabled(pendente);
        parcelas.setEnabled(pendente && pagamento == null);
        forma.setEnabled(pendente && pagamento == null);
        if (atendimento == null || !Atendimento.REALIZADO.equals(atendimento.getStatus())) {
            detalhesPagamento.setText("Selecione um atendimento realizado.");
        } else {
            double saldo = pagamento == null ? atendimento.getValorFinal() : pagamento.calcularSaldoDevedor();
            detalhesPagamento.setText(String.format("Valor: R$ %.2f | Saldo: R$ %.2f%s",
                    atendimento.getValorFinal(), saldo, pagamento == null ? " | Pagamento não registrado" : " | Forma: " + pagamento.getFormaPagamento() + " | Parcelas: " + pagamento.getQuantidadeParcelas()));
        }
    }

    private void realizar() {
        Atendimento atendimento = selecionado();
        if (atendimento == null) return;
        if (!Atendimento.AGENDADO.equals(atendimento.getStatus())) {
            JOptionPane.showMessageDialog(this, "Selecione um atendimento agendado.");
            return;
        }
        try {
            int quantidadeDias = atendimento.getServico() instanceof Internacao ? Integer.parseInt(dias.getText().trim()) : 0;
            double quantidadeHoras = atendimento.getServico() instanceof Cirurgia ? numero(horas.getText()) : 0;
            double custo = atendimento.getServico() instanceof Cirurgia ? numero(materiais.getText()) : 0;
            if (atendimento.getServico() instanceof Internacao && quantidadeDias <= 0) throw new IllegalArgumentException("Informe pelo menos um dia de internação.");
            if (atendimento.getServico() instanceof Cirurgia && (quantidadeHoras <= 0 || custo < 0)) throw new IllegalArgumentException("Informe horas maiores que zero e custo de materiais válido.");
            atendimento.setDiasInternacao(quantidadeDias);
            atendimento.setHorasCirurgia(quantidadeHoras);
            atendimento.setCustoMateriais(custo);
            atendimento.setDescricaoAtendimento(descricao.getText().trim());
            clinica.realizarAtendimento(atendimento.getId());
            JOptionPane.showMessageDialog(this, String.format("Atendimento realizado. Valor: R$ %.2f", atendimento.getValorFinal()));
            atualizar();
        } catch (NumberFormatException erro) {
            JOptionPane.showMessageDialog(this, "Informe dias, horas e materiais com valores numéricos válidos.");
        } catch (IllegalArgumentException | IllegalStateException erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage());
        }
    }

    private double numero(String texto) {
        return Double.parseDouble(texto.trim().replace(',', '.'));
    }

    private void pagar() {
        Atendimento atendimento = selecionado();
        if (atendimento == null) return;
        if (!Atendimento.REALIZADO.equals(atendimento.getStatus())) {
            JOptionPane.showMessageDialog(this, "Conclua o atendimento antes de registrar o pagamento.");
            return;
        }
        try {
            double valor = numero(valorPago.getText());
            if (atendimento.getPagamento() == null) {
                clinica.registrarPagamento(atendimento.getId(), valor, (int) parcelas.getValue(), (String) forma.getSelectedItem());
            } else {
                clinica.pagarParcela(atendimento.getId(), valor);
            }
            valorPago.setText("");
            JOptionPane.showMessageDialog(this, "Pagamento registrado.");
            atualizar();
        } catch (NumberFormatException erro) {
            JOptionPane.showMessageDialog(this, "Informe um valor de pagamento válido.");
        } catch (IllegalArgumentException | IllegalStateException erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage());
        }
    }

    private void agendarRetorno() {
        Atendimento origem = selecionado();
        if (origem == null) return;
        if (!Atendimento.REALIZADO.equals(origem.getStatus())) {
            JOptionPane.showMessageDialog(this, "Selecione um atendimento realizado para agendar o retorno.");
            return;
        }
        JComboBox<Profissional> profissional = new JComboBox<>(clinica.listarProfissionais().toArray(new Profissional[0]));
        profissional.setRenderer((lista, valor, indice, selecionado, foco) -> new JLabel(valor == null ? "" : valor.getNome()));
        JComboBox<Servico> servico = new JComboBox<>(clinica.listarServicos().toArray(new Servico[0]));
        servico.setRenderer((lista, valor, indice, selecionado, foco) -> new JLabel(valor == null ? "" : valor.getNome()));
        JTextField sala = new JTextField();
        JTextField inicio = new JTextField();
        JTextField fim = new JTextField();
        JPanel campos = new JPanel(new GridLayout(0, 2, 5, 5));
        campos.add(new JLabel("Profissional")); campos.add(profissional);
        campos.add(new JLabel("Serviço")); campos.add(servico);
        campos.add(new JLabel("Sala")); campos.add(sala);
        campos.add(new JLabel("Início (dd/mm/aaaa hh:mm)")); campos.add(inicio);
        campos.add(new JLabel("Fim (dd/mm/aaaa hh:mm)")); campos.add(fim);
        if (JOptionPane.showConfirmDialog(this, campos, "Agendar retorno", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        try {
            clinica.agendarRetorno(origem.getId(), (Profissional) profissional.getSelectedItem(),
                    (Servico) servico.getSelectedItem(), sala.getText().trim(),
                    LocalDateTime.parse(inicio.getText().trim(), formato), LocalDateTime.parse(fim.getText().trim(), formato));
            JOptionPane.showMessageDialog(this, "Retorno agendado.");
            atualizar();
        } catch (DateTimeParseException erro) {
            JOptionPane.showMessageDialog(this, "Informe datas e horários válidos no formato indicado.");
        } catch (IllegalArgumentException | IllegalStateException erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage());
        }
    }
}
