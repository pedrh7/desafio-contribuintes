package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos contribuintes você vai digitar? ");
        int n = sc.nextInt();

        List<TaxPayer> list = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            System.out.println();
            System.out.println("Digite os dados do contribuinte #" + i + ":");

            System.out.print("Renda anual com salário: ");
            double salario = sc.nextDouble();

            System.out.print("Renda anual com prestação de serviço: ");
            double servicos = sc.nextDouble();

            System.out.print("Renda anual com ganho de capital: ");
            double gc = sc.nextDouble();

            System.out.print("Gastos médicos: ");
            double gastosM = sc.nextDouble();

            System.out.print("Gastos educacionais: ");
            double gastosE = sc.nextDouble();

            TaxPayer tp = new TaxPayer(salario, servicos, gc, gastosM, gastosE);
            list.add(tp);
        }

        System.out.println();
        System.out.println("RELATÓRIO:");

        for (TaxPayer tp : list) {
            System.out.printf("Imposto sobre salário: %.2f%n", tp.impostoSobreSalario());
            System.out.printf("Imposto sobre serviços: %.2f%n", tp.impostoSobreServicos());
            System.out.printf("Imposto sobre ganho de capital: %.2f%n", tp.impostoSobreGC());
            System.out.printf("Imposto bruto total: %.2f%n", tp.impostoBrutoTotal());
            System.out.printf("Abatimento: %.2f%n", tp.abatimento());
            System.out.printf("Imposto devido: %.2f%n", tp.impostoLiquido());
            System.out.println();
        }

        sc.close();
    }
}
