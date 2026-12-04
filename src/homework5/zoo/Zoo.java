package homework5.zoo;

public class Zoo {
    private Animal animal;

    public void addAnimal(Animal animal) {
        this.animal = animal;
    }

    public void forceToMakeSound() {
        animal.makeSound();
    }

    public void forceToMakeMove() {
        animal.makeMove();
    }

}
