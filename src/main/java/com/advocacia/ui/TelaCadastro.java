package com.advocacia.ui;

import com.advocacia.model.Cliente;
import com.advocacia.repository.ClienteRepository;
import com.advocacia.util.Formatador;

import javax.swing.*;
import java.awt.*;

public class TelaCadastro extends JPanel {

    private final ClienteRepository repository;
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

    public TelaCadastro(ClienteRepository repository, TelaListagem telaListagem) {
        this.repository = repository;
        this.telaListagem = telaListagem;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        construirInterface();
    }

    private void construirInterface() {
        JLabel lblTitulo = new JLabel("Cadastro de Novo Cliente");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(new Color(30, 58, 95));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // Formulário em grid
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        campoNome = new JTextField(30);
        campoCpf = new JTextField(15);
        campoTelefone = new JTextField(15);
        campoEmail = new JTextField(25);
        campoNumeroProcesso = new JTextField(20);
        comboArea = new JComboBox<>(AREAS);
        comboStatus = new JComboBox<>(STATUS);
        campoObservacoes = new JTextArea(4, 30);
        campoObservacoes.setLineWrap(true);
        campoObservacoes.setWrapStyleWord(true);
        campoObservacoes.setFont(new Font("Arial", Font.PLAIN, 13));

        Font fonteLabel = new Font("Arial", Font.BOLD, 13);
        Font fonteCampo = new Font("Arial", Font.PLAIN, 13);

        campoNome.setFont(fonteCampo);
        campoCpf.setFont(fonteCampo);
        campoTelefone.setFont(fonteCampo);
        campoEmail.setFont(fonteCampo);
        campoNumeroProcesso.setFont(fonteCampo);
        comboArea.setFont(fonteCampo);
        comboStatus.setFont(fonteCampo);

        // Linha 1
        addCampo(form, gbc, "Nome completo *", campoNome, 0, 0, 3);
        // Linha 2
        addCampo(form, gbc, "CPF", campoCpf, 1, 0, 1);
        addCampo(form, gbc, "Telefone", campoTelefone, 1, 2, 1);
        // Linha 3
        addCampo(form, gbc, "E-mail", campoEmail, 2, 0, 3);
        // Linha 4
        addCampo(form, gbc, "Área do processo", comboArea, 3, 0, 1);
        addCampo(form, gbc, "Nº do processo", campoNumeroProcesso, 3, 2, 1);
        // Linha 5
        addCampo(form, gbc, "Status", comboStatus, 4, 0, 1);
        // Linha 6
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 1;
        JLabel lblObs = new JLabel("Observações");
        lblObs.setFont(fonteLabel);
        form.add(lblObs, gbc);
        gbc.gridx = 1; gbc.gridwidth = 3; gbc.gridheight = 1;
        form.add(new JScrollPane(campoObservacoes), gbc);
        gbc.gridheight = 1;

        add(form, BorderLayout.CENTER);

        // Botões
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        JButton btnLimpar = criarBotao("↺ Limpar", new Color(100, 100, 100));
        JButton btnSalvar = criarBotao("💾 Salvar cliente", new Color(30, 58, 95));

        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnSalvar);
        add(painelBotoes, BorderLayout.SOUTH);

        btnLimpar.addActionListener(e -> limparCampos());

        btnSalvar.addActionListener(e -> {
            if (campoNome.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "O campo Nome é obrigatório.", "Atenção", JOptionPane.WARNING_MESSAGE);
                campoNome.requestFocus();
                return;
            }
            Cliente c = new Cliente();
            c.setNome(campoNome.getText().trim());
            c.setCpf(Formatador.formatarCpf(campoCpf.getText().trim()));
            c.setTelefone(Formatador.formatarTelefone(campoTelefone.getText().trim()));
            c.setEmail(campoEmail.getText().trim());
            c.setAreaProcesso((String) comboArea.getSelectedItem());
            c.setNumeroProcesso(campoNumeroProcesso.getText().trim());
            c.setStatus((String) comboStatus.getSelectedItem());
            c.setObservacoes(campoObservacoes.getText().trim());

            repository.salvar(c);
            telaListagem.carregarDados();
            limparCampos();
            JOptionPane.showMessageDialog(this, "Cliente cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        });
    }

    private void addCampo(JPanel panel, GridBagConstraints gbc, String label,
                           JComponent campo, int row, int col, int span) {
        gbc.gridx = col; gbc.gridy = row; gbc.gridwidth = 1;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(lbl, gbc);
        gbc.gridx = col + 1; gbc.gridwidth = span;
        panel.add(campo, gbc);
        gbc.gridwidth = 1;
    }

    private void limparCampos() {
        campoNome.setText("");
        campoCpf.setText("");
        campoTelefone.setText("");
        campoEmail.setText("");
        campoNumeroProcesso.setText("");
        comboArea.setSelectedIndex(0);
        comboStatus.setSelectedIndex(0);
        campoObservacoes.setText("");
        campoNome.requestFocus();
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(160, 34));
        return btn;
    }
}
