package homework5.zoo;

public class Main {
    public static void main(String[] args) {
        Zoo zootopia = new Zoo();
        Animal parrot = new Bird();
        zootopia.addAnimal(parrot);
        zootopia.forceToMakeSound();
        zootopia.forceToMakeMove();

        Animal dambo = new Elephant();
        zootopia.addAnimal(dambo);
        zootopia.forceToMakeSound();
        zootopia.forceToMakeMove();

    }
}
