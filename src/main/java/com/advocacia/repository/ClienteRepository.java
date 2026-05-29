package com.advocacia.repository;

import com.advocacia.model.Cliente;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepository {

    private static final String ARQUIVO = "data/clientes.csv";
    private static final String CABECALHO = "id;nome;cpf;telefone;email;areaProcesso;numeroProcesso;status;observacoes";

    public ClienteRepository() {
        criarArquivoSeNecessario();
    }

    private void criarArquivoSeNecessario() {
        File dir = new File("data");
        if (!dir.exists()) dir.mkdirs();

        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(arquivo))) {
                pw.println(CABECALHO);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public List<Cliente> listarTodos() {
        List<Cliente> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            boolean primeiraLinha = true;
            while ((linha = br.readLine()) != null) {
                if (primeiraLinha) { primeiraLinha = false; continue; }
                if (!linha.trim().isEmpty()) {
                    lista.add(parsearLinha(linha));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void salvar(Cliente cliente) {
        List<Cliente> lista = listarTodos();
        int novoId = lista.stream().mapToInt(Cliente::getId).max().orElse(0) + 1;
        cliente.setId(novoId);
        lista.add(cliente);
        reescreverArquivo(lista);
    }

    public void atualizar(Cliente clienteAtualizado) {
        List<Cliente> lista = listarTodos();
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == clienteAtualizado.getId()) {
                lista.set(i, clienteAtualizado);
                break;
            }
        }
        reescreverArquivo(lista);
    }

    public void excluir(int id) {
        List<Cliente> lista = listarTodos();
        lista.removeIf(c -> c.getId() == id);
        reescreverArquivo(lista);
    }

    public List<Cliente> buscarPorNome(String nome) {
        List<Cliente> resultado = new ArrayList<>();
        for (Cliente c : listarTodos()) {
            if (c.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    private void reescreverArquivo(List<Cliente> lista) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARQUIVO))) {
            pw.println(CABECALHO);
            for (Cliente c : lista) {
                pw.println(c.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Cliente parsearLinha(String linha) {
        String[] p = linha.split(";", -1);
        return new Cliente(
            Integer.parseInt(p[0]),
            p[1], p[2], p[3], p[4], p[5], p[6], p[7],
            p.length > 8 ? p[8] : ""
        );
    }
}
