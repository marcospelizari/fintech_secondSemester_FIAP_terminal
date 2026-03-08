package controller;

import model.*;
import service.FintechService;

import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class FintechCLI {

    private final Scanner scanner;
    private final FintechService service;

    public FintechCLI(Scanner scanner, FintechService service) {
        this.scanner = scanner;
        this.service = service;
    }

    public void iniciar() {
        System.out.println("Bem vindo ao acesso Beta da Fintech");
        try {
            int escolha;
            do {
                System.out.println(
                        "Escolha uma opção:\n" +
                                "1 - Cadastrar Conta\n" +
                                "2 - Cadastrar Despesa\n" +
                                "3 - Cadastrar Recebimento\n" +
                                "4 - Ver Despesa\n" +
                                "5 - Ver Recebimento\n" +
                                "0 - Sair");
                escolha = scanner.nextInt();

                switch (escolha) {
                    case 1:
                        cadastrarConta();
                        break;
                    case 2:
                        cadastrarDespesa();
                        break;
                    case 3:
                        cadastrarRecebimento();
                        break;
                    case 4:
                        listarDespesas();
                        break;
                    case 5:
                        listarRecebimentos();
                        break;
                    case 0:
                        System.out.println("Saindo...");
                        break;
                    default:
                        System.out.printf("Opção inválida. Tente novamente");
                }
            } while (escolha != 0);
        } catch (SQLException e) {
            System.err.println("Erro ao conectar ao banco: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }


    private void cadastrarConta() throws SQLException {
        System.out.println("Digite o código do Banco: ");
        List<Banco> bancos = service.getBancos();
        System.out.println("-------------------------------");
        for (Banco banco : bancos) {
            System.out.println(banco.getCodBanco() + " | " + banco.getNomeBanco());
        }
        System.out.println("-------------------------------");
        int idBancoTemp = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Digite o número da agência: ");
        String agencia = scanner.nextLine();

        System.out.println("Digite o número da conta: ");
        String conta = scanner.nextLine();

        System.out.println("Qual o tipo de conta? ");
        List<TipoConta> tpContas = service.getTipoConta();
        System.out.println("-------------------------------");
        for (int i = 0; i < tpContas.size(); i++) {
            TipoConta tipo = tpContas.get(i);
            System.out.println((i + 1) + " - Tipo: " + tipo.getTpConta() + " | Nome: " + tipo.getNomeTipo());
        }
        System.out.println("-------------------------------");
        int tpConta = scanner.nextInt();
        scanner.nextLine();

        service.cadastrarConta(idBancoTemp, agencia, conta, tpConta);
        System.out.println("Conta cadastrada com sucesso!\n");
    }

    private void cadastrarDespesa() throws SQLException {
        System.out.println("A despesa pertence a qual conta? ");
        List<Conta> contas = service.getContas();
        System.out.println("-------------------------------");
        for (int i = 0; i < contas.size(); i++) {
            Conta conta = contas.get(i);
            System.out.println((i + 1) + " | Agência: " + conta.getNumeroAgencia() + " | Conta: " + conta.getNumeroConta());
        }
        System.out.println("-------------------------------");
        int indiceConta = scanner.nextInt();
        Long idConta = contas.get(indiceConta - 1).getIdConta();
        scanner.nextLine();

        System.out.println("Tipo de Despesa: ");
        List<TipoCategoria> listaCategoria = service.getTipoCategorias("Despesa");
        System.out.println("-------------------------------");
        for (int i = 0; i < listaCategoria.size(); i++) {
            TipoCategoria tpCategoria = listaCategoria.get(i);
            System.out.println((i + 1) + " | Nome: " + tpCategoria.getNomeCategoria());
        }
        System.out.println("-------------------------------");
        int indiceCategoria = scanner.nextInt();
        Long idCategoria = listaCategoria.get(indiceCategoria - 1).getIdCategoria();
        scanner.nextLine();

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        System.out.print("Valor: ");
        double valor = scanner.nextDouble();
        scanner.nextLine();

        service.cadastrarDespesa(idCategoria, descricao, valor, idConta);
        System.out.println("Despesa cadastrada com sucesso!\n");
    }

    private void cadastrarRecebimento() throws SQLException {
        System.out.println("O recebimento pertence a qual conta? ");
        List<Conta> contas = service.getContas();
        System.out.println("-------------------------------");
        for (int i = 0; i < contas.size(); i++) {
            Conta conta = contas.get(i);
            System.out.println((i + 1) + " | Agência: " + conta.getNumeroAgencia() + " | Conta: " + conta.getNumeroConta());
        }
        System.out.println("-------------------------------");
        int indiceConta = scanner.nextInt();
        Long idConta = contas.get(indiceConta - 1).getIdConta();
        scanner.nextLine();

        System.out.println("Tipo de Receita: ");
        List<TipoCategoria> categorias = service.getTipoCategorias("Receita");
        System.out.println("-------------------------------");
        for (int i = 0; i < categorias.size(); i++) {
            TipoCategoria cat = categorias.get(i);
            System.out.println((i + 1) + " | Nome: " + cat.getNomeCategoria());
        }
        System.out.println("-------------------------------");
        int indiceCategoria = scanner.nextInt();
        Long idCategoria = categorias.get(indiceCategoria - 1).getIdCategoria();
        scanner.nextLine();

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        System.out.print("Valor: ");
        double valor = scanner.nextDouble();
        scanner.nextLine();

        service.cadastrarRecebimento(idCategoria, descricao, valor, idConta);
        System.out.println("Recebimento cadastrado com sucesso!\n");
    }

    private void listarDespesas() throws SQLException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yy");
        List<Despesas> despesas = service.getDespesas();
        if (despesas.isEmpty()) {
            System.out.println("Nenhuma despesa cadastrada.");
        } else {
            System.out.println("-------------------------------");
            for (Despesas d : despesas) {
                String dataFormatada = d.getDataCriacao().format(formatter);
                System.out.println("Descrição: " + d.getDescricaoDespesa() + " | R$ " + d.getValorDespesa() + " | Data Inclusão: " + dataFormatada);
            }
            System.out.println("-------------------------------");
        }
    }

    private void listarRecebimentos() throws SQLException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yy");
        List<Recebimento> recebimentos = service.getRecebimentos();
        if (recebimentos.isEmpty()) {
            System.out.println("Nenhum recebimento cadastrado.");
        } else {
            System.out.println("-------------------------------");
            for (Recebimento r : recebimentos) {
                String dataFormatada = r.getDataCriacao().format(formatter);
                System.out.println("Descrição: " + r.getDescricaoRecebimento() + " | R$ " + r.getValorRecebimento() + " | Data Inclusão: " + dataFormatada);
            }
            System.out.println("-------------------------------");
        }
    }
}
