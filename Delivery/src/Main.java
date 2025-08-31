import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Map<Address, Integer> costPerAddress = new HashMap<>();

        Address address1 = new Address("Россия", "Москва");
        Address address2 = new Address("Россия", "Казань");
        Address address3 = new Address("США", "Нью-Йорк");
        Address address4 = new Address("Германия", "Берлин");

        costPerAddress.put(address1, 200);
        costPerAddress.put(address2, 200);
        costPerAddress.put(address3, 300);
        costPerAddress.put(address4, 250);

        Scanner scanner = new Scanner(System.in);
        int totalCost = 0;

        while (true) {
            System.out.println("Заполнение нового заказа.");
            System.out.print("Введите страну: ");
            String country = scanner.nextLine();

            if (country.equals("end")) {
                break;
            }

            System.out.print("Введите город: ");
            String city = scanner.nextLine();
            System.out.print("Введите вес (кг): ");
            int weight = Integer.parseInt(scanner.nextLine());

            Address currentAddress = new Address(country, city);

            if (costPerAddress.containsKey(currentAddress)) {
                int costPerKg = costPerAddress.get(currentAddress);
                int deliveryCost = costPerKg * weight;
                totalCost += deliveryCost;
                System.out.println("Стоимость доставки составит: " + deliveryCost + " руб.");
                System.out.println("Общая стоимость всех доставок: " + totalCost + " руб.");
            } else {
                System.out.println("Доставки по этому адресу нет");
            }
        }
    }
}