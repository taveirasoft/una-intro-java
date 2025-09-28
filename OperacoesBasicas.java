import java.util.Scanner;

public class OperacoesBasicas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o primeiro número inteiro: ");
        int num1 = sc.nextInt();

        System.out.print("Digite o segundo número inteiro: ");
        int num2 = sc.nextInt();

        // Subtração
        int subtracao = num1 - num2;
        System.out.println("Subtração (num1 - num2) = " + subtracao);

        // Multiplicação
        int multiplicacao = num1 * num2;
        System.out.println("Multiplicação (num1 * num2) = " + multiplicacao);

        // Divisão
        if (num2 != 0) {
            double divisao = (double) num1 / num2; // converte para double para divisão precisa
            System.out.println("Divisão (num1 / num2) = " + divisao);
        } else {
            System.out.println("Erro: divisão por zero não é permitida.");
        }

    }
}