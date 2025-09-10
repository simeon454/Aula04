package aula4;

public class ObjetoPoltrona {
	public static void main(String[] args) {
		
		        
		        Poltrona cadeira1 = new Poltrona();
		        Poltrona cadeira2 = new Poltrona();
		        Poltrona cadeira3 = new Poltrona();
		        
		        cadeira1.setMarca("Flexform");
		        cadeira1.setCor("Preta");
		        cadeira1.setQualidade("5 ⭐⭐⭐⭐⭐");
		        
		        cadeira2.setMarca("Dazz");
		        cadeira2.setCor("Vermelha");
		        cadeira2.setQualidade("5 ⭐⭐⭐⭐⭐");
		        
		        cadeira3.setMarca("ThunderX3");
		        cadeira3.setCor("Branca");
		        cadeira3.setQualidade("5 ⭐⭐⭐⭐⭐");
		        
		        System.out.println("-- CADEIRA 1 --");
		        cadeira1.exibir();
		        System.out.println();
		        cadeira1.levantar();
		        cadeira1.abaixar();
		        cadeira1.girar();
		        cadeira1.inclinar();
		        System.out.println();

		        System.out.println("-- CADEIRA 2 --");
		        cadeira2.exibir();
		        System.out.println();
		        cadeira2.levantar();
		        cadeira2.abaixar();
		        cadeira2.girar();
		        cadeira2.inclinar();
		        System.out.println();

		        System.out.println("-- CADEIRA 3 --");
		        cadeira3.exibir();
		        System.out.println();
		        cadeira3.levantar();
		        cadeira3.abaixar();
		        cadeira3.girar();
		        cadeira3.inclinar();
		    }
		}