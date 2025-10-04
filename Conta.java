import java.util.ArrayList;

public class Conta extends Pessoa{
    private float saldo;
    public ArrayList<String> extrato;

    public Conta(){
        this.saldo = 0;
        this.extrato = new ArrayList<>();
    }

    public Conta(float saldo, String nome, int nascimento, String cpf, String email, String senha) {
        super(nome, nascimento, cpf, email, senha);
        this.saldo = saldo;
    }

    public float getSaldo() {
        return saldo;
    }

    public void saque(float valor){
        this.saldo = this.saldo - valor;
        extrato.add("\nSaque: -R$" + valor);
    }

    public void deposito(float valor){
        this.saldo += valor;
        extrato.add("\nDepósito: +R$" + valor);
    }

    public void pix(float valor){
        this.saldo -= valor;
        extrato.add("\nPix: -R$" + valor);
    }

    public void mostrarExtrato(){
        System.out.println("Extrato da conta: ");
        for(String acao : extrato){
            System.out.println(acao);
        }
    }
}
