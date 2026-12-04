package homework5.amusementPark;

public class Main {
    public static void main(String[] args) {
        AmusementPark park = new AmusementPark();
        park.addAttraction(new RollerCoaster());
        park.operateAttraction();
        park.addAttraction(new Carousel());
        park.operateAttraction();
    }
}
