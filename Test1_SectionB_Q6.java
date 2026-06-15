import java.util.Arrays;

public class Test1_SectionB_Q6 {
    public static void main(String[] args) {

        int[] arr = {64, 25, 12, 22, 11};

        int step = 0;

        System.out.println("Before Sorting: " + Arrays.toString(arr));

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    step++;

                    System.out.println("After Step " + step + ": "
                            + Arrays.toString(arr));
                }
            }
        }

        System.out.println("Total Steps = " + step);
        System.out.println("Final Sorted Array: " + Arrays.toString(arr));
    }
}