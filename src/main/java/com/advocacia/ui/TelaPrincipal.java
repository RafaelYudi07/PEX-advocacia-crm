package com.advocacia.ui;

import com.advocacia.repository.ClienteRepository;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    private final ClienteRepository repository;

    public TelaPrincipal() {
        repository = new ClienteRepository();
        configurarJanela();
        construirInterface();
    }

    private void configurarJanela() {
        setTitle("Sistema de Gestão de Clientes — Escritório de Advocacia");
        setSize(900, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
    }

    private void construirInterface() {
        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 58, 95));
        header.setPreferredSize(new Dimension(0, 60));

        JLabel titulo = new JLabel("  ⚖  Gestão de Clientes — Escritório de Advocacia");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        header.add(titulo, BorderLayout.WEST);

        add(header, BorderLayout.NORTH);

        // Abas
        JTabbedPane abas = new JTabbedPane();
        abas.setFont(new Font("Arial", Font.PLAIN, 13));

        TelaListagem telaListagem = new TelaListagem(repository);
        TelaCadastro telaCadastro = new TelaCadastro(repository, telaListagem);

        abas.addTab("📋  Clientes", telaListagem);
        abas.addTab("➕  Novo Cliente", telaCadastro);

        add(abas, BorderLayout.CENTER);

        // Rodapé
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rodape.setBackground(new Color(240, 240, 240));
        JLabel rodapeLabel = new JLabel("Projeto de Extensão ADS V — Descomplica  ");
        rodapeLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        rodapeLabel.setForeground(Color.GRAY);
        rodape.add(rodapeLabel);
        add(rodape, BorderLayout.SOUTH);
    }
}
