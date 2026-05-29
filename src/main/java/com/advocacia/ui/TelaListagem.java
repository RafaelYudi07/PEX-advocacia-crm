package com.advocacia.ui;

import com.advocacia.model.Cliente;
import com.advocacia.repository.ClienteRepository;
import com.advocacia.util.Formatador;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class TelaListagem extends JPanel {

    private final ClienteRepository repository;
    private JTable tabela;
    private DefaultTableModel modelo;
    private JTextField campoBusca;

    private static final String[] COLUNAS = {
        "ID", "Nome", "CPF", "Telefone", "Área", "Nº Processo", "Status"
    };

    public TelaListagem(ClienteRepository repository) {
        this.repository = repository;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        construirInterface();
        carregarDados();
    }

    private void construirInterface() {
        // Painel de busca
        JPanel painelBusca = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        campoBusca = new JTextField(25);
        campoBusca.setFont(new Font("Arial", Font.PLAIN, 13));
        Formatador.aplicarPlaceholder(campoBusca, "Buscar por nome...");

        JButton btnBuscar = criarBotao("🔍 Buscar", new Color(30, 58, 95));
        JButton btnLimpar = criarBotao("↺ Todos", new Color(100, 100, 100));
        JButton btnEditar = criarBotao("✏ Editar", new Color(40, 120, 70));
        JButton btnExcluir = criarBotao("🗑 Excluir", new Color(180, 40, 40));

        painelBusca.add(new JLabel("Busca:"));
        painelBusca.add(campoBusca);
        painelBusca.add(btnBuscar);
        painelBusca.add(btnLimpar);
        painelBusca.add(Box.createHorizontalStrut(20));
        painelBusca.add(btnEditar);
        painelBusca.add(btnExcluir);

        add(painelBusca, BorderLayout.NORTH);

        // Tabela
        modelo = new DefaultTableModel(COLUNAS, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tabela = new JTable(modelo);
        tabela.setFont(new Font("Arial", Font.PLAIN, 13));
        tabela.setRowHeight(24);
        tabela.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        tabela.getTableHeader().setBackground(new Color(30, 58, 95));
        tabela.getTableHeader().setForeground(Color.WHITE);
        tabela.setSelectionBackground(new Color(180, 210, 240));
        tabela.setGridColor(new Color(220, 220, 220));
        tabela.setShowGrid(true);

        // Larguras das colunas
        int[] larguras = {40, 200, 120, 120, 110, 140, 100};
        for (int i = 0; i < larguras.length; i++) {
            tabela.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
        }

        // Colorir linhas por status
        tabela.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean sel, boolean foc, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                if (!sel) {
                    String status = (String) modelo.getValueAt(row, 6);
                    if ("Encerrado".equals(status)) c.setBackground(new Color(230, 255, 230));
                    else if ("Em andamento".equals(status)) c.setBackground(new Color(255, 255, 220));
                    else if ("Consulta inicial".equals(status)) c.setBackground(new Color(240, 240, 255));
                    else c.setBackground(Color.WHITE);
                }
                return c;
            }
        });

        JScrollPane scroll = new JScrollPane(tabela);
        add(scroll, BorderLayout.CENTER);

        // Contador
        JLabel lblContador = new JLabel("  Total de clientes: 0");
        lblContador.setFont(new Font("Arial", Font.ITALIC, 12));
        lblContador.setForeground(Color.GRAY);
        add(lblContador, BorderLayout.SOUTH);

        // Eventos
        btnBuscar.addActionListener(e -> {
            String termo = Formatador.getValorCampo(campoBusca, "Buscar por nome...");
            if (termo.isEmpty()) { carregarDados(); return; }
            List<Cliente> resultado = repository.buscarPorNome(termo);
            preencherTabela(resultado);
            lblContador.setText("  Resultados encontrados: " + resultado.size());
        });

        btnLimpar.addActionListener(e -> {
            campoBusca.setText("Buscar por nome...");
            campoBusca.setForeground(Color.GRAY);
            carregarDados();
        });

        campoBusca.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) btnBuscar.doClick();
            }
        });

        btnEditar.addActionListener(e -> {
            int linha = tabela.getSelectedRow();
            if (linha < 0) { JOptionPane.showMessageDialog(this, "Selecione um cliente para editar."); return; }
            int id = (int) modelo.getValueAt(linha, 0);
            Cliente cliente = repository.listarTodos().stream()
                    .filter(c -> c.getId() == id).findFirst().orElse(null);
            if (cliente != null) {
                new TelaEdicao(repository, cliente, this).setVisible(true);
            }
        });

        btnExcluir.addActionListener(e -> {
            int linha = tabela.getSelectedRow();
            if (linha < 0) { JOptionPane.showMessageDialog(this, "Selecione um cliente para excluir."); return; }
            int id = (int) modelo.getValueAt(linha, 0);
            String nome = (String) modelo.getValueAt(linha, 1);
            int conf = JOptionPane.showConfirmDialog(this,
                "Deseja excluir o cliente \"" + nome + "\"?", "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (conf == JOptionPane.YES_OPTION) {
                repository.excluir(id);
                carregarDados();
                JOptionPane.showMessageDialog(this, "Cliente excluído com sucesso.");
            }
        });
    }

    public void carregarDados() {
        List<Cliente> lista = repository.listarTodos();
        preencherTabela(lista);
    }

    public void preencherTabela(List<Cliente> lista) {
        modelo.setRowCount(0);
        for (Cliente c : lista) {
            modelo.addRow(new Object[]{
                c.getId(), c.getNome(), c.getCpf(), c.getTelefone(),
                c.getAreaProcesso(), c.getNumeroProcesso(), c.getStatus()
            });
        }
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
