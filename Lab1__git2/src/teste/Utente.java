package teste;

public class Utente {
	private String nome;
	private String genero;
	private int idade;
	private float altura;
	private int peso;
	
	
	public Utente(String nome, String genero, int idade, float altura, int peso) {
		this.nome = nome;
		this.genero = genero;
		this.idade = idade;
		this.altura = altura;
		this.peso = peso;
	}
	
	public String getGenero() {
		return genero;
	}

	public int getIdade() {
		return idade;
	}
	
	public float getAltura() {
		return altura;
	}
	
	public int getPeso() {
		return peso;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setAltura( float altura) {
		this.altura = altura;
	}
	
	public void setIdade (int idade) {
		this.idade = idade;
	}
	
	public void setPesi (int peso) {
		this.peso = peso;
	}
	
	public String toString() {
		
		return "idade: " + this.nome;
	}
	
	public float calcIMC (int peso, float altura) {
		
		return peso/(altura*altura);
	}
}