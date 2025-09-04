import java.util.Scanner;
import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,##0.00");

        System.out.print("Digite o salário bruto do funcionário: R$ ");
        double salarioBruto = scanner.nextDouble();

        System.out.print("Digite o número de anos que o funcionário trabalhou na empresa: ");
        int anosTrabalhados = scanner.nextInt();

        double bonus = 0;
        if (anosTrabalhados > 10) {
            bonus = salarioBruto * 0.10;
        } else if (anosTrabalhados >= 5 && anosTrabalhados <= 10) {
            bonus = salarioBruto * 0.05;
        } else {
            bonus = 0;
        }

        double salarioComBonus = salarioBruto + bonus;

        double imposto = 0;
        if (salarioComBonus > 5000) {
            imposto = salarioComBonus * 0.27;
        } else if (salarioComBonus >= 3000 && salarioComBonus <= 4999.99) {
            imposto = salarioComBonus * 0.18;
        } else {
            imposto = salarioComBonus * 0.10;
        }

        double salarioLiquido = salarioComBonus - imposto;

        System.out.println("\nSalário Bruto: R$ " + df.format(salarioBruto));
        System.out.println("Bônus Recebido: R$ " + df.format(bonus));
        System.out.println("Imposto Descontado: R$ " + df.format(imposto));
        System.out.println("Salário Líquido: R$ " + df.format(salarioLiquido));

        scanner.close();
    }
}

