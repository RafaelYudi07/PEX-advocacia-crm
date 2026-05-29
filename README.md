# Advocacia CRM

Sistema de gestão de clientes para escritório de advocacia.  
Desenvolvido como Projeto de Extensão — ADS V — Descomplica / UniAmérica.

## Funcionalidades

- Cadastrar clientes com dados pessoais e informações do processo
- Listar todos os clientes em tabela com cores por status
- Buscar cliente por nome
- Editar dados de um cliente existente
- Excluir cliente
- Armazenamento local em arquivo CSV (sem banco de dados externo)

## Tecnologias

- Java 11+
- Swing (interface gráfica)
- CSV como persistência de dados

## Como executar

### Pré-requisitos
- Java 11 ou superior instalado
- (Opcional) Maven 3.8+

### Compilar e rodar manualmente

```bash
# Na raiz do projeto
javac -d out $(find src -name "*.java")
cp -r data out/
java -cp out com.advocacia.Main
```

### Rodar com Maven

```bash
mvn compile exec:java -Dexec.mainClass="com.advocacia.Main"
```

### Gerar JAR executável

```bash
mvn package
java -jar target/advocacia-crm-1.0.jar
```

## Estrutura do projeto

```
advocacia-crm/
├── data/
│   └── clientes.csv          # Dados salvos automaticamente
├── src/main/java/com/advocacia/
│   ├── Main.java              # Ponto de entrada
│   ├── model/
│   │   └── Cliente.java       # Modelo de dados
│   ├── repository/
│   │   └── ClienteRepository.java  # Leitura e escrita no CSV
│   ├── ui/
│   │   ├── TelaPrincipal.java # Janela principal com abas
│   │   ├── TelaListagem.java  # Listagem e busca
│   │   ├── TelaCadastro.java  # Formulário de cadastro
│   │   └── TelaEdicao.java    # Modal de edição
│   └── util/
│       └── Formatador.java    # Formatação de CPF e telefone
├── pom.xml
└── README.md
```

## Status do processo

| Status | Descrição |
|---|---|
| Consulta inicial | Primeiro contato do cliente |
| Análise do caso | Advogado avaliando viabilidade |
| Contrato assinado | Cliente confirmado |
| Em andamento | Processo ativo |
| Encerrado | Caso finalizado |

## Autor

Rafael Yudi El Daher Mizugutti  
RA: 2410246 — Análise e Desenvolvimento de Sistemas
