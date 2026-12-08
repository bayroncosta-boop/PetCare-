
package telas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import negocio.Clinica;
import modelo.Especie;

public class TelaCadastro extends JPanel {
    private Clinica clinica;

    // CORES
    private Color laranja = new Color(238, 137, 55);
    private Color fundo = new Color(249, 247, 243);
    private Color texto = new Color(55, 55, 55);

    // CONTROLE DAS TELAS
    private CardLayout layout = new CardLayout();
    private JPanel conteudo = new JPanel(layout);

    private JButton botaoAtual;

    public TelaCadastro(Clinica clinica) {
        this.clinica = clinica;
        setLayout(new BorderLayout(15, 20));
        setBackground(Color.WHITE);

        // BOTÕES DE NAVEGAÇÃO
        JPanel menu = new JPanel(new GridLayout(1, 5, 10, 0));
        menu.setBackground(Color.WHITE);

        adicionarBotao(menu, "Tutores", "tutores");
        adicionarBotao(menu, "Animais", "animais");
        adicionarBotao(menu, "Profissionais", "profissionais");
        adicionarBotao(menu, "Serviços", "servicos");
        adicionarBotao(menu, "Vacinas", "vacinas");

        // FORMULÁRIOS
        conteudo.setBackground(fundo);

        conteudo.add(criarFormulario("Cadastro de Tutores",
                "Cadastre os responsáveis pelos animais.",
                new String[] {
                        "Nome completo", "Telefone"
                }), "tutores");

        conteudo.add(criarFormulario("Cadastro de Animais",
                "Registre os animais e seus respectivos tutores.",
                new String[] {
                        "Nome do animal", "Espécie", "Porte", "Tutor"
                }), "animais");

        conteudo.add(criarFormulario("Cadastro de Profissionais",
                "Cadastre os profissionais da clínica.",
                new String[] {
                        "Nome completo", "Habilitações"
                }), "profissionais");

        conteudo.add(criarFormulario("Cadastro de Serviços",
                "Selecione o tipo, as espécies e os dados necessários ao serviço.",
                new String[] {
                        "Tipo de serviço", "Espécies permitidas",
                        "Preço base (banho ou vacinação)", "Vacina (para vacinação)"
                }), "servicos");

        conteudo.add(criarFormulario("Cadastro de Vacinas",
                "Informe a validade da vacina em dias e as espécies permitidas.",
                new String[] {
                        "Nome da vacina", "Validade padrão (dias)", "Espécies permitidas"
                }), "vacinas");

        add(menu, BorderLayout.NORTH);
        add(conteudo, BorderLayout.CENTER);

        // ABRIR PRIMEIRA TELA
        abrirTela("tutores", (JButton) menu.getComponent(0));
    }

    // CRIAR BOTÕES
    private void adicionarBotao(JPanel menu, String nome, String tela) {

        JButton botao = new JButton(nome);

        botao.setFont(new Font("Arial", Font.BOLD, 13));
        botao.setForeground(texto);
        botao.setBackground(fundo);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setOpaque(true);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        botao.addActionListener(e -> abrirTela(tela, botao));

        menu.add(botao);
    }

    // TROCAR DE FORMULÁRIO
    private void abrirTela(String nome, JButton botao) {

        layout.show(conteudo, nome);

        if (botaoAtual != null) {
            botaoAtual.setBackground(fundo);
            botaoAtual.setForeground(texto);
        }

        botao.setBackground(new Color(255, 239, 222));
        botao.setForeground(laranja);

        botaoAtual = botao;
    }

