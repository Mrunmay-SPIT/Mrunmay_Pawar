public class Test2_SectionB_Q6 {
    public static void main(String[] args) {
        int[] arr = {52, 18, 37, 9, 64};
        int swaps = 0;

        System.out.print("Before Sorting: ");
        printArray(arr);

        for (int i = 0; i < arr.length - 1; i++) {
            System.out.println("\n--- Pass " + (i + 1) + " ---");

            int minIndex = i;

            System.out.println(
                "Assumed minimum: " + arr[minIndex] +
                " at index " + minIndex
            );

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;

                    System.out.println(
                        "New minimum found: " + arr[minIndex] +
                        " at index " + minIndex
                    );
                }
            }

            if (minIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
                swaps++;

                System.out.println(
                    "Swapped: " + arr[i] +
                    " to index " + i
                );
            } else {
                System.out.println("No swap needed");
            }

            System.out.print("Array after Pass " + (i + 1) + ": ");
            printArray(arr);
        }

        System.out.println("\nTotal Swaps: " + swaps);

        System.out.print("After Sorting: ");
        printArray(arr);
    }

    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}