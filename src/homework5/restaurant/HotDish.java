package homework5.restaurant;

public class HotDish extends Dish{
    private int temperature;

    public HotDish(int temperature) {
        this.temperature = temperature;
    }

    @Override
    void getDescription() {
        System.out.println("Температрура горячего блюда " + this.temperature + " градусов");
    }
}
