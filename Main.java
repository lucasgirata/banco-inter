import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Pessoa pessoa = new Pessoa();
        Conta conta = new Conta();

        while(true){
            System.out.println("\n==========Bem-vindo ao Banco Inter==========");
            System.out.println("1 - Fazer Login");
            System.out.println("2 - Fazer Cadastro");
            System.out.println("3 - Sair");
            System.out.print("\nInsira a opção desejada: ");
            int opcaoMenu1 = sc.nextInt();

            if(opcaoMenu1 == 1){
                System.out.println("\n==========Realizar Login==========");
                sc.nextLine();
                System.out.print("Insira seu email: ");
                String email = sc.nextLine();

                if(email.equals(pessoa.getEmail())){
                    System.out.print("Insira sua senha: ");
                    String senha = sc.nextLine();

                    if(senha.equals(pessoa.getSenha())){
                        while(true){
                            System.out.println("\n==========Banco Inter==========");
                            System.out.println("1 - Realizar Depósito");
                            System.out.println("2 - Realizar Saque");
                            System.out.println("3 - Obter Extrato");
                            System.out.println("4 - Pix");
                            System.out.println("5 - Alterar Dados do Cadastro");
                            System.out.println("6 - Sair");
                            System.out.print("Insira sua opção: ");

                            int opcaoMenu2 = sc.nextInt();

                            if(opcaoMenu2 == 1){
                                System.out.println("\n==========Realizar Depósito==========");
                                System.out.println("Saldo atual da conta: R$" + conta.getSaldo());
                                System.out.print("Insira o valor do depósito: R$");
                                float valor = sc.nextFloat();

                                if(valor > 0) {
                                    conta.deposito(valor);
                                    System.out.println("\nDepósito feito com sucesso!");
                                    System.out.println("Saldo atualizado da conta: R$" + conta.getSaldo());
                                }else{
                                    System.out.println("Valor inválido! Tente novamente.");
                                }
                            }

                            else if(opcaoMenu2 == 2){
                                System.out.println("\n==========Realizar Saque==========");
                                System.out.println("Saldo disponível da conta: R$" + conta.getSaldo());
                                System.out.print("Insira o valor do saque: R$");
                                float valor = sc.nextFloat();

                                if(valor > 0 && conta.getSaldo() >= valor){
                                    conta.saque(valor);
                                    System.out.println("\nSaque feito com sucesso!");
                                    System.out.println("Saldo atualizado da conta: R$" + conta.getSaldo());
                                }else if(valor < 0 || valor > conta.getSaldo()){
                                    System.out.println("\nValor maior que o saldo disponível! Tente novamente.");
                                }else{
                                    System.out.println("Valor inválido! Tente novamente.");
                                }
                            }

                            else if(opcaoMenu2 == 3){
                                System.out.println("\n==========Extrato da Conta==========");
                                conta.mostrarExtrato();
                            }

                            else if(opcaoMenu2 == 4){
                                System.out.println("\n==========Realizar Pix==========");
                                System.out.print("Insira o email da chave PIX: ");
                                sc.nextLine();
                                String chave = sc.nextLine();
                                System.out.print("Insira o valor do PIX: R$");
                                float valor = sc.nextFloat();
                                conta.pix(valor);
                            }

                            else if(opcaoMenu2 == 5){
                                System.out.println("\n==========Alterar Dados do Cadastro==========");
                                System.out.println("Insira o nome: ");
                                conta.setNome(sc.nextLine());
                                System.out.println("Insira a idade: ");
                                conta.setNascimento(sc.nextInt());
                                sc.nextLine();
                                System.out.println("Insira o CPF: ");
                                conta.setCpf(sc.nextLine());
                                System.out.println("Insira a senha: ");
                                conta.setSenha(sc.nextLine());

                                System.out.println("==========Dados atualizados da conta==========");
                                System.out.println("Nome: " + conta.getNome());
                                System.out.println("Idade: " + conta.getNascimento());
                                System.out.println("CPF: " + conta.getCpf());
                                System.out.println("Email: " + conta.getEmail());
                                System.out.println("Senha: " + conta.getSenha());
                            }

                            else if(opcaoMenu2 == 6){
                                System.out.println("\nObrigado por usar o Banco Inter! Até outro dia ;)");
                                break;
                            }

                            else{
                                System.out.println("\nOpção inválida! Tente outra opção.");
                            }
                        }
                    }else{
                        System.out.println("\nSenha incorreta! Tente novamente.");
                    }

                }else{
                    System.out.println("\nEmail incorreto ou não encontrado! Tente novamente.");
                }


            }else if(opcaoMenu1 == 2){
                System.out.println("\n==========Realizar novo cadastro==========");
                pessoa.Cadastro(sc);
            }

            else if(opcaoMenu1 == 3){
                System.out.println("\nMuito obrigado! Até outro dia ;)");
                break;
            }

            else{
                System.out.println("\nOpção inválida! Tente novamente.");
            }
        }
    }
}