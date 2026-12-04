package homework5.museum;

public class Sculpture implements Exhibitable{
    @Override
    public void describe() {
        System.out.println("Скульптура была найдена на затонувшем корабле Титаник");
    }

    @Override
    public void preserve() {
        System.out.println("Скульптура нуждается в реставрации");
    }
}
