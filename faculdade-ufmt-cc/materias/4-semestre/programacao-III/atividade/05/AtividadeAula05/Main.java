import exercises.SafeDivision;
import exercises.TextToNumber;
import exercises.SquareRoot;
import exercises.VectorAccess;
import exercises.Propagation;
import exercises.ProductRegistration;
import exercises.StudentRegistration;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Exercise 1: Safe Division ===");
        SafeDivision safeDivision = new SafeDivision();
        safeDivision.divide(10, 0);

        System.out.println("\n=== Exercise 2: Text to Number Conversion ===");
        TextToNumber textToNumber = new TextToNumber();
        textToNumber.convert("abc");

        System.out.println("\n=== Exercise 3: Square Root Validation ===");
        SquareRoot squareRoot = new SquareRoot();
        try {
            squareRoot.calculateSquareRoot(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n=== Exercise 4: Vector Access ===");
        int[] numbers = {1, 2, 3};
        System.out.println(VectorAccess.getElement(numbers, 5));

        System.out.println("\n=== Exercise 5: Exception Propagation ===");
        Propagation propagation = new Propagation();
        try {
            propagation.firstMethod();
        } catch (Exception e) {
            System.out.println("Exception caught in main: " + e.getMessage());
        }

        System.out.println("\n=== Exercise 6: Product Registration ===");
        ProductRegistration productRegistration = new ProductRegistration();
        try {
            productRegistration.registerProduct("Laptop", -100.0, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n=== Exercise 7: Student Registration ===");
        StudentRegistration studentRegistration = new StudentRegistration();
        try {
            studentRegistration.registerStudent("John Doe", -5, 4.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}