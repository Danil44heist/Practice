package homework5.amusementPark;

public class AmusementPark {
    private Attraction attraction;

    public void addAttraction(Attraction attraction) {
        this.attraction = attraction;
        System.out.println("лог: Аттракцион добавлен!");
    }

    public void operateAttraction() {
        attraction.info();
        attraction.maintain();
    }
}
