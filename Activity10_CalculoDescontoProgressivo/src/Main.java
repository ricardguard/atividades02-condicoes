import java.util.Scanner;
import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,##0.00");

        System.out.print("Digite o valor total da compra: R$ ");
        double valorOriginal = scanner.nextDouble();

        double percentualDesconto = 0;
        double valorDesconto = 0;
        double valorFinal = 0;

        if (valorOriginal > 500) {
            percentualDesconto = 0.20;
        } else if (valorOriginal >= 200 && valorOriginal <= 500) {
            percentualDesconto = 0.10;
        } else if (valorOriginal >= 100 && valorOriginal < 200) {
            percentualDesconto = 0.05;
        } else {
            percentualDesconto = 0;
        }

        valorDesconto = valorOriginal * percentualDesconto;
        valorFinal = valorOriginal - valorDesconto;

        System.out.println("\nValor Original: R$ " + df.format(valorOriginal));
        System.out.println("Percentual de Desconto Aplicado: " + (percentualDesconto * 100) + "%");
        System.out.println("Valor do Desconto: R$ " + df.format(valorDesconto));
        System.out.println("Valor Final da Compra: R$ " + df.format(valorFinal));

        scanner.close();
    }
}

