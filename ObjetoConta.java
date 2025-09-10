package aula4;
import java.util.Scanner;
public class ObjetoConta {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
        double saque;
        double deposito;
        Conta conta1 = new Conta();
        Conta conta2 = new Conta();

        conta1.setNumero("12345-6");
        conta1.setAgencia("1111");
        conta1.setTitular("Gabriel simon");
        conta1.setSaldo(1500.50);
        conta1.setTipo("Conta Corrente");

        conta2.setNumero("77777-7");
        conta2.setAgencia("0002");
        conta2.setTitular("Maria Silva");
        conta2.setSaldo(3200.50);
        conta2.setTipo("Poupança");
        
        System.out.println("-- CONTA 1 --");
        conta1.exibir();
        System.out.println("\n");
        System.out.println("Informe o valor do saque: R$");
        saque = ler.nextDouble();
        System.out.println("Informe o valor do depósito: R$");
        deposito = ler.nextDouble();
        
        conta1.depositar(deposito);
        
        conta1.sacar(saque);
       
        System.out.println("O saldo é: R$" + conta1.getSaldo());
        
        System.out.println("\n");
        
        System.out.println("-- CONTA 2 --");
        conta2.exibir();
        System.out.println("\n");
        System.out.println("Informe o valor do saque: R$");
        saque = ler.nextDouble();
        System.out.println("Informe o valor do depósito: R$");
        deposito = ler.nextDouble();
        
        conta2.depositar(deposito);
        
        conta2.sacar(saque);
        
        System.out.println("O saldo é: R$" + conta2.getSaldo());
        
        ler.close();
        
        
        
        
    }
}