package exercises;

public class TextToNumber {
    public void convert(String input) {
        try {
            int number = Integer.parseInt(input);
            System.out.println("Converted number: " + number);
        } catch (NumberFormatException e) {
            System.err.println("Error: The string '" + input + "' cannot be converted to an integer.");
        } finally {
            System.out.println("Operation attempt finished.");
        }
    }
}