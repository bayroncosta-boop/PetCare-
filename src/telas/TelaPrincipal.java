
package telas;

import negocio.Clinica;
import persistencia.Persistencia;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.time.LocalDate;
import modelo.Atendimento;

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
    private final JLabel totalAnimais = new JLabel("0");
    private final JLabel totalTutores = new JLabel("0");
    private final JLabel totalAgendamentos = new JLabel("0");
    private final JLabel totalAtendimentos = new JLabel("0");

    public TelaPrincipal() {

        if (!carregarDados()) {
            dispose();
            return;
        }

        setTitle("PetCare - Sistema Veterinário");
        setSize(1200, 750);
        setMinimumSize(new Dimension(950, 600));
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent evento) {
                if (salvarDados()) dispose();
            }
        });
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

        telaAgenda = new TelaAgenda(clinica);
        conteudo.add(
                pagina("Agenda", "Organize os horários e compromissos.", telaAgenda),
                "agenda");

        telaAtendimento = new TelaAtendimento(clinica);
        conteudo.add(
                pagina("Atendimentos", "Registre e acompanhe os atendimentos.", telaAtendimento),
                "atendimentos");

        telaHistorico = new TelaHistorico(clinica);
        conteudo.add(
                pagina("Histórico", "Consulte os atendimentos e vacinas do animal.", telaHistorico),
                "historico");

        telaRelatorio = new TelaRelatorio(clinica);
        conteudo.add(
                pagina("Relatórios", "Consulte faturamento e vacinas.", telaRelatorio),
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
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitulo = new JLabel("Sistema Veterinário");
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitulo.setForeground(Color.GRAY);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel tituloMenu = new JPanel();
        tituloMenu.setLayout(new BoxLayout(tituloMenu, BoxLayout.Y_AXIS));
        tituloMenu.setBackground(menuClaro);
        tituloMenu.setAlignmentX(Component.CENTER_ALIGNMENT);
        tituloMenu.setMaximumSize(new Dimension(190, 65));
        tituloMenu.setBorder(new EmptyBorder(0, 15, 0, 0));
        tituloMenu.add(logo);
        tituloMenu.add(Box.createVerticalStrut(5));
        tituloMenu.add(subtitulo);
        menu.add(tituloMenu);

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

        if (tela.equals("inicio")) atualizarResumo();
        if (tela.equals("agenda")) telaAgenda.atualizar();
        if (tela.equals("atendimentos")) telaAtendimento.atualizar();
        if (tela.equals("historico")) telaHistorico.atualizar();
        if (tela.equals("relatorios")) telaRelatorio.atualizar();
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
        URL caminhoImagem = TelaPrincipal.class.getResource("/assets/fundo.png");
        ImageIcon imagem = caminhoImagem == null ? new ImageIcon() : new ImageIcon(caminhoImagem);

        JPanel banner = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                if (imagem.getImageLoadStatus() == MediaTracker.COMPLETE) {
                    g.drawImage(imagem.getImage(), 0, 0, getWidth(), getHeight(), this);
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

        JPanel inferior = new JPanel(new BorderLayout(0, 12));
        inferior.setBackground(new Color(255, 248, 242));
        inferior.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 220, 190), 1, true),
                new EmptyBorder(15, 18, 15, 18)));
        JLabel tituloInferior = new JLabel("Visão da Clínica");
        tituloInferior.setFont(new Font("Arial", Font.BOLD, 21));
        tituloInferior.setForeground(texto);
        JPanel cabecalhoResumo = new JPanel(new BorderLayout(15, 0));
        cabecalhoResumo.setOpaque(false);
        cabecalhoResumo.add(tituloInferior, BorderLayout.WEST);
        JSeparator linhaResumo = new JSeparator();
        linhaResumo.setForeground(laranja);
        JPanel areaLinha = new JPanel(new GridBagLayout());
        areaLinha.setOpaque(false);
        GridBagConstraints posicaoLinha = new GridBagConstraints();
        posicaoLinha.fill = GridBagConstraints.HORIZONTAL;
        posicaoLinha.weightx = 1;
        areaLinha.add(linhaResumo, posicaoLinha);
        cabecalhoResumo.add(areaLinha, BorderLayout.CENTER);
        JPanel indicadores = new JPanel(new GridLayout(1, 4, 12, 0));
        indicadores.setOpaque(false);
        indicadores.setPreferredSize(new Dimension(0, 85));
        indicadores.add(criarIndicador("🐾", totalAnimais, "Animais cadastrados"));
        indicadores.add(criarIndicador("♟", totalTutores, "Tutores cadastrados"));
        indicadores.add(criarIndicador("▦", totalAgendamentos, "Agendamentos hoje"));
        indicadores.add(criarIndicador("✚", totalAtendimentos, "Atendimentos realizados"));
        inferior.add(cabecalhoResumo, BorderLayout.NORTH);
        inferior.add(indicadores, BorderLayout.CENTER);
        atualizarResumo();

        JPanel centro = new JPanel(new BorderLayout(15, 15));
        centro.setBackground(fundo);

        centro.add(informacoes, BorderLayout.NORTH);
        JPanel areaResumo = new JPanel(new BorderLayout());
        areaResumo.setBackground(fundo);
        areaResumo.add(inferior, BorderLayout.NORTH);
        centro.add(areaResumo, BorderLayout.CENTER);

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
        cartao.add(Box.createVerticalStrut(18));
        cartao.add(Box.createVerticalGlue());
        cartao.add(botao);

        return cartao;
    }

    private JPanel criarIndicador(String simbolo, JLabel valor, String descricao) {
        JPanel cartao = new JPanel(new BorderLayout(10, 0));
        cartao.setBackground(Color.WHITE);
        cartao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 230, 210), 1, true),
                new EmptyBorder(10, 10, 10, 10)));
        JLabel icone = new JLabel(simbolo, SwingConstants.CENTER);
        icone.setFont(new Font("Segoe UI Symbol", Font.BOLD, 25));
        icone.setForeground(new Color(255, 120, 0));
        icone.setOpaque(true);
        icone.setBackground(new Color(255, 237, 220));
        icone.setPreferredSize(new Dimension(45, 50));
        valor.setFont(new Font("Arial", Font.BOLD, 26));
        valor.setForeground(texto);
        JLabel legenda = new JLabel("<html>" + descricao + "</html>");
        legenda.setFont(new Font("Arial", Font.PLAIN, 12));
        JPanel textos = new JPanel(new BorderLayout());
        textos.setOpaque(false);
        textos.add(valor, BorderLayout.NORTH);
        textos.add(legenda, BorderLayout.CENTER);
        cartao.add(icone, BorderLayout.WEST);
        cartao.add(textos, BorderLayout.CENTER);
        return cartao;
    }

    private void atualizarResumo() {
        totalAnimais.setText(String.valueOf(clinica.listarAnimais().size()));
        totalTutores.setText(String.valueOf(clinica.listarTutores().size()));
        long hoje = clinica.listarAtendimentos().stream()
                .filter(a -> Atendimento.AGENDADO.equals(a.getStatus()) && a.getInicio().toLocalDate().equals(LocalDate.now()))
                .count();
        long realizados = clinica.listarAtendimentos().stream()
                .filter(a -> Atendimento.REALIZADO.equals(a.getStatus())).count();
        totalAgendamentos.setText(String.valueOf(hoje));
        totalAtendimentos.setText(String.valueOf(realizados));
    }

    // EXECUTAR SISTEMA
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            TelaPrincipal janela = new TelaPrincipal();
            if (janela.clinica != null) janela.setVisible(true);
        });
    }

    // CLÍNICA COMPARTILHADA
    private Clinica clinica;
    private TelaAtendimento telaAtendimento;
    private TelaAgenda telaAgenda;
    private TelaHistorico telaHistorico;
    private TelaRelatorio telaRelatorio;

    // RESPONSÁVEL POR SALVAR E CARREGAR
    private Persistencia persistencia = new Persistencia();

    // LOCAL ONDE OS DADOS SERÃO SALVOS
    private final Path caminhoDados = Path.of(System.getProperty("user.home"), "PetCare", "dados.dat");

    // CARREGAR DADOS AO ABRIR O SISTEMA
    private boolean carregarDados() {

        try {
            Files.createDirectories(caminhoDados.getParent());
            if (Files.notExists(caminhoDados)) {
                clinica = new Clinica();
                return true;
            }
            clinica = persistencia.carregar(caminhoDados.toString());
            if (clinica == null) throw new IOException("Arquivo sem dados de clínica.");
            return true;
        } catch (IOException | ClassNotFoundException | ClassCastException erro) {
            JOptionPane.showMessageDialog(this,
                    "Não foi possível carregar os dados. O arquivo existente foi preservado.\n"
                            + "Verifique o arquivo " + caminhoDados + " e tente novamente.",
                    "Erro ao carregar", JOptionPane.ERROR_MESSAGE);
            clinica = null;
            return false;
        }
    }

    // SALVAR DADOS
    public boolean salvarDados() {
        try {
            persistencia.salvar(clinica, caminhoDados.toString());
            return true;
        } catch (IOException erro) {
            JOptionPane.showMessageDialog(this,
                    "Não foi possível salvar os dados. A aplicação permanecerá aberta para você tentar novamente.",
                    "Erro ao salvar", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}
