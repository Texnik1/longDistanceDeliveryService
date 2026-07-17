import java.util.Objects;

public abstract class Parcel { // абстрактный класс Посылка
    protected String description; // краткое описание
    protected int weight; // вес
    protected String deliveryAddress; // адрес места назначения посылки
    protected int sendDay; // день месяца, в который посылка была отправлена

    public Parcel(String description, int weight, String deliveryAddress, int sendDay) {
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
    }

    protected abstract int getBaseCostPerUnit(); // Возвращает базовую стоимость единицы веса для данного типа посылки

    public void packageItem() { // Упаковывает посылку. Общая логика: сначала специфичная упаковка, затем общая
        doSpecificPackaging();
        System.out.println("Посылка <<" + description + ">> упакована");
    }

    protected void doSpecificPackaging() { // Специфичная упаковка для конкретного типа посылки

    }

    public void deliver() { // Доставляет посылку по адресу
        System.out.println("Посылка <<" + description + ">> доставлена по адресу " + deliveryAddress);
    }

    public int calculateDeliveryCost() { // Вычисляет стоимость доставки: вес * базовая стоимость единицы
        return weight * getBaseCostPerUnit();
    }

    // Геттеры для полей (могут пригодиться в тестах и других частях)
    public String getDescription() {
        return description;
    }

    public int getWeight() {
        return weight;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public int getSendDay() {
        return sendDay;
    };
}
