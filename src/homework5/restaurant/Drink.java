package homework5.restaurant;

public class Drink extends Dish{
    private int volume;

    public Drink(int volume) {
        this.volume = volume;
    }

    @Override
    void getDescription() {
        System.out.println("Объем напитка " + this.volume + " мл.");
    }
}
