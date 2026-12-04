package homework5.aquarium;

public class Aquarium {
    private SeaCreature seaCreature;

    public void addSeaCreature(SeaCreature seaCreature) {
        this.seaCreature = seaCreature;
        System.out.println("лог: Морское существо добавлено в аквариум!");
    }

    public void showMovement() {
        seaCreature.move();
    }
}
