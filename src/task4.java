public class task4 {
    public static void main(String[] args) {

        int[] arr = {4, 7, 2, 4, 9, 7, 1, 2, 8, 4};

        System.out.print("Array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.print("\nDuplicate numbers: ");

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {

            boolean alreadyPrinted = false;

            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (!alreadyPrinted) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i] == arr[j]) {
                        System.out.print(arr[i] + " ");
                        found = true;
                        break;
                    }
                }
            }
        }

        if (!found) {
            System.out.print("No duplicates found.");
        }
    }
}
