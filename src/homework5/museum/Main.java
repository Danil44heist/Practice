package homework5.museum;

public class Main {
    public static void main(String[] args) {
        Museum museum = new Museum();
        museum.addExhibit(new Manuscript());
        museum.showExhibit();
        museum.addExhibit(new Sculpture());
        museum.showExhibit();
    }
}
