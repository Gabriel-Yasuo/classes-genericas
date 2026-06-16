package cadastro;

public class Modelo<N, I> {

    private N nome;
    private N sobrenome;
    private I idade;
    private N endereco;
    private N email;

    public Modelo(N nome, N sobrenome, I idade, N endereco, N email) {
        this.nome      = nome;
        this.sobrenome = sobrenome;
        this.idade     = idade;
        this.endereco  = endereco;
        this.email     = email;
    }

    public N getNome()           { return nome; }
    public void setNome(N nome)  { this.nome = nome; }

    public N getSobrenome()               { return sobrenome; }
    public void setSobrenome(N sobrenome) { this.sobrenome = sobrenome; }

    public I getIdade()           { return idade; }
    public void setIdade(I idade) { this.idade = idade; }

    public N getEndereco()                { return endereco; }
    public void setEndereco(N endereco)   { this.endereco = endereco; }

    public N getEmail()           { return email; }
    public void setEmail(N email) { this.email = email; }

    public void imprimirDados() {
        System.out.println("========== CADASTRO DE CLIENTE ==========");
        System.out.println("Nome:      " + nome + " " + sobrenome);
        System.out.println("Idade:     " + idade);
        System.out.println("Endereco:  " + endereco);
        System.out.println("E-mail:    " + email);
        System.out.println("=========================================");
    }
}
