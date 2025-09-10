package aula4;

public class Computador {

	    private String processador;
	    private int memoriaRam;
	    private int armazenamento;
	    private String placaMae;
	    private String placaVideo;
	    private String monitor;
	    private String teclado;
	    private String mouse;

	    // SETTERS
	    public void setProcessador(String processador) {
	        this.processador = processador;
	    }

	    public void setMemoriaRam(int memoriaRam) {
	        this.memoriaRam = memoriaRam;
	    }

	    public void setArmazenamento(int armazenamento) {
	        this.armazenamento = armazenamento;
	    }

	    public void setPlacaMae(String placaMae) {
	        this.placaMae = placaMae;
	    }

	    public void setPlacaVideo(String placaVideo) {
	        this.placaVideo = placaVideo;
	    }

	    public void setMonitor(String monitor) {
	        this.monitor = monitor;
	    }

	    public void setTeclado(String teclado) {
	        this.teclado = teclado;
	    }

	    public void setMouse(String mouse) {
	        this.mouse = mouse;
	    }

	    // MÉTODO EXIBIR
	    public void exibir() {
	        System.out.println("Processador: " + processador);
	        System.out.println("Memória RAM: " + memoriaRam + " GB");
	        System.out.println("Armazenamento: " + armazenamento + " GB");
	        System.out.println("Placa Mãe: " + placaMae);
	        System.out.println("Placa de Vídeo: " + placaVideo);
	        System.out.println("Monitor: " + monitor);
	        System.out.println("Teclado: " + teclado);
	        System.out.println("Mouse: " + mouse);
	    }

	    // MÉTODOS DE AÇÃO
	    public void cheio() {
	        System.out.println("O computador está cheio de arquivos!");
	    }

	    public void conectado() {
	        System.out.println("O computador está conectado à internet!");
	    }

	    public void lento() {
	        System.out.println("O computador está lento!");
	    }

	    public void ligado() {
	        System.out.println("O computador está ligado!");
	    }
	}
