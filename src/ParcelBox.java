import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ParcelBox<T extends Parcel> { // Коробка для посылок
    private final List<T> parcels;
    private final int maxWeight;
    private int currentWeight;

    public ParcelBox(int maxWeight) { // Создаёт коробку с заданным максимальным весом
        if (maxWeight <= 0) {
            // Без исключений: просто устанавливаем разумное значение по умолчанию
            this.maxWeight = 100;
        } else {
            this.maxWeight = maxWeight;
        }
        this.parcels = new ArrayList<>();
        this.currentWeight = 0;
    }

    public void addParcel(T parcel) { // Добавляет посылку в коробку, если не будет превышен максимальный вес
        int newWeight = currentWeight + parcel.getWeight();
        if (newWeight > maxWeight) {
            System.out.println("[Предупреждение] Не удалось добавить посылку \"" + parcel.getDescription()
                    + "\": превышен максимальный вес коробки (" + currentWeight
                    + " + " + parcel.getWeight() + " > " + maxWeight + ")");
            return;
        }
        parcels.add(parcel);
        currentWeight = newWeight;
    }

    public List<T> getAllParcels() { // Возвращает неизменяемый список посылок в коробке
        return Collections.unmodifiableList(parcels);
    }

    public int getCurrentWeight() {
        return currentWeight;
    }

    public int getMaxWeight() {
        return maxWeight;
    }
}
