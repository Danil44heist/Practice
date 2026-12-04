package homework5.museum;

public class Museum {
    private Exhibitable exhibit;

    public void addExhibit(Exhibitable exhibit) {
        this.exhibit = exhibit;
        System.out.println("Экспонат добавлен в музей");
    }

    public void showExhibit() {
        exhibit.describe();
        exhibit.preserve();
    }
}
