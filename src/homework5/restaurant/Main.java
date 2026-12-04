package homework5.restaurant;

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.addDish(new HotDish(150));
        menu.printMenu();
        menu.addDish(new Drink(500));
        menu.printMenu();
    }
}
