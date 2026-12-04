package homework5.amusementPark;

public class RollerCoaster extends Attraction{
    @Override
    void info() {
        System.out.println("Американские горки предлагают острые ощущения!");
    }

    @Override
    void maintain() {
        System.out.println("Американские горки требуют проверки безопасности");
    }
}
