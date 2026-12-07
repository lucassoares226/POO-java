package Sistema;
		import java.util.Scanner;
		public class Principal {
		 public static void main(String[] args) {
		 Scanner leitor = new Scanner(System.in);
		 ContaUsuario usuario = new ContaUsuario("java2026", 3);
		 Estoque meuEstoque = new Estoque();
		 int opcaoLogin = 0;
		 // MENU 1: TELA DE ACESSO
		 while (opcaoLogin != 2) {
		 System.out.println("\n=== PORTAL DA EMPRESA ===");
		 System.out.println("1 - Acessar Controle de Estoque");
		 System.out.println("2 - Encerrar Programa");
		 System.out.print("Opção: ");
		 opcaoLogin = leitor.nextInt();
		 leitor.nextLine(); // Limpa o buffer do teclado
		 if (opcaoLogin == 1) {
		 if (usuario.isBloqueada()) {
		 System.out.println("ACESSO BLOQUEADO! Contate o administrador.");
		 } else {
		 System.out.print("Digite a senha de acesso: ");
		 String senha = leitor.nextLine();
		 if (usuario.autenticar(senha)) {
		 System.out.println("\n>> Login aprovado! Entrando no sistema...<<");
		 // Chama o método do menu interno passando o leitor e o estoque
		 exibirMenuEstoque(leitor, meuEstoque);
		 } else {
		 if (usuario.isBloqueada()) {
		 System.out.println("Senha incorreta! Limite excedido. Conta BLOQUEADA.");
		 } else {
		 System.out.println("Senha incorreta! Tentativas restantes: " +
		usuario.getTentativasRestantes());
		 }
		 }
		 }
		 } else if (opcaoLogin != 2) {
		 System.out.println("Opção inválida!");
		 }
		 }

		 System.out.println("Sistema finalizado.");
		 leitor.close();
		 }
		 // MENU 2: OPERAÇÕES DE ESTOQUE (Só acessível após login)
		 public static void exibirMenuEstoque(Scanner leitor, Estoque estoque) {
		 int opcao = 0;
		 while (opcao != 5) {
		 System.out.println("\n=== CONTROLE DE ESTOQUE ===");
		 System.out.println("1 - Cadastrar Novo Produto");
		 System.out.println("2 - Listar Produtos");
		 System.out.println("3 - Dar Entrada (Adicionar Qtd)");
		 System.out.println("4 - Dar Saída (Vender/Baixar Qtd)");
		 System.out.println("5 - Deslogar (Voltar ao Login)");
		 System.out.print("Escolha uma operação: ");
		 opcao = leitor.nextInt();
		 leitor.nextLine();
		 switch (opcao) {
		 case 1:
		 System.out.print("Código numérico do produto: ");
		 int cod = leitor.nextInt();
		 leitor.nextLine();
		 if (estoque.buscarPorCodigo(cod) != null) {
		 System.out.println("Erro: Já existe um produto com esse código!");
		 break;
		 }
		 System.out.print("Nome do produto: ");
		 String nome = leitor.nextLine();
		 System.out.print("Quantidade inicial: ");
		 int qtd = leitor.nextInt();
		 System.out.print("Preço unitário (use vírgula, ex: 19,90): ");
		 double preco = leitor.nextDouble();
		 Produto novo = new Produto(cod, nome, qtd, preco);
		 estoque.cadastrarProduto(novo);
		 break;
		 case 2:
		 estoque.listarTodos();
		 break;
		 case 3:
		 System.out.print("Digite o código do produto para entrada: ");
		 int codEntrada = leitor.nextInt();
		 Produto prodEntrada = estoque.buscarPorCodigo(codEntrada);
		 if (prodEntrada != null) {
		 System.out.print("Quantidade a adicionar: ");
		 int qtdAdd = leitor.nextInt();
		 prodEntrada.adicionarQuantidade(qtdAdd);
		 System.out.println("Estoque atualizado! Nova qtd: " +
		prodEntrada.getQuantidade());
		 } else {
		 System.out.println("Produto não encontrado.");
		 }
		 break;
		 case 4:
		 System.out.print("Digite o código do produto para saída: ");
		 int codSaida = leitor.nextInt();
		 Produto prodSaida = estoque.buscarPorCodigo(codSaida);
		 if (prodSaida != null) {
		 System.out.print("Quantidade a retirar: ");
		 int qtdRem = leitor.nextInt();
		 if (prodSaida.removerQuantidade(qtdRem)) {
		 System.out.println("Saída registrada! Restam: " +
		prodSaida.getQuantidade());
		 } else {
		 System.out.println("Erro: Quantidade insuficiente em estoque ou valor inválido.");
		 }
		 } else {
		 System.out.println("Produto não encontrado.");
		 }
		 break;
		 case 5:
		 System.out.println("Fazendo logoff...");
		 break;
		 default:
		 System.out.println("Opção inválida!");
		 }
		 }
		 }
	}
