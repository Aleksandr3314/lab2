import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Properties rates = new Properties();

        try (FileInputStream fis = new FileInputStream("rates.txt")) {
            rates.load(fis);
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла курсов!");
            return;
        }

        double usdRate = Double.parseDouble(rates.getProperty("USD", "3.00"));
        double eurRate = Double.parseDouble(rates.getProperty("EUR", "3.40"));

        System.out.println("Конвертер валют (BYN → USD / EUR)");
        System.out.print("Введите сумму в BYN: ");
        double byn = scanner.nextDouble();

        double usd = byn / usdRate;
        double eur = byn / eurRate;

        System.out.printf("%.2f BYN = %.2f USD\n", byn, usd);
        System.out.printf("%.2f BYN = %.2f EUR\n", byn, eur);
    }
}
