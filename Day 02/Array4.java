
public class Array4 {
    public static void main(String[] args) {

        int[] arr = {10, 50, 20, 80, 40};

        // Manual sorting (Ascending order)
        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr.length - 1; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                }
            }
        }

        // Finding second largest
        int secondLargest = arr[arr.length - 2];
        System.out.println("\nSecond Largest: " + secondLargest);
    }
}
