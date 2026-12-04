package homework5.botanicalGarden;

public class BotanicalGarden {
    private Plant plant;

    public void addPlant(Plant plant) {
        this.plant = plant;
        System.out.println("лог: Растение добавлено в ботанический сад");
    }

    public void maintainPlant() {
        plant.care();
    }
}
