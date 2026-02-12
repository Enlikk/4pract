package factory;

public class Letter implements Document {

    @Override
    public void open() {
        System.out.println("Открыто письмо");
    }
}
