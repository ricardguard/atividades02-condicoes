import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a média final do aluno: ");
        double media = scanner.nextDouble();

        if (media >= 7) {
            System.out.println("Aluno Aprovado!");
        } else if (media >= 5 && media < 7) {
            System.out.println("Aluno em Recuperação.");
        } else {
            System.out.println("Aluno Reprovado.");
        }

        scanner.close();
    }
}