    // CRIAR FORMULÁRIO
    private JPanel criarFormulario(
            String titulo,
            String descricao,
            String[] campos) {

        JPanel pagina = new JPanel(new BorderLayout(0, 20));
        pagina.setBackground(Color.WHITE);

        pagina.setBorder(new EmptyBorder(20, 20, 20, 20));

        // CABEÇALHO
        JPanel cabecalho = new JPanel();
        cabecalho.setLayout(new BoxLayout(cabecalho, BoxLayout.Y_AXIS));
        cabecalho.setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setForeground(texto);

        JLabel lblDescricao = new JLabel(descricao);
        lblDescricao.setFont(new Font("Arial", Font.PLAIN, 13));
        lblDescricao.setForeground(Color.GRAY);

        cabecalho.add(lblTitulo);
        cabecalho.add(Box.createVerticalStrut(7));
        cabecalho.add(lblDescricao);

        // CAMPOS
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(Color.WHITE);

        ArrayList<JComponent> componentes = new ArrayList<>();
        GridBagConstraints posicao = new GridBagConstraints();
        posicao.fill = GridBagConstraints.HORIZONTAL;
        posicao.anchor = GridBagConstraints.NORTHWEST;
        posicao.weightx = 1;
        posicao.insets = new Insets(0, 0, 15, 15);

        for (String campo : campos) {

            JPanel grupo = new JPanel(new BorderLayout(0, 5));
            grupo.setBackground(Color.WHITE);

            JLabel label = new JLabel(campo);
            label.setFont(new Font("Arial", Font.BOLD, 12));
            label.setForeground(texto);

            JComponent entrada;

            if (campo.equals("Espécie")) {
                entrada = new JComboBox<>(Especie.DISPONIVEIS.toArray(new String[0]));

            } else if (campo.equals("Porte")) {
                entrada = new JComboBox<>(new String[] {
                        "Pequeno", "Médio", "Grande"
                });

            } else if (campo.equals("Tipo de serviço")) {
                entrada = new JComboBox<>(new String[] {
                        "Consulta", "Vacinação", "Banho e Tosa",
                        "Cirurgia", "Internação"
                });

            } else if (campo.equals("Tutor") || campo.equals("Vacina (para vacinação)")) {
                entrada = new JComboBox<>();

            } else if (campo.equals("Habilitações")) {
                JPanel habilitacoes = new JPanel(new GridLayout(0, 1));
                habilitacoes.setBackground(Color.WHITE);
                for (String nome : new String[] { "Consulta", "Vacinação", "Banho e Tosa", "Cirurgia", "Internação" }) {
                    habilitacoes.add(new JCheckBox(nome));
                }
                entrada = habilitacoes;

            } else if (campo.equals("Espécies permitidas")) {
                JPanel especies = new JPanel(new GridLayout(0, 1));
                especies.setBackground(Color.WHITE);
                for (String especie : Especie.DISPONIVEIS) {
                    especies.add(new JCheckBox(especie));
                }
                entrada = especies;

            } else {
                entrada = new JTextField();
            }

            entrada.setFont(new Font("Arial", Font.PLAIN, 13));
            if (!(entrada instanceof JPanel)) {
                entrada.setPreferredSize(new Dimension(200, entrada instanceof JList ? 90 : 35));
            }

            grupo.add(label, BorderLayout.NORTH);
            grupo.add(entrada, BorderLayout.CENTER);

            posicao.gridx = componentes.size() % 2;
            posicao.gridy = componentes.size() / 2;
            formulario.add(grupo, posicao);
            componentes.add(entrada);
        }

        // BOTÕES
        JButton btnLimpar = new JButton("Limpar");
        JButton btnSalvar = new JButton("Salvar");

        btnLimpar.addActionListener(e -> {

            for (JComponent campo : componentes) {

                if (campo instanceof JTextField) {
                    ((JTextField) campo).setText("");

                } else if (campo instanceof JComboBox) {
                    JComboBox<?> combo = (JComboBox<?>) campo;

                    if (combo.getItemCount() > 0) {
                        combo.setSelectedIndex(0);
                    }
                } else if (campo instanceof JList) {
                    ((JList<?>) campo).clearSelection();
                } else if (campo instanceof JPanel) {
                    for (Component opcao : ((JPanel) campo).getComponents()) {
                        if (opcao instanceof JCheckBox) ((JCheckBox) opcao).setSelected(false);
                    }
                }
            }
        });

        btnSalvar.addActionListener(e -> {

            // CADASTRO DE TUTORES
            if (titulo.equals("Cadastro de Tutores")) {

                String nome = ((JTextField) componentes.get(0)).getText().trim();
                String telefone = ((JTextField) componentes.get(1)).getText().trim();

                if (nome.isEmpty() || telefone.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Preencha o nome e o telefone do tutor.");
                    return;
                }

                try {
                    clinica.cadastrarTutor(nome, telefone);

                    JOptionPane.showMessageDialog(this,
                            "Tutor cadastrado com sucesso!");

                    for (JComponent campo : componentes) {
                        if (campo instanceof JTextField) {
                            ((JTextField) campo).setText("");
                        }
                    }

                } catch (Exception erro) {
                    JOptionPane.showMessageDialog(this,
                            "Erro ao cadastrar tutor: " + erro.getMessage());
                }
            } else if (titulo.equals("Cadastro de Profissionais")) {
                String nome = ((JTextField) componentes.get(0)).getText().trim();
                JPanel opcoes = (JPanel) componentes.get(1);
                String[] codigos = { "CONSULTA", "VACINACAO", "BANHO_E_TOSA", "CIRURGIA", "INTERNACAO" };
                ArrayList<String> habilitacoes = new ArrayList<>();
                for (int i = 0; i < codigos.length; i++) {
                    if (((JCheckBox) opcoes.getComponent(i)).isSelected()) habilitacoes.add(codigos[i]);
                }
                if (nome.isEmpty() || habilitacoes.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Informe o nome e selecione ao menos uma habilitação.");
                    return;
                }
                clinica.cadastrarProfissional(nome, habilitacoes);
                JOptionPane.showMessageDialog(this, "Profissional cadastrado com sucesso!");
                btnLimpar.doClick();
            }
        });

        btnSalvar.setBackground(laranja);
        btnSalvar.setForeground(Color.WHITE);

        btnLimpar.setBackground(fundo);
        btnLimpar.setForeground(texto);

        btnSalvar.setFocusPainted(false);
        btnLimpar.setFocusPainted(false);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoes.setBackground(Color.WHITE);

        botoes.add(btnLimpar);
        botoes.add(btnSalvar);

        // ORGANIZAÇÃO
        pagina.add(cabecalho, BorderLayout.NORTH);
        JPanel areaFormulario = new JPanel(new BorderLayout());
        areaFormulario.setBackground(Color.WHITE);
        areaFormulario.add(formulario, BorderLayout.NORTH);
        pagina.add(areaFormulario, BorderLayout.CENTER);
        pagina.add(botoes, BorderLayout.SOUTH);

        return pagina;
    }
}
