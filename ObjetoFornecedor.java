package aula4;

public class ObjetoFornecedor {

	public static void main(String[] args) {
		Fornecedor fornecedor1 = new Fornecedor();
        Fornecedor fornecedor2 = new Fornecedor();

        fornecedor1.setRazaoSocial("Tech Distribuidora LTDA");
        fornecedor1.setNomeFantasia("Tech Distribuidora");
        fornecedor1.setCnpj("12.345.678/0001-99");
        fornecedor1.setEndereco("Rua Central, 123 - São Paulo/SP");
        fornecedor1.setTelefone("(11) 3333-4444");
        fornecedor1.setEmail("contato@techdistribuidora.com");
        fornecedor1.setProdutoFornecido("Peças de Computador");
        fornecedor1.setiE("123.456.789.112");

        fornecedor2.setRazaoSocial("Alimentos Brasil LTDA");
        fornecedor2.setNomeFantasia("AlimBrasil");
        fornecedor2.setCnpj("98.765.432/0001-11");
        fornecedor2.setEndereco("Av. das Indústrias, 987 - Rio de Janeiro/RJ");
        fornecedor2.setTelefone("(21) 5555-6666");
        fornecedor2.setEmail("vendas@alimbrasil.com");
        fornecedor2.setProdutoFornecido("Produtos Alimentícios");
        fornecedor2.setiE("987.654.321.909");

        System.out.println("-- FORNECEDOR 1 --");
        fornecedor1.exibir();
        System.out.println("\n");
        fornecedor1.preco();
        fornecedor1.envio();
        
        System.out.println("\n");
        
        System.out.println("-- FORNECEDOR 2 --");
        fornecedor2.exibir();
        System.out.println("\n");
        fornecedor2.preco();
        fornecedor2.envio();
       
	}
}
