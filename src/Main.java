import ru.netology.service.CustomsService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Écrivez le prix et le poids de" +
                    " votre article, s'il vous plaît"); //просьба ввести вводные

            System.out.print("Le prix: ");
            int price = scanner.nextInt();
            System.out.print("Le poids: ");
            int weight = scanner.nextInt();

            int result = CustomsService.calcTariff(price, weight);
            System.out.println("Taxe calculée: " + result);
    }
}