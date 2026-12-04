package homework5.farm;

public class Chicken extends Animal{
    @Override
    void feed() {
        System.out.println("Курица ест зерно");
    }

    @Override
    void care() {
        System.out.println("Курице требуется кормушка");
    }

    @Override
    void produce() {
        System.out.println("Курица несёт яйца");
    }
}
