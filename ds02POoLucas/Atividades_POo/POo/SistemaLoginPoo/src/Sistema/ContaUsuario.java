package Sistema;

public class ContaUsuario {
	 // Atributos privados (Encapsulamento)
	 private String senhaCorreta;
	 private int tentativasRestantes;
	 private boolean bloqueada;
	 // Construtor: define o estado inicial do objeto
	 public ContaUsuario(String senhaInicial, int limiteTentativas) {
	 this.senhaCorreta = senhaInicial;
	 this.tentativasRestantes = limiteTentativas;
	 this.bloqueada = false;
	 }
	 // Método para validar a senha
	 public boolean autenticar(String senhaDigitada) {
	 if (this.bloqueada) {
	 return false;
	 }
	 if (this.senhaCorreta.equals(senhaDigitada)) {
	 this.tentativasRestantes = 3; // Reseta as tentativas ao acertar
	 return true;
	 } else {
	 this.tentativasRestantes--;
	 if (this.tentativasRestantes <= 0) {
	 this.bloqueada = true;
	 }
	 return false;
	 }
	 }
	 // Getters para leitura segura dos estados
	 public int getTentativasRestantes() {
	 return this.tentativasRestantes;
	 }
public boolean isBloqueada() {
return this.bloqueada;
}
}
