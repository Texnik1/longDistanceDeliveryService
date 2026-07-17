public class PerishableParcel extends Parcel { // скоропортящаяся посылка

    private static final int BASE_COST = 3;
    private final int timeToLive; // Срок хранения в днях

    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);
        this.timeToLive = timeToLive;
    }

    @Override
    protected int getBaseCostPerUnit() {
        return BASE_COST;
    }

    public boolean isExpired(int currentDay) { // Проверяет, испортилась ли посылка
        // Если (день отправки + срок жизни) >= текущий день — посылка не испортилась
        return (sendDay + timeToLive) < currentDay;
    }
}
