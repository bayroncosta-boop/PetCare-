package telas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TelaCadastro extends JPanel {

    private JTabbedPane abasCadastro;

    public TelaCadastro() {

        setLayout(new BorderLayout());
        setBackground(new Color(245, 246, 248));

        abasCadastro = new JTabbedPane();

        abasCadastro.addTab("Tutores", criarFormulario(
            "Cadastro de Tutores",
            "Cadastre os responsáveis pelos animais.",
            new String[]{
                "Nome completo", "CPF", "Telefone",
                "E-mail", "Endereço"
            }
        ));

        abasCadastro.addTab("Animais", criarFormulario(
            "Cadastro de Animais",
            "Registre os animais e seus respectivos tutores.",
            new String[]{
                "Nome do animal", "Espécie", "Raça",
                "Sexo", "Data de nascimento", "Peso (kg)",
                "Porte", "Tutor"
            }
        ));

        abasCadastro.addTab("Profissionais", criarFormulario(
            "Cadastro de Profissionais",
            "Cadastre os profissionais da clínica.",
            new String[]{
                "Nome completo", "CPF", "Telefone",
                "E-mail", "Registro profissional",
                "Especialidade"
            }
        ));

        abasCadastro.addTab("Serviços", criarFormulario(
            "Cadastro de Serviços",
            "Gerencie os serviços oferecidos pela clínica.",
            new String[]{
                "Nome do serviço", "Descrição",
                "Valor base (R$)", "Categoria"
            }
        ));

        add(abasCadastro, BorderLayout.CENTER);
    }

    private JPanel criarFormulario(
        String titulo,
        String descricao,
        String[] campos
    ) {

        Color corFundo = new Color(245, 246, 248);

        JPanel painel = new JPanel(new BorderLayout(0, 20));
        painel.setBackground(corFundo);
        painel.setBorder(new EmptyBorder(25, 30, 20, 30));

        // Cabeçalho
        JPanel cabecalho = new JPanel();
        cabecalho.setLayout(new BoxLayout(cabecalho, BoxLayout.Y_AXIS));
        cabecalho.setBackground(corFundo);

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 23));

        JLabel lblDescricao = new JLabel(descricao);
        lblDescricao.setFont(new Font("Arial", Font.PLAIN, 13));
        lblDescricao.setForeground(Color.GRAY);

        cabecalho.add(lblTitulo);
        cabecalho.add(Box.createVerticalStrut(6));
        cabecalho.add(lblDescricao);

        // Campos do formulário
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(corFundo);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(0, 0, 14, 20);
        gbc.anchor = GridBagConstraints.NORTH;

        int i = 0;
        for (String campo : campos) {

            JPanel grupo = new JPanel(new BorderLayout(0, 5));
            grupo.setBackground(corFundo);

            JLabel label = new JLabel(campo);
            label.setFont(new Font("Arial", Font.BOLD, 12));

            JComponent componente;

            if (campo.equals("Espécie")) {
                componente = new JComboBox<>(new String[]{
                    "Cachorro", "Gato", "Ave", "Cavalo", "Outro"
                });

            } else if (campo.equals("Sexo")) {
                componente = new JComboBox<>(new String[]{
                    "Macho", "Fêmea"
                });

            } else if (campo.equals("Porte")) {
                componente = new JComboBox<>(new String[]{
                    "Pequeno", "Médio", "Grande"
                });

            } else if (campo.equals("Categoria")) {
                componente = new JComboBox<>(new String[]{
                    "Consulta", "Vacinação", "Banho e Tosa",
                    "Cirurgia", "Internação", "Outro"
                });

            } else if (campo.equals("Tutor")) {
                componente = new JComboBox<>();

            } else {
                componente = new JTextField();
                componente.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(200, 200, 200)),
                    new EmptyBorder(4, 8, 4, 8)
                ));
            }

            componente.setPreferredSize(new Dimension(200, 32));
            componente.setFont(new Font("Arial", Font.PLAIN, 13));

            grupo.add(label, BorderLayout.NORTH);
            grupo.add(componente, BorderLayout.CENTER);

            gbc.gridx = i % 2;
            gbc.gridy = i / 2;
            gbc.weighty = 0;
            gbc.gridwidth = 1;
            formulario.add(grupo, gbc);
            i++;
        }

        // Empurra tudo para o topo
        gbc.gridx = 0;
        gbc.gridy = (i / 2) + 1;
        gbc.weighty = 1.0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 0, 0);
        formulario.add(Box.createVerticalGlue(), gbc);

        // Botões
        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        botoes.setBackground(corFundo);

        JButton btnLimpar = new JButton("Limpar");
        JButton btnSalvar = new JButton("Salvar");

        btnLimpar.setPreferredSize(new Dimension(90, 32));
        btnSalvar.setPreferredSize(new Dimension(90, 32));

        botoes.add(btnLimpar);
        botoes.add(btnSalvar);

        // Montagem
        painel.add(cabecalho, BorderLayout.NORTH);
        painel.add(formulario, BorderLayout.CENTER);
        painel.add(botoes, BorderLayout.SOUTH);

        return painel;
    }
}