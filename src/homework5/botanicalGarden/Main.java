package homework5.botanicalGarden;

public class Main {
    public static void main(String[] args) {
        BotanicalGarden garden = new BotanicalGarden();
        garden.addPlant(new Cactus());
        garden.maintainPlant();
        garden.addPlant(new Orchid());
        garden.maintainPlant();
    }
}
