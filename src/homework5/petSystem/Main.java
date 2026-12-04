package homework5.petSystem;

public class Main {
    public static void main(String[] args) {
        PetSystem tamagotchi = new PetSystem();
        tamagotchi.addPet(new Cat());
        tamagotchi.forceToEat();
        tamagotchi.forceToPlay();
        tamagotchi.forceToWalk();

        tamagotchi.addPet(new Dog());
        tamagotchi.forceToEat();
        tamagotchi.forceToPlay();
        tamagotchi.forceToWalk();

    }
}
