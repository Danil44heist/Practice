package homework5.restaurant;

public class Menu {
    private Dish dish;

    public void addDish(Dish dish) {
        this.dish = dish;
        System.out.println("лог: Блюдо добалено в меню!");
    }

    public void printMenu() {
        dish.getDescription();
    }
}
