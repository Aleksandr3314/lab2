import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double usdRate = 3.25;
        double eurRate = 3.45;

        System.out.println("Конвертер валют (BYN → USD / EUR)");
        System.out.print("Введите сумму в BYN: ");
        double byn = scanner.nextDouble();

        double usd = byn / usdRate;
        double eur = byn / eurRate;

        System.out.printf("%.2f BYN = %.2f USD\n", byn, usd);
        System.out.printf("%.2f BYN = %.2f EUR\n", byn, eur);
    }
}
