package homework5.zoo;

public class Bird extends Animal{
    @Override
    void makeSound() {
        System.out.println("Птица чирикает");
    }

    @Override
    void makeMove() {
        System.out.println("Птица летает");
    }
}
