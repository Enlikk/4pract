package factory;

public class Report implements Document {

    @Override
    public void open() {
        System.out.println("Открыт отчет");
    }
}