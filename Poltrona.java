package aula4;

public class Poltrona {
	String marca;
	String cor;
	String qualidade;
	
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public String getQualidade() {
		return qualidade;
	}
	public void setQualidade(String qualidade) {
		this.qualidade = qualidade;
	} public void exibir () {
		
		System.out.println("MARCA: " + marca);
		System.out.println("COR: " + cor);
		System.out.println("QUALIDADE: " + qualidade);
	} public void levantar () {
		System.out.println("A cadeira " + marca + " levanta");
	} public void abaixar () {
		System.out.println("A cadeira " + marca + " abaixa");
	} public void girar () {
		System.out.println("A cadeira " + marca + " gira");
	} public void inclinar () {
		System.out.println("A cadeira " + marca + " inclina");
	}
	
	
}
