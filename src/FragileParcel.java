public class FragileParcel extends Parcel implements Trackable { // хрупкая посылка

    private static final int BASE_COST = 4;

    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    protected int getBaseCostPerUnit() {
        return BASE_COST;
    }

    @Override
    protected void doSpecificPackaging() { // Специфичная упаковка: обёртывание в защитную плёнку
        System.out.println("Посылка <<" + description + ">> обёрнута в защитную плёнку");
    }

    @Override
    public void reportStatus(String newLocation) {
        System.out.println("Хрупкая посылка <<" + description + ">> изменила местоположение на " + newLocation);
    }
}
