import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp { // базовый консольной интерфейс
    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>(); // Список всех посылок для общих операций

    private static List<Trackable> trackableItems = new ArrayList<>();

    // Коробки для каждого типа посылок (дженерики)
    private static ParcelBox<StandardParcel> standardBox;
    private static ParcelBox<FragileParcel> fragileBox;
    private static ParcelBox<PerishableParcel> perishableBox;

    public static void main(String[] args) {
        // Инициализируем коробки с разумным максимальным весом
        standardBox = new ParcelBox<>(200);
        fragileBox = new ParcelBox<>(150);
        perishableBox = new ParcelBox<>(180);

        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static int parseChoice(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            // чтобы сработал default в switch
            return -1;
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("0 — Завершить");
    }

    private static void addParcel() {
        System.out.println("\n--- Добавление посылки ---");
        System.out.print("Описание посылки: ");
        String description = scanner.nextLine().trim();
        if (description.isEmpty()) {
            description = "Без описания";
        }

        System.out.print("Вес посылки (целое число): ");
        int weight = parseIntSafe(scanner.nextLine(), 1);

        System.out.print("Адрес доставки: ");
        String deliveryAddress = scanner.nextLine().trim();
        if (deliveryAddress.isEmpty()) {
            deliveryAddress = "Не указан";
        }

        System.out.print("День отправки (число от 1 до 31): ");
        int sendDay = parseIntSafe(scanner.nextLine(), 15);
        if (sendDay < 1 || sendDay > 31) {
            sendDay = 15;
            System.out.println("[Инфо] День отправки скорректирован на 15.");
        }

        System.out.println("Выберите тип посылки:");
        System.out.println("1 — Стандартная");
        System.out.println("2 — Хрупкая");
        System.out.println("3 — Скоропортящаяся");
        System.out.print("Ваш выбор (1-3): ");
        int typeChoice = parseIntSafe(scanner.nextLine(), 1);

        Parcel parcel = null;

        if (typeChoice == 1) {
            parcel = new StandardParcel(description, weight, deliveryAddress, sendDay);
            standardBox.addParcel((StandardParcel) parcel);
        } else if (typeChoice == 2) {
            parcel = new FragileParcel(description, weight, deliveryAddress, sendDay);
            fragileBox.addParcel((FragileParcel) parcel);
            // Трекинг не используется в этом варианте меню
        } else if (typeChoice == 3) {
            System.out.print("Срок жизни посылки в днях (целое число > 0): ");
            int timeToLive = parseIntSafe(scanner.nextLine(), 7);
            if (timeToLive <= 0) {
                timeToLive = 7;
                System.out.println("[Инфо] Срок жизни скорректирован на 7 дней.");
            }
            parcel = new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
            perishableBox.addParcel((PerishableParcel) parcel);
        } else {
            System.out.println("Неверный тип посылки. Посылка не создана.");
            return;
        }

        allParcels.add(parcel);
        System.out.println("Посылка успешно добавлена!");
    }

    private static void sendParcels() {
        if (allParcels.isEmpty()) {
            System.out.println("Нет посылок для отправки.");
            return;
        }
        for (Parcel p : allParcels) {
            p.packageItem();
            p.deliver();
        }
    }

    private static void calculateCosts() {
        int totalCost = 0;
        for (Parcel p : allParcels) {
            totalCost += p.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость доставки всех посылок: " + totalCost);
    }

    // Безопасный парсинг целого числа. При ошибке возвращает значение по умолчанию
    private static int parseIntSafe(String input, int defaultValue) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}