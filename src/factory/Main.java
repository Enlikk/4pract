package factory;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        DocumentCreator creator = null;

        System.out.println("Выберите тип документа:");
        System.out.println("1 - Report");
        System.out.println("2 - Resume");
        System.out.println("3 - Letter");
        System.out.println("4 - Invoice");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1 -> creator = new ReportCreator();
            case 2 -> creator = new ResumeCreator();
            case 3 -> creator = new LetterCreator();
            case 4 -> creator = new InvoiceCreator();
            default -> System.out.println("Неверный выбор");
        }

        if (creator != null) {
            Document doc = creator.createDocument();
            doc.open();
        }
    }
}