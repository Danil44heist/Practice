package homework5.amusementPark;

public class Carousel extends Attraction{
    @Override
    void info() {
        System.out.println("Карусель - спокойный аттракцион");
    }

    @Override
    void maintain() {
        System.out.println("Карусель требует технического обслуживания");
    }
}
