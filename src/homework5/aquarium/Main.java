package homework5.aquarium;

public class Main {
    public static void main(String[] args) {
        Aquarium aquarium = new Aquarium();
        aquarium.addSeaCreature(new Shark());
        aquarium.showMovement();

        aquarium.addSeaCreature(new Starfish());
        aquarium.showMovement();
    }
}
