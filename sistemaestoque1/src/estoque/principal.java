
package estoque;

import java.util.ArrayList;
import java.util.Scanner;

public class principal {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        final String LOGIN = "estoque";
        final String SENHA = "1234";

        int tentativas =3;
        boolean acessoPermitido =false;

        // LOGIN
        System.out.println("===== Sistema de Controle de Estoque =====");

        while (tentativas >0) {

            System.out.print("Digite o login: ");
            String usuario = entrada.nextLine();

            System.out.print("Digite a senha: ");
            String senha = entrada.nextLine();

            if (usuario.equals(LOGIN) && senha.equals(SENHA)) {

                acessoPermitido =true;
                System.out.println("\nLogin realizado com sucesso!");

                break;

            } else{

                tentativas--;

                if (tentativas > 0){
                    System.out.println("\nLogin ou senha incorretos!");
                    System.out.println("Tentativas restantes: " + tentativas);
                } else {
                    System.out.println("\nAcesso Bloqueado!");
                    System.out.println("Numero maximo de tentativas atingido.");
                }
            }
        }

        // Encerra caso o login esteja incorreto
        if (!acessoPermitido) {
            entrada.close();
            return;
        }

        // Lista para armazenar os produtos
        ArrayList<produto> produtos =new ArrayList<>();

        int opcao=0;

        //Menu principal
        do {

            System.out.println("\n===== Menu Principal =====");
            System.out.println("1 - Incluir Produto");
            System.out.println("2 - Consultar Produto");
            System.out.println("3 - Relatorio de Produtos");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opcao: ");

            try {
                opcao = Integer.parseInt(entrada.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Opção invalida! Digite um numero.");
                continue;
            }

            switch (opcao) {

                //Cadastrar produto
                case 1:

                    System.out.println("\n===== Cadastrar produto =====");

                    System.out.print("Codigo: ");
                    int codigo = Integer.parseInt(entrada.nextLine());

                    //Verifica se o código já existe
                    boolean existe =false;

                    for (produto p : produtos) {
                        if (p.getCodigo() == codigo) {
                            existe =true;
                            break;
                        }
                    }

                    if (existe) {
                        System.out.println("Ja existe um produto com esse codigo!");
                        break;
                    }

                    System.out.print("Nome: ");
                    String nome = entrada.nextLine();

                    System.out.print("Preco: ");
                    double preco = Double.parseDouble(entrada.nextLine());

                    if (nome.trim().isEmpty() || preco < 0) {
                        System.out.println("Dados invalidos!Cadastro cancelado.");
                        break;
                    }

                    produto novoProduto =new produto(codigo, nome, preco);

                    produtos.add(novoProduto);

                    System.out.println("\nProduto cadastrado com sucesso.");

                    break;

                //Consultar produto
                case 2:

                    System.out.println("\n===== consultar Produto =====");

                    System.out.print("Digite o codigo do produto: ");
                    int codigoBusca = Integer.parseInt(entrada.nextLine());

                    boolean encontrado = false;

                    for (produto p : produtos) {

                        if (p.getCodigo() == codigoBusca) {

                            System.out.println("\nProduto encontrado!");
                            System.out.println("Codigo: " + p.getCodigo());
                            System.out.println("Nome: " + p.getNome());
                            System.out.printf("Preco: R$ %.2f%n", p.getPreco());

                            encontrado =true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Nenhum produto encontrado");
                    }

                    break;

                //relatorio
                case 3:

                    System.out.println("\n===== Relatório de Produtos =====");

                    if (produtos.isEmpty()) {

                        System.out.println("Nenhum produto cadastrado.");

                    } else {

                        for (produto p : produtos) {

                            System.out.println("----------------------------");
                            System.out.println("Codigo: " + p.getCodigo());
                            System.out.println("Nome: " + p.getNome());
                            System.out.printf("Preco: R$ %.2f%n", p.getPreco());
                        }

                        System.out.println("----------------------------");
                    }

                    System.out.println("Total de produtos cadastrados: "
                            + produtos.size());

                    break;

                //Sair
                case 4:

                    System.out.println("\nSistema encerrado. Obrigado!");

                    break;

                //Opção invalida
                default:

                    System.out.println("\nOpcao invalida! Tente novamente.");

                    break;
            }
        } while (opcao!= 4);

        entrada.close();
    }
}
    
