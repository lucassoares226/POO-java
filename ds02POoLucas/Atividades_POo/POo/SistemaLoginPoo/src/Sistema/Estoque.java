package Sistema;
	import java.util.ArrayList;
	public class Estoque {
	 // Lista dinâmica que guarda objetos do tipo Produto
	 private ArrayList<Produto> listaProdutos;
	 public Estoque() {
	 this.listaProdutos = new ArrayList<>();
	 }
	 public void cadastrarProduto(Produto novoProduto) {
	 listaProdutos.add(novoProduto);
	 System.out.println("Produto cadastrado com sucesso!");
	 }
	 public Produto buscarPorCodigo(int codigo) {
		 for (Produto p : listaProdutos) { // Loop "for-each"
			 if (p.getCodigo() == codigo) {
			 return p;
			 }
			 }
			 return null; // Retorna nulo se não encontrar
			 }
			 public void listarTodos() {
			 if (listaProdutos.isEmpty()) {
			 System.out.println("O estoque está vazio no momento.");
			 return;
			 }
			 System.out.println("\n--- LISTA DE PRODUTOS EM ESTOQUE ---");
			 for (Produto p : listaProdutos) {
			 System.out.println(p); // Chama automaticamente o toString()
			 }
			 }
			
	 }
