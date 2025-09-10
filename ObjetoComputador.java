package aula4;

public class ObjetoComputador {
	    public static void main(String[] args) {
	        
	        Computador computador1 = new Computador();
	        Computador computador2 = new Computador();
	        Computador computador3 = new Computador();
	    
	        computador1.setProcessador("Intel i5");
	        computador1.setMemoriaRam(16);
	        computador1.setArmazenamento(512);
	        computador1.setPlacaMae("ASUS Prime");
	        computador1.setPlacaVideo("GTX 1660");
	        computador1.setMonitor("LG 24''");
	        computador1.setTeclado("Mecânico");
	        computador1.setMouse("Gamer");
	        
	        computador2.setProcessador("Ryzen 7");
	        computador2.setMemoriaRam(32);
	        computador2.setArmazenamento(1000);
	        computador2.setPlacaMae("MSI B450");
	        computador2.setPlacaVideo("RTX 3060");
	        computador2.setMonitor("Samsung 27''");
	        computador2.setTeclado("ABNT2");
	        computador2.setMouse("Wireless");
	        
	        computador3.setProcessador("Intel i9");
	        computador3.setMemoriaRam(64);
	        computador3.setArmazenamento(2000);
	        computador3.setPlacaMae("Gigabyte Z590");
	        computador3.setPlacaVideo("RTX 4090");
	        computador3.setMonitor("Dell 32''");
	        computador3.setTeclado("Mecânico RGB");
	        computador3.setMouse("Ergonômico");
	        
	        System.out.println("-- COMPUTADOR 1 --");
	        computador1.exibir();
	        System.out.println("\n");
	        computador1.cheio();
	        computador1.conectado();
	        computador1.lento();
	        computador1.ligado();
	        System.out.println("\n");
	        
	        System.out.println("-- COMPUTADOR 2 --");
	        computador2.exibir();
	        System.out.println("\n");
	        computador2.cheio();
	        computador2.conectado();
	        computador2.lento();
	        computador2.ligado();
	        System.out.println("\n");
	        
	        System.out.println("-- COMPUTADOR 3 --");
	        computador3.exibir();
	        System.out.println("\n");
	        computador3.cheio();
	        computador3.conectado();
	        computador3.lento();
	        computador3.ligado();
	    }
	}
