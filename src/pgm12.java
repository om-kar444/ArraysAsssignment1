public class pgm12 {
    public static void main(String[] args) {
        int[] arr = {1, 2, -3, 4, 5, -6, 7};
        int index = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                arr[index] = arr[i];
                index++;   // move inside
            }
        }

        // Print only valid elements
        for (int i = 0; i < index; i++) {
            System.out.println(arr[i]);
        }
    }
}
