package aula4;

public class ObjetoUsuario {

	public static void main(String[] args) {
		 Usuario usuario1 = new Usuario();
	        Usuario usuario2 = new Usuario();
	        Usuario usuario3 = new Usuario();

	        usuario1.setId(01);
	        usuario1.setNome("Carvalho");
	        usuario1.setPassword(1234);
	        usuario1.setPermissao("Admin");
	        usuario1.setUsuario("carvalho01");

	        usuario2.setId(02);
	        usuario2.setNome("Maria");
	        usuario2.setPassword(4321);
	        usuario2.setPermissao("User");
	        usuario2.setUsuario("maria02");

	        usuario3.setId(03);
	        usuario3.setNome("João");
	        usuario3.setPassword(9999);
	        usuario3.setPermissao("Guest");
	        usuario3.setUsuario("joao03");
	        
	        System.out.println("-- USUÁRIO 1 --");
	        usuario1.exibir();
	        System.out.println("\n");
	        
	        usuario1.acesso();
	        usuario1.desconectar();
	        usuario1.permitiu();
	        System.out.println("\n");
	        System.out.println("-- USUÁRIO 2 --");
	        usuario2.exibir();
	        System.out.println("\n");
	        usuario2.acesso();
	        usuario2.desconectar();
	        usuario2.permitiu();
	        System.out.println("\n");
	        System.out.println("-- USUÁRIO 3 --");
	        usuario3.exibir();
	        System.out.println("\n");
	        usuario3.acesso();
	        usuario3.desconectar();
	        usuario3.permitiu();
	       
	    }
	}
