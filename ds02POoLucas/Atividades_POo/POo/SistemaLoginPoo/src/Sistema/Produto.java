package Sistema;

public class Produto {
	 private int codigo;
	 private String nome;
	 private int quantidade;
	 private double preco;
	 public Produto(int codigo, String nome, int quantidade, double preco) {
	 this.codigo = codigo;
	 this.nome = nome;
	 this.quantidade = quantidade;
	 this.preco = preco;
	 }
	 // Métodos para movimentar o estoque deste produto específico
	 public void adicionarQuantidade(int qtd) {
	 if (qtd > 0) {
	 this.quantidade += qtd;
	 }
	 }
	 public boolean removerQuantidade(int qtd) {
	 if (qtd > 0 && this.quantidade >= qtd) {
	 this.quantidade -= qtd;
	 return true;
	 }
	 return false; // Saldo insuficiente
	 }
	// Getters
	 public int getCodigo() { return codigo; }
	 public String getNome() { return nome; }
	 public int getQuantidade() { return quantidade; }
	 public double getPreco() { return preco; }
	 // Sobrescrevendo o toString para facilitar a exibição no console
	 @Override
	 public String toString() {
	 return String.format("Cód: %d | Produto: %-15s | Qtd: %d | Preço: R$%.2f",
			+ codigo, nome, quantidade, preco);
	 }
	}

