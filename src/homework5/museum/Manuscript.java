package homework5.museum;

public class Manuscript implements Exhibitable {

    @Override
    public void describe() {
        System.out.println("Манускрипт содержит древний текст о том, кто построил Пирамиды");
    }

    @Override
    public void preserve() {
        System.out.println("Манускрипт требует контролируемой влажности");
    }
}
