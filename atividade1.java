package projeto1;
import java.util.Scanner;

public class projeto2 {
    public static void main(String[] args){
        String nome, email;
        int idade;
        Scanner input = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        nome = input.next();

        System.out.print("Digite sua idade: ");
        idade = input.nextInt();

        System.out.print("Digite seu email: ");
        email = input.next();

        System.out.println("\n\n--------------------------");
        System.out.println("    Cadastro realizado"    );
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Email: " + email);
        System.out.println("--------------------------");
    }
}