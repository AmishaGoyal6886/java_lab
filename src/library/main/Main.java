package library.main;

import library.model.LibraryResource;
import library.model.Book;
import library.model.DigitalResource;
import library.model.Printable;
import library.util.InputValidator;

public class Main {

    public static void main(String[] args) {

        LibraryResource[] resources = new LibraryResource[5];

        resources[0] = new Book(101, "Java Programming", "James Gosling");
        resources[1] = new Book(102, "Data Structures", "Mark Allen");
        resources[2] = new DigitalResource(103, "Machine Learning", "Tom Mitchell");
        resources[3] = new DigitalResource(104, "Artificial Intelligence", "Stuart Russell");
        resources[4] = new Book(105, "Operating Systems", "Galvin");

        int[] overdueDays = {5, 0, 3, 7, 2};

        double totalFine = 0;

        for (int i = 0; i < resources.length; i++) {

            if (InputValidator.validateResourceId(
                    resources[i].getResourceId())
                    && InputValidator.validateFineDays(overdueDays[i])) {

                ((Printable) resources[i]).printDetails();

                double fine = resources[i].calculateFine(overdueDays[i]);

                System.out.println("Overdue Days : " + overdueDays[i]);
                System.out.println("Fine         : Rs. " + fine);
                System.out.println();

                totalFine += fine;
            }
        }

        System.out.println("==============================");
        System.out.println("Total Fine : Rs. " + totalFine);
        System.out.println("==============================");

        LibraryResource.displayTotalResources();
    }
}