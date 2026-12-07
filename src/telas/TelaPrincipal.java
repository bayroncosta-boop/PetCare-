package telas;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    private JTabbedPane abas;

    public TelaPrincipal() {

        setTitle("PetCare - Sistema Veterinário");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Criando as abas
        abas = new JTabbedPane();

        // Tela inicial
        JPanel inicio = new JPanel();
        inicio.setLayout(new BoxLayout(inicio, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("PetCare");
        titulo.setFont(new Font("Arial", Font.BOLD, 32));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel mensagem = new JLabel(
            "Bem-vindo ao Sistema Veterinário"
        );
        mensagem.setFont(new Font("Arial", Font.PLAIN, 18));
        mensagem.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel descricao = new JLabel(
            "Gerenciamento de cadastros, consultas e atendimentos."
        );
        descricao.setAlignmentX(Component.CENTER_ALIGNMENT);

        inicio.add(Box.createVerticalStrut(100));
        inicio.add(titulo);
        inicio.add(Box.createVerticalStrut(15));
        inicio.add(mensagem);
        inicio.add(Box.createVerticalStrut(10));
        inicio.add(descricao);

        // Adicionando as telas
        abas.addTab("Início", inicio);
        abas.addTab("Cadastros", new TelaCadastro());
        abas.addTab("Agenda", new TelaAgenda());
        abas.addTab("Atendimentos", new TelaAtendimento());
        abas.addTab("Histórico", new TelaHistorico());
        abas.addTab("Relatórios", new TelaRelatorio());

        add(abas);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            TelaPrincipal tela = new TelaPrincipal();
            tela.setVisible(true);
        });
    }
}
