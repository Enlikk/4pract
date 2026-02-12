package factory;

public class Resume implements Document {

    @Override
    public void open() {
        System.out.println("Открыто резюме");
    }
}