import model.PessoaFisica;
import model.PessoaFisicaRepo;
import model.PessoaJuridica;
import model.PessoaJuridicaRepo;

import java.util.Scanner;

public class CadastroPOO {

    public static void main(String[] args) {
        // testarProcedimento1(); // Descomente para testar a primeira parte do exercício
        executarProcedimento2();
    }

    public static void executarProcedimento2() {
        Scanner scanner = new Scanner(System.in);
        PessoaFisicaRepo repoFisica = new PessoaFisicaRepo();
        PessoaJuridicaRepo repoJuridica = new PessoaJuridicaRepo();

        int opcao;

        do {
            System.out.println("=================================");
            System.out.println("1 - Incluir Pessoa");
            System.out.println("2 - Alterar Pessoa");
            System.out.println("3 - Excluir Pessoa");
            System.out.println("4 - Buscar pelo Id");
            System.out.println("5 - Exibir Todos");
            System.out.println("6 - Persistir Dados");
            System.out.println("7 - Recuperar Dados");
            System.out.println("0 - Finalizar Programa");
            System.out.println("=================================");
            System.out.print("Escolha uma opção: ");
            
            // Validar entrada para evitar InputMismatchException
            if (!scanner.hasNextInt()) {
                System.out.println("Opção inválida!");
                scanner.next();
                opcao = -1;
                continue;
            }
            opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir a quebra de linha

            switch (opcao) {
                case 1:
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipoIncluir = scanner.nextLine().toUpperCase();
                    if (tipoIncluir.equals("F")) {
                        System.out.print("Digite o id da pessoa: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Insira os dados...\nNome: ");
                        String nome = scanner.nextLine();
                        System.out.print("CPF: ");
                        String cpf = scanner.nextLine();
                        System.out.print("Idade: ");
                        int idade = scanner.nextInt();
                        scanner.nextLine();
                        
                        PessoaFisica pf = new PessoaFisica(id, nome, cpf, idade);
                        repoFisica.inserir(pf);
                        System.out.println("Pessoa fisica inserida com sucesso.");
                    } else if (tipoIncluir.equals("J")) {
                        System.out.print("Digite o id da empresa: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Insira os dados...\nNome da empresa: ");
                        String nome = scanner.nextLine();
                        System.out.print("CNPJ: ");
                        String cnpj = scanner.nextLine();
                        
                        PessoaJuridica pj = new PessoaJuridica(id, nome, cnpj);
                        repoJuridica.inserir(pj);
                        System.out.println("Pessoa juridica inserida com sucesso.");
                    } else {
                        System.out.println("Opção de tipo inválida.");
                    }
                    break;

                case 2:
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipoAlterar = scanner.nextLine().toUpperCase();
                    if (tipoAlterar.equals("F")) {
                        System.out.print("Digite o id da pessoa a alterar: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        PessoaFisica pf = repoFisica.obter(id);
                        if (pf != null) {
                            System.out.println("Dados atuais:");
                            pf.exibir();
                            System.out.print("Novos dados...\nNome: ");
                            String nome = scanner.nextLine();
                            System.out.print("CPF: ");
                            String cpf = scanner.nextLine();
                            System.out.print("Idade: ");
                            int idade = scanner.nextInt();
                            scanner.nextLine();
                            pf.setNome(nome);
                            pf.setCpf(cpf);
                            pf.setIdade(idade);
                            repoFisica.alterar(pf);
                            System.out.println("Dados atualizados com sucesso.");
                        } else {
                            System.out.println("Pessoa fisica não encontrada.");
                        }
                    } else if (tipoAlterar.equals("J")) {
                        System.out.print("Digite o id da empresa a alterar: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        PessoaJuridica pj = repoJuridica.obter(id);
                        if (pj != null) {
                            System.out.println("Dados atuais:");
                            pj.exibir();
                            System.out.print("Novos dados...\nNome: ");
                            String nome = scanner.nextLine();
                            System.out.print("CNPJ: ");
                            String cnpj = scanner.nextLine();
                            pj.setNome(nome);
                            pj.setCnpj(cnpj);
                            repoJuridica.alterar(pj);
                            System.out.println("Dados atualizados com sucesso.");
                        } else {
                            System.out.println("Pessoa juridica não encontrada.");
                        }
                    } else {
                        System.out.println("Opção de tipo inválida.");
                    }
                    break;

                case 3:
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipoExcluir = scanner.nextLine().toUpperCase();
                    if (tipoExcluir.equals("F")) {
                        System.out.print("Digite o id da pessoa a excluir: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        repoFisica.excluir(id);
                        System.out.println("Exclusão realizada (se o id existia).");
                    } else if (tipoExcluir.equals("J")) {
                        System.out.print("Digite o id da empresa a excluir: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        repoJuridica.excluir(id);
                        System.out.println("Exclusão realizada (se o id existia).");
                    } else {
                        System.out.println("Opção de tipo inválida.");
                    }
                    break;

                case 4:
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipoObter = scanner.nextLine().toUpperCase();
                    if (tipoObter.equals("F")) {
                        System.out.print("Digite o id da pessoa a buscar: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        PessoaFisica pf = repoFisica.obter(id);
                        if (pf != null) {
                            pf.exibir();
                        } else {
                            System.out.println("Pessoa fisica não encontrada.");
                        }
                    } else if (tipoObter.equals("J")) {
                        System.out.print("Digite o id da empresa a buscar: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        PessoaJuridica pj = repoJuridica.obter(id);
                        if (pj != null) {
                            pj.exibir();
                        } else {
                            System.out.println("Pessoa juridica não encontrada.");
                        }
                    } else {
                        System.out.println("Opção de tipo inválida.");
                    }
                    break;

                case 5:
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipoTodos = scanner.nextLine().toUpperCase();
                    if (tipoTodos.equals("F")) {
                        System.out.println("--- Pessoas Físicas ---");
                        for (PessoaFisica p : repoFisica.obterTodos()) {
                            p.exibir();
                        }
                    } else if (tipoTodos.equals("J")) {
                        System.out.println("--- Pessoas Jurídicas ---");
                        for (PessoaJuridica p : repoJuridica.obterTodos()) {
                            p.exibir();
                        }
                    } else {
                        System.out.println("Opção de tipo inválida.");
                    }
                    break;

                case 6:
                    System.out.print("Digite o prefixo dos arquivos: ");
                    String prefixoSalvar = scanner.nextLine();
                    try {
                        repoFisica.persistir(prefixoSalvar + ".fisica.bin");
                        repoJuridica.persistir(prefixoSalvar + ".juridica.bin");
                        System.out.println("Dados salvos com sucesso.");
                    } catch (Exception e) {
                        System.out.println("Erro ao salvar arquivos: " + e.getMessage());
                    }
                    break;

                case 7:
                    System.out.print("Digite o prefixo dos arquivos: ");
                    String prefixoRecuperar = scanner.nextLine();
                    try {
                        repoFisica.recuperar(prefixoRecuperar + ".fisica.bin");
                        repoJuridica.recuperar(prefixoRecuperar + ".juridica.bin");
                        System.out.println("Dados recuperados com sucesso.");
                    } catch (Exception e) {
                        System.out.println("Erro ao recuperar arquivos: " + e.getMessage());
                    }
                    break;

                case 0:
                    System.out.println("Finalizando a execução do sistema.");
                    break;

                default:
                    System.out.println("Opção inválida, tente novamente.");
                    break;
            }

        } while (opcao != 0);

        scanner.close();
    }

    public static void testarProcedimento1() {
        try {
            System.out.println("=== Testando Repositório Pessoa Física ===");
            PessoaFisicaRepo repo1 = new PessoaFisicaRepo();
            repo1.inserir(new PessoaFisica(1, "Ana", "11111111111", 25));
            repo1.inserir(new PessoaFisica(2, "Carlos", "22222222222", 30));
            repo1.persistir("pessoas_fisicas_teste.bin");

            PessoaFisicaRepo repo2 = new PessoaFisicaRepo();
            repo2.recuperar("pessoas_fisicas_teste.bin");
            for (PessoaFisica pf : repo2.obterTodos()) {
                pf.exibir();
            }

            System.out.println("\n=== Testando Repositório Pessoa Jurídica ===");
            PessoaJuridicaRepo repo3 = new PessoaJuridicaRepo();
            repo3.inserir(new PessoaJuridica(3, "Empresa A", "33333333000133"));
            repo3.inserir(new PessoaJuridica(4, "Empresa B", "44444444000144"));
            repo3.persistir("pessoas_juridicas_teste.bin");

            PessoaJuridicaRepo repo4 = new PessoaJuridicaRepo();
            repo4.recuperar("pessoas_juridicas_teste.bin");
            for (PessoaJuridica pj : repo4.obterTodos()) {
                pj.exibir();
            }
        } catch (Exception e) {
            System.out.println("Erro durante os testes do procedimento 1: " + e.getMessage());
        }
    }
}
