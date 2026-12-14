public class task2 {
    public static void main(String[] args) {

        int[] arr = {10, 25, 8, 30, 15, 30};

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        System.out.print("Array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            }
            else if (arr[i] < largest && arr[i] > secondLargest) {
                secondLargest = arr[i];
            }
        }

        System.out.println("\nLargest: " + largest);

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("No second largest distinct number.");
        } else {
            System.out.println("Second largest: " + secondLargest);
        }
    }
}

