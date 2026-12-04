package homework5.farm;

public class Farm {
    private Animal animal;

    public void addAnimal(Animal animal) {
        this.animal = animal;
        System.out.println("лог: Животное принято на ферму");
    }

    public void serviceAnimal() {
        animal.feed();
        animal.care();
        animal.produce();
    }
}
