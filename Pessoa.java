import java.util.Scanner;

public class Pessoa {
    private  String nome;
    private int nascimento;
    private String cpf;
    private String email;
    private String senha;

    public Pessoa (){
        this.nome = "Usuario";
        this.nascimento = 18;
        this.cpf = "123.234.456.23";
        this.email = "usuario@email.com";
        this.senha = "senha123";
    }

    public Pessoa(String nome, int nascimento, String cpf, String email, String senha) {
        this.nome = nome;
        this.nascimento = nascimento;
        this.cpf = cpf;
        this.email = email;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public int getNascimento() {
        return nascimento;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha(){
        return senha;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNascimento(int nascimento) {
        this.nascimento = nascimento;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public void Cadastro(Scanner scanner){

        scanner.nextLine();

        System.out.print("Digite seu nome: ");
        this.nome = scanner.nextLine();

        System.out.print("Digite sua idade: ");
        this.nascimento = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Digite o seu CPF: ");
        this.cpf = scanner.nextLine();

        System.out.print("Digite o seu Email: ");
        this.email = scanner.nextLine();

        System.out.print("Digite a sua Senha: ");
        this.senha = scanner.nextLine();

        System.out.println("\nCadastro feito! Informações: ");
        System.out.println("Nome: " + getNome());
        System.out.println("Idade: " + getNascimento());
        System.out.println("CPF: " + getCpf());
        System.out.println("Email: " + getEmail());
        System.out.println("Senha: " + getSenha());
    }
}

