package homework5.farm;

public class Cow extends Animal{
    @Override
    void feed() {
        System.out.println("Корова ест траву");
    }

    @Override
    void care() {
        System.out.println("Корове требуется выпас");
    }

    @Override
    void produce() {
        System.out.println("Корова дает молоко");
    }
}
