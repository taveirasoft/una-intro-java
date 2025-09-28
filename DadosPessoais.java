import java.util.Scanner;

public class DadosPessoais {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        System.out.print("Digite sua altura (em metros, ex: 1.75): ");
        double altura = sc.nextDouble();

        // Exibindo os dados
        System.out.println("\nSeus dados são:");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Altura: " + altura + " m");

    }
}