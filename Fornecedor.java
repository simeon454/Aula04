package aula4;

public class Fornecedor {
	String razaoSocial;
    String nomeFantasia;
    String cnpj;
    String endereco;
    String telefone;
    String email;
    String produtoFornecido;
    String iE;

    public String getRazaoSocial() {
        return razaoSocial;
    }
    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public String getNomeFantasia() {
        return nomeFantasia;
    }
    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }

    public String getCnpj() {
        return cnpj;
    }
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getProdutoFornecido() {
        return produtoFornecido;
    }
    public void setProdutoFornecido(String produtoFornecido) {
        this.produtoFornecido = produtoFornecido; 	
    } public String getiE() {
    	return iE;
    	
    } public void setiE(String iE) {
    	this.iE = iE;
    	
    } public void exibir () {
    	System.out.println("RAZÃO SOCIAL: " + razaoSocial);
    	System.out.println("NOME FANTASIA: " + nomeFantasia);
    	System.out.println("CNPJ: " + cnpj);
    	System.out.println("ENDEREÇO: " + endereco);
    	System.out.println("TELEFONE: " + telefone);
    	System.out.println("E-MAIL: " + email);
    	System.out.println("PRODUTO FORNECIDO: " + produtoFornecido);
    	System.out.println("INSCRIÇÃO ESTADUAL: " + iE);
    } public void preco () {
    	System.out.println("O produto fornecido: " + produtoFornecido + " custa R$596,80");
    } public void envio () {
    	System.out.println("O produto fornecido " + produtoFornecido + " está sendo enviado");
    }
}
