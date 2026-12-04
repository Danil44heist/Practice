package homework5.farm;

public class Main {
    public static void main(String[] args) {
        Farm farm = new Farm();
        farm.addAnimal(new Chicken());
        farm.serviceAnimal();
        farm.addAnimal(new Cow());
        farm.serviceAnimal();
    }
}
