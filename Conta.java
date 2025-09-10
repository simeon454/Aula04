package aula4;

public class Conta {
	String numero;
    String agencia;
    String titular;
    double saldo;
    String tipo;
    double sacar; 
    double depositar;

    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getAgencia() {
        return agencia;
    }
    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public String getTitular() {
        return titular;
    }
    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    } public void exibir () {
    	System.out.println("NÚMERO: " + numero);
    	System.out.println("AGÊNCIA: " + agencia);
    	System.out.println("TITULAR: " + titular);
    	System.out.println("SALDO: R$" + saldo);
    	System.out.println("TIPO: " + tipo);
    	
    	
    } public void sacar(double sacar) {
    	if (saldo >= sacar) {
    		saldo -= sacar;
    	} else {
    		System.out.println("Saldo insuficiente...");
    	}
    	
    } public void depositar(double depositar) {
    	saldo += depositar;
    }
    
}