
package telas;

import negocio.Clinica;
import persistencia.Persistencia;
import java.io.File;
import java.io.IOException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class TelaPrincipal extends JFrame {

    // CORES
    private Color laranja = new Color(238, 137, 55);
    private Color fundo = new Color(249, 247, 243);
    private Color texto = new Color(55, 55, 55);
    private Color menuClaro = Color.WHITE;
    private Color selecionado = new Color(255, 239, 222);

    // CONTROLE DAS TELAS
    private CardLayout layout = new CardLayout();
    private JPanel conteudo = new JPanel(layout);

    private ArrayList<JButton> botoes = new ArrayList<>();
    private JButton botaoAtual;

    public TelaPrincipal() {

        // CARREGAR OS DADOS ANTES DE ABRIR AS TELAS
        carregarDados();

        setTitle("PetCare - Sistema Veterinário");
        setSize(1200, 750);
        setMinimumSize(new Dimension(950, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // MENU LATERAL
        JPanel menu = criarMenu();

        // ÁREA DAS TELAS
        conteudo.setBackground(fundo);

        conteudo.add(telaInicial(), "inicio");

        conteudo.add(
                pagina("Cadastros", "Gerencie os dados do sistema.", new TelaCadastro(clinica)),
                "cadastros");

        conteudo.add(
                pagina("Agenda", "Organize os horários e compromissos.", new TelaAgenda()),
                "agenda");

        conteudo.add(
                pagina("Atendimentos", "Registre e acompanhe os atendimentos.", new TelaAtendimento()),
                "atendimentos");

        conteudo.add(
                pagina("Histórico", "Consulte os atendimentos registrados.", new TelaHistorico()),
                "historico");

        conteudo.add(
                pagina("Relatórios", "Visualize os resultados dos atendimentos.", new TelaRelatorio()),
                "relatorios");

        add(menu, BorderLayout.WEST);
        add(conteudo, BorderLayout.CENTER);

        // ABRIR TELA INICIAL
        layout.show(conteudo, "inicio");
    }

    // MENU LATERAL
    private JPanel criarMenu() {

        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(menuClaro);
        menu.setPreferredSize(new Dimension(220, 0));
        menu.setBorder(new EmptyBorder(25, 15, 20, 15));

        JLabel logo = new JLabel("PetCare");
        logo.setFont(new Font("Arial", Font.BOLD, 27));
        logo.setForeground(laranja);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel("Sistema Veterinário");
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitulo.setForeground(Color.GRAY);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        menu.add(logo);
        menu.add(Box.createVerticalStrut(5));
        menu.add(subtitulo);

        menu.add(Box.createVerticalStrut(40));

        adicionarBotao(menu, "Início", "inicio");
        adicionarBotao(menu, "Cadastros", "cadastros");
        adicionarBotao(menu, "Agenda", "agenda");
        adicionarBotao(menu, "Atendimentos", "atendimentos");
        adicionarBotao(menu, "Histórico", "historico");
        adicionarBotao(menu, "Relatórios", "relatorios");

        menu.add(Box.createVerticalGlue());

        JLabel rodape = new JLabel("PetCare © 2026");
        rodape.setFont(new Font("Arial", Font.PLAIN, 11));
        rodape.setForeground(Color.GRAY);
        rodape.setAlignmentX(Component.CENTER_ALIGNMENT);

        menu.add(rodape);

        return menu;
    }

    // CRIAR BOTÕES DO MENU
    private void adicionarBotao(JPanel menu, String nome, String tela) {

        JButton botao = new JButton(nome);

        botao.setMaximumSize(new Dimension(190, 45));
        botao.setPreferredSize(new Dimension(190, 45));
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);

        botao.setHorizontalAlignment(SwingConstants.LEFT);
        botao.setBorder(new EmptyBorder(10, 15, 10, 10));

        botao.setFont(new Font("Arial", Font.PLAIN, 14));
        botao.setBackground(menuClaro);
        botao.setForeground(texto);

        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setOpaque(true);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        botao.addActionListener(e -> abrirTela(tela, botao));

        botoes.add(botao);
        menu.add(botao);
        menu.add(Box.createVerticalStrut(8));
    }

    // TROCAR DE TELA
    private void abrirTela(String tela, JButton botao) {

        layout.show(conteudo, tela);

        if (botaoAtual != null) {
            botaoAtual.setBackground(menuClaro);
            botaoAtual.setForeground(texto);
        }

        botao.setBackground(selecionado);
        botao.setForeground(laranja);

        botaoAtual = botao;
    }

    // ORGANIZAÇÃO DAS PÁGINAS
    private JPanel pagina(String titulo, String descricao, JPanel tela) {

        JPanel painel = new JPanel(new BorderLayout(15, 20));
        painel.setBackground(fundo);
        painel.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel nome = new JLabel(titulo);
        nome.setFont(new Font("Arial", Font.BOLD, 24));
        nome.setForeground(texto);

        JLabel detalhe = new JLabel(descricao);
        detalhe.setFont(new Font("Arial", Font.PLAIN, 13));
        detalhe.setForeground(Color.GRAY);

        JPanel cabecalho = new JPanel();
        cabecalho.setLayout(new BoxLayout(cabecalho, BoxLayout.Y_AXIS));
        cabecalho.setBackground(fundo);

        cabecalho.add(nome);
        cabecalho.add(Box.createVerticalStrut(5));
        cabecalho.add(detalhe);

        JPanel cartao = new JPanel(new BorderLayout());
        cartao.setBackground(Color.WHITE);
        cartao.setBorder(new EmptyBorder(20, 20, 20, 20));

        tela.setOpaque(false);
        cartao.add(tela, BorderLayout.CENTER);

        painel.add(cabecalho, BorderLayout.NORTH);
        painel.add(cartao, BorderLayout.CENTER);

        return painel;
    }

    // TELA INICIAL
    private JPanel telaInicial() {

        JPanel painel = new JPanel(new BorderLayout(20, 20));
        painel.setBackground(fundo);
        painel.setBorder(new EmptyBorder(20, 25, 20, 25));

        // IMAGEM DE FUNDO
        ImageIcon imagem = new ImageIcon("imagens/fundo.png");

        JPanel banner = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                if (imagem.getImageLoadStatus() == MediaTracker.COMPLETE) {
                    g.drawImage(
                            imagem.getImage(),
                            0, 0,
                            getWidth(), getHeight(),
                            this);
                }
            }
        };

        banner.setLayout(new BorderLayout());
        banner.setPreferredSize(new Dimension(700, 250));

        // TEXTO DE BOAS-VINDAS
        JPanel boasVindas = new JPanel();
        boasVindas.setLayout(new BoxLayout(boasVindas, BoxLayout.Y_AXIS));
        boasVindas.setOpaque(false);
        boasVindas.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel titulo = new JLabel("Bem-vindo ao PetCare!");
        titulo.setFont(new Font("Arial", Font.BOLD, 29));
        titulo.setForeground(texto);

        JLabel descricao = new JLabel(
                "Cuidando dos animais com organização e carinho.");
        descricao.setFont(new Font("Arial", Font.PLAIN, 15));
        descricao.setForeground(texto);

        boasVindas.add(titulo);
        boasVindas.add(Box.createVerticalStrut(10));
        boasVindas.add(descricao);

        banner.add(boasVindas, BorderLayout.NORTH);

        // ÁREA DE CONTEÚDO
        JPanel informacoes = new JPanel(new GridLayout(1, 3, 15, 15));
        informacoes.setBackground(fundo);

        informacoes.add(criarCartao(
                "Cadastros",
                "Organize os dados dos tutores, animais, profissionais e serviços.",
                "cadastros"));

        informacoes.add(criarCartao(
                "Agenda",
                "Consulte e organize os compromissos da clínica.",
                "agenda"));

        informacoes.add(criarCartao(
                "Atendimentos",
                "Registre consultas e acompanhe os cuidados dos animais.",
                "atendimentos"));

        // SEGUNDA ÁREA
        JPanel inferior = new JPanel(new GridLayout(1, 2, 15, 15));
        inferior.setBackground(fundo);

        inferior.add(criarInformacao(
                "Organização",
                "Mantenha os cadastros e os compromissos da clínica em um só lugar."));

        inferior.add(criarInformacao(
                "Acompanhamento",
                "Consulte o histórico e os relatórios para acompanhar os atendimentos."));

        JPanel centro = new JPanel(new BorderLayout(15, 15));
        centro.setBackground(fundo);

        centro.add(informacoes, BorderLayout.NORTH);
        centro.add(inferior, BorderLayout.CENTER);

        painel.add(banner, BorderLayout.NORTH);
        painel.add(centro, BorderLayout.CENTER);

        return painel;
    }

    // CARTÕES COM ATALHOS
    private JPanel criarCartao(String titulo, String descricao, String tela) {

        JPanel cartao = new JPanel();
        cartao.setLayout(new BoxLayout(cartao, BoxLayout.Y_AXIS));
        cartao.setBackground(Color.WHITE);
        cartao.setBorder(new EmptyBorder(20, 15, 20, 15));

        JLabel nome = new JLabel(titulo);
        nome.setFont(new Font("Arial", Font.BOLD, 18));
        nome.setForeground(laranja);

        JLabel detalhe = new JLabel(
                "<html><div style='width:180px'>" + descricao + "</div></html>");
        detalhe.setFont(new Font("Arial", Font.PLAIN, 13));
        detalhe.setForeground(texto);

        JButton botao = new JButton("Acessar");

        botao.setBackground(selecionado);
        botao.setForeground(laranja);
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        botao.addActionListener(e -> {
            for (JButton b : botoes) {
                if (b.getText().equals(titulo)) {
                    abrirTela(tela, b);
                    break;
                }
            }
        });

        cartao.add(nome);
        cartao.add(Box.createVerticalStrut(12));
        cartao.add(detalhe);
        cartao.add(Box.createVerticalGlue());
        cartao.add(botao);

        return cartao;
    }

    // CARTÕES INFORMATIVOS
    private JPanel criarInformacao(String titulo, String descricao) {

        JPanel cartao = new JPanel();
        cartao.setLayout(new BoxLayout(cartao, BoxLayout.Y_AXIS));
        cartao.setBackground(new Color(255, 248, 239));
        cartao.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel nome = new JLabel(titulo);
        nome.setFont(new Font("Arial", Font.BOLD, 17));
        nome.setForeground(texto);

        JLabel detalhe = new JLabel(
                "<html><div style='width:250px'>" + descricao + "</div></html>");
        detalhe.setFont(new Font("Arial", Font.PLAIN, 13));
        detalhe.setForeground(Color.GRAY);

        cartao.add(nome);
        cartao.add(Box.createVerticalStrut(10));
        cartao.add(detalhe);

        return cartao;
    }

    // EXECUTAR SISTEMA
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new TelaPrincipal().setVisible(true);
        });
    }

    // CLÍNICA COMPARTILHADA
    private Clinica clinica;

    // RESPONSÁVEL POR SALVAR E CARREGAR
    private Persistencia persistencia = new Persistencia();

    // LOCAL ONDE OS DADOS SERÃO SALVOS
    private String caminhoDados = "dados.dat";

    // CARREGAR DADOS AO ABRIR O SISTEMA
    private void carregarDados() {

        File arquivo = new File(caminhoDados);

        if (arquivo.exists()) {

            try {
                clinica = persistencia.carregar(caminhoDados);

                System.out.println("Dados carregados com sucesso.");

            } catch (Exception erro) {

                JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível carregar os dados: " + erro.getMessage());

                clinica = new Clinica();
            }

        } else {

            clinica = new Clinica();

            System.out.println("Novo cadastro da clínica iniciado.");
        }
    }

    // SALVAR DADOS
    public void salvarDados() {

        try {

            persistencia.salvar(clinica, caminhoDados);

            System.out.println("Dados salvos com sucesso.");

        } catch (IOException erro) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao salvar os dados: " + erro.getMessage());
        }
    }
}
