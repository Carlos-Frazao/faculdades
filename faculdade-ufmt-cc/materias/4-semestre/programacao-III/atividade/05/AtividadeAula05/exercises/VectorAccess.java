package exercises;

public class VectorAccess {

    public static String getElement(int[] array, int index) {
        try {
            return "Element at index " + index + ": " + array[index];
        } catch (ArrayIndexOutOfBoundsException e) {
            return "Error: Index " + index + " is out of bounds for array of length " + array.length;
        }
    }
}