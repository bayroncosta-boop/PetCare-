
package telas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import negocio.Clinica;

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
        JPanel menu = new JPanel(new GridLayout(1, 4, 10, 0));
        menu.setBackground(Color.WHITE);

        adicionarBotao(menu, "Tutores", "tutores");
        adicionarBotao(menu, "Animais", "animais");
        adicionarBotao(menu, "Profissionais", "profissionais");
        adicionarBotao(menu, "Serviços", "servicos");

        // FORMULÁRIOS
        conteudo.setBackground(fundo);

        conteudo.add(criarFormulario("Cadastro de Tutores",
                "Cadastre os responsáveis pelos animais.",
                new String[] {
                        "Nome completo", "CPF", "Telefone",
                        "E-mail", "Endereço"
                }), "tutores");

        conteudo.add(criarFormulario("Cadastro de Animais",
                "Registre os animais e seus respectivos tutores.",
                new String[] {
                        "Nome do animal", "Espécie", "Raça",
                        "Sexo", "Data de nascimento", "Peso (kg)",
                        "Porte", "Tutor"
                }), "animais");

        conteudo.add(criarFormulario("Cadastro de Profissionais",
                "Cadastre os profissionais da clínica.",
                new String[] {
                        "Nome completo", "CPF", "Telefone",
                        "E-mail", "Registro profissional",
                        "Especialidade"
                }), "profissionais");

        conteudo.add(criarFormulario("Cadastro de Serviços",
                "Gerencie os serviços oferecidos pela clínica.",
                new String[] {
                        "Nome do serviço", "Descrição",
                        "Valor base (R$)", "Categoria"
                }), "servicos");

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
        JPanel formulario = new JPanel(new GridLayout(0, 2, 15, 15));
        formulario.setBackground(Color.WHITE);

        ArrayList<JComponent> componentes = new ArrayList<>();

        for (String campo : campos) {

            JPanel grupo = new JPanel(new BorderLayout(0, 5));
            grupo.setBackground(Color.WHITE);

            JLabel label = new JLabel(campo);
            label.setFont(new Font("Arial", Font.BOLD, 12));
            label.setForeground(texto);

            JComponent entrada;

            if (campo.equals("Espécie")) {
                entrada = new JComboBox<>(new String[] {
                        "Cachorro", "Gato", "Ave", "Cavalo", "Outro"
                });

            } else if (campo.equals("Sexo")) {
                entrada = new JComboBox<>(new String[] {
                        "Macho", "Fêmea"
                });

            } else if (campo.equals("Porte")) {
                entrada = new JComboBox<>(new String[] {
                        "Pequeno", "Médio", "Grande"
                });

            } else if (campo.equals("Categoria")) {
                entrada = new JComboBox<>(new String[] {
                        "Consulta", "Vacinação", "Banho e Tosa",
                        "Cirurgia", "Internação", "Outro"
                });

            } else if (campo.equals("Tutor")) {
                entrada = new JComboBox<>();

            } else {
                entrada = new JTextField();
            }

            entrada.setFont(new Font("Arial", Font.PLAIN, 13));
            entrada.setPreferredSize(new Dimension(200, 35));

            grupo.add(label, BorderLayout.NORTH);
            grupo.add(entrada, BorderLayout.CENTER);

            formulario.add(grupo);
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
                }
            }
        });

        btnSalvar.addActionListener(e -> {

            // CADASTRO DE TUTORES
            if (titulo.equals("Cadastro de Tutores")) {

                String nome = ((JTextField) componentes.get(0)).getText().trim();
                String telefone = ((JTextField) componentes.get(2)).getText().trim();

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
        pagina.add(formulario, BorderLayout.CENTER);
        pagina.add(botoes, BorderLayout.SOUTH);

        return pagina;
    }
}
