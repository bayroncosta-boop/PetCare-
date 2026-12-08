package telas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.Animal;
import modelo.Atendimento;
import modelo.RegistroVacinal;
import negocio.Clinica;

public class TelaHistorico extends JPanel {
    private final Clinica clinica;
    private final JComboBox<Animal> animais = new JComboBox<>();
    private final DefaultTableModel atendimentos = criarModelo(
            "Data e hora", "Serviço", "Profissional", "Observações", "Valor (R$)");
    private final DefaultTableModel vacinas = criarModelo(
            "Vacina", "Data de aplicação", "Data de vencimento", "Situação");
    private final JTable tabelaAtendimentos = new JTable(atendimentos);
    private final DateTimeFormatter data = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final DateTimeFormatter dataHora = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public TelaHistorico(Clinica clinica) {
        this.clinica = clinica;
        setLayout(new BorderLayout(10, 15));
        setBackground(Color.WHITE);

        animais.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> lista, Object valor, int indice,
                    boolean selecionado, boolean foco) {
                super.getListCellRendererComponent(lista, valor, indice, selecionado, foco);
                if (valor instanceof Animal) {
                    Animal animal = (Animal) valor;
                    setText(animal.getNome() + " — " + animal.getEspecie()
                            + " | Tutor: " + animal.getTutor().getNome() + " | ID: " + animal.getId());
                }
                return this;
            }
        });
        animais.addActionListener(e -> consultar());
        JButton atualizar = new JButton("Atualizar");
        atualizar.addActionListener(e -> atualizar());
        JPanel busca = new JPanel(new FlowLayout(FlowLayout.LEFT));
        busca.setBackground(Color.WHITE);
        busca.add(new JLabel("Animal:"));
        busca.add(animais);
        busca.add(atualizar);

        tabelaAtendimentos.setRowHeight(30);
        JTable tabelaVacinas = new JTable(vacinas);
        tabelaVacinas.setRowHeight(30);
        JButton detalhes = new JButton("Ver observações");
        detalhes.addActionListener(e -> mostrarObservacoes());
        JPanel painelAtendimentos = new JPanel(new BorderLayout(0, 8));
        painelAtendimentos.add(new JScrollPane(tabelaAtendimentos), BorderLayout.CENTER);
        painelAtendimentos.add(detalhes, BorderLayout.SOUTH);

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Atendimentos realizados", painelAtendimentos);
        abas.addTab("Vacinas aplicadas", new JScrollPane(tabelaVacinas));
        add(busca, BorderLayout.NORTH);
        add(abas, BorderLayout.CENTER);
        atualizar();
    }

    private static DefaultTableModel criarModelo(String... colunas) {
        return new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };
    }

    public void atualizar() {
        Animal selecionado = (Animal) animais.getSelectedItem();
        animais.removeAllItems();
        for (Animal animal : clinica.listarAnimais()) {
            animais.addItem(animal);
        }
        if (selecionado != null) animais.setSelectedItem(selecionado);
        consultar();
    }

    private void consultar() {
        atendimentos.setRowCount(0);
        vacinas.setRowCount(0);
        Animal animal = (Animal) animais.getSelectedItem();
        if (animal == null) return;

        for (Atendimento atendimento : clinica.consultarHistorico(animal)) {
            atendimentos.addRow(new Object[] {
                    atendimento.getInicio().format(dataHora), atendimento.getServico().getNome(),
                    atendimento.getProfissional().getNome(), atendimento.getDescricaoAtendimento(),
                    String.format("%.2f", atendimento.getValorFinal())
            });
        }
        for (RegistroVacinal registro : clinica.consultarHistoricoVacinal(animal)) {
            vacinas.addRow(new Object[] {
                    registro.getVacina().getNome(), registro.getDataAplicacao().format(data),
                    registro.getDataVencimento().format(data), registro.estaVencida() ? "Vencida" : "Dentro da validade"
            });
        }
    }

    private void mostrarObservacoes() {
        int linha = tabelaAtendimentos.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um atendimento.");
            return;
        }
        String observacoes = (String) atendimentos.getValueAt(tabelaAtendimentos.convertRowIndexToModel(linha), 3);
        JTextArea texto = new JTextArea(observacoes.isBlank() ? "Nenhuma observação registrada." : observacoes, 8, 40);
        texto.setEditable(false);
        texto.setLineWrap(true);
        texto.setWrapStyleWord(true);
        JOptionPane.showMessageDialog(this, new JScrollPane(texto), "Observações", JOptionPane.INFORMATION_MESSAGE);
    }
}
