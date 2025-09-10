package aula4;

public class Usuario {
	int id;
    String nome;
    int password;
    String permissao;
    String usuario;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getPassword() {
        return password;
    }
    public void setPassword(int password) {
        this.password = password;
    }

    public String getPermissao() {
    	
    	
        return permissao;
    }
    public void setPermissao(String permissao) {
        this.permissao = permissao;
    }

    public String getUsuario() {
        return usuario;
    }
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    public void exibir () {
    	System.out.println("ID: " + id);
    	System.out.println("NOME: " + nome);
    	System.out.println("SENHA: " + password);
    	System.out.println("PERMISSÃO: " + permissao);
    	System.out.println("USUÁRIO: " + usuario);
    } public void acesso () {
    	System.out.println("O ID " + id + " acessou a plataforma");
    } public void desconectar () {
    	System.out.println("O usuário " + usuario + " se desconectou");
    } public void permitiu () {
    	System.out.println("O ID " + id + " deu a permissão " + permissao + " para outro usuário");
    }
}
