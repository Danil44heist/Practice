package homework5.petSystem;

public class PetSystem {
    private Pet pet;

    public void addPet(Pet pet) {
        this.pet = pet;
        System.out.println("лог: Питомец добавлен!");
    }

    public void forceToEat() {
        pet.eat();
    }

    public void forceToPlay() {
        if (this.pet instanceof Playable) {
            Playable playablePet = (Playable) this.pet;
            playablePet.play();
        } else {
            System.out.println("Ошибка: с питомцем нельзя поиграть!");
        }
    }

    public void forceToWalk() {
        if (this.pet instanceof Walkable) {
            Walkable walkablePet = (Walkable) this.pet;
            walkablePet.walk();
        } else {
            System.out.println("Ошибка: c с питомцем нельзя погулять!");
        }
    }
}
