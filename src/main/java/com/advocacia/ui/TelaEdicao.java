package com.advocacia.ui;

import com.advocacia.model.Cliente;
import com.advocacia.repository.ClienteRepository;
import com.advocacia.util.Formatador;

import javax.swing.*;
import java.awt.*;

public class TelaEdicao extends JDialog {

    private final ClienteRepository repository;
    private final Cliente cliente;
    private final TelaListagem telaListagem;

    private JTextField campoNome, campoCpf, campoTelefone, campoEmail, campoNumeroProcesso;
    private JComboBox<String> comboArea, comboStatus;
    private JTextArea campoObservacoes;

    private static final String[] AREAS = {
        "Cível", "Trabalhista", "Criminal", "Previdenciário", "Família", "Empresarial", "Outro"
    };
    private static final String[] STATUS = {
        "Consulta inicial", "Análise do caso", "Contrato assinado", "Em andamento", "Encerrado"
    };

    public TelaEdicao(ClienteRepository repository, Cliente cliente, TelaListagem telaListagem) {
        this.repository = repository;
        this.cliente = cliente;
        this.telaListagem = telaListagem;
        setTitle("Editar Cliente — " + cliente.getNome());
        setSize(560, 420);
        setLocationRelativeTo(null);
        setModal(true);
        construirInterface();
        preencherDados();
    }

    private void construirInterface() {
        setLayout(new BorderLayout(8, 8));
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBorder(BorderFactory.createEmptyBorder(16, 20, 8, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font fonteCampo = new Font("Arial", Font.PLAIN, 13);
        campoNome = new JTextField(25); campoNome.setFont(fonteCampo);
        campoCpf = new JTextField(15); campoCpf.setFont(fonteCampo);
        campoTelefone = new JTextField(15); campoTelefone.setFont(fonteCampo);
        campoEmail = new JTextField(25); campoEmail.setFont(fonteCampo);
        campoNumeroProcesso = new JTextField(20); campoNumeroProcesso.setFont(fonteCampo);
        comboArea = new JComboBox<>(AREAS); comboArea.setFont(fonteCampo);
        comboStatus = new JComboBox<>(STATUS); comboStatus.setFont(fonteCampo);
        campoObservacoes = new JTextArea(3, 25);
        campoObservacoes.setLineWrap(true); campoObservacoes.setFont(fonteCampo);

        addLabel(painel, gbc, "Nome *", 0, 0); gbc.gridx=1; gbc.gridwidth=3; painel.add(campoNome, gbc); gbc.gridwidth=1;
        addLabel(painel, gbc, "CPF", 1, 0); gbc.gridx=1; painel.add(campoCpf, gbc);
        addLabel(painel, gbc, "Telefone", 1, 2); gbc.gridx=3; painel.add(campoTelefone, gbc);
        addLabel(painel, gbc, "E-mail", 2, 0); gbc.gridx=1; gbc.gridwidth=3; painel.add(campoEmail, gbc); gbc.gridwidth=1;
        addLabel(painel, gbc, "Área", 3, 0); gbc.gridx=1; painel.add(comboArea, gbc);
        addLabel(painel, gbc, "Nº Processo", 3, 2); gbc.gridx=3; painel.add(campoNumeroProcesso, gbc);
        addLabel(painel, gbc, "Status", 4, 0); gbc.gridx=1; painel.add(comboStatus, gbc);
        addLabel(painel, gbc, "Observações", 5, 0); gbc.gridx=1; gbc.gridwidth=3; painel.add(new JScrollPane(campoObservacoes), gbc);

        add(painel, BorderLayout.CENTER);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(new Font("Arial", Font.PLAIN, 13));
        JButton btnSalvar = new JButton("💾 Salvar alterações");
        btnSalvar.setBackground(new Color(30, 58, 95));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setFocusPainted(false);
        btnSalvar.setFont(new Font("Arial", Font.BOLD, 13));

        botoes.add(btnCancelar);
        botoes.add(btnSalvar);
        add(botoes, BorderLayout.SOUTH);

        btnCancelar.addActionListener(e -> dispose());
        btnSalvar.addActionListener(e -> {
            if (campoNome.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome é obrigatório.");
                return;
            }
            cliente.setNome(campoNome.getText().trim());
            cliente.setCpf(Formatador.formatarCpf(campoCpf.getText().trim()));
            cliente.setTelefone(Formatador.formatarTelefone(campoTelefone.getText().trim()));
            cliente.setEmail(campoEmail.getText().trim());
            cliente.setAreaProcesso((String) comboArea.getSelectedItem());
            cliente.setNumeroProcesso(campoNumeroProcesso.getText().trim());
            cliente.setStatus((String) comboStatus.getSelectedItem());
            cliente.setObservacoes(campoObservacoes.getText().trim());
            repository.atualizar(cliente);
            telaListagem.carregarDados();
            JOptionPane.showMessageDialog(this, "Cliente atualizado com sucesso!");
            dispose();
        });
    }

    private void addLabel(JPanel p, GridBagConstraints gbc, String texto, int row, int col) {
        gbc.gridx = col; gbc.gridy = row;
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Arial", Font.BOLD, 13));
        p.add(lbl, gbc);
    }

    private void preencherDados() {
        campoNome.setText(cliente.getNome());
        campoCpf.setText(cliente.getCpf());
        campoTelefone.setText(cliente.getTelefone());
        campoEmail.setText(cliente.getEmail());
        campoNumeroProcesso.setText(cliente.getNumeroProcesso());
        campoObservacoes.setText(cliente.getObservacoes());
        comboArea.setSelectedItem(cliente.getAreaProcesso());
        comboStatus.setSelectedItem(cliente.getStatus());
    }
}
