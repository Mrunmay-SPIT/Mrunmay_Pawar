public class Test2_SectionB_Q5 {
    public static void main(String[] args) {
        int[] arr = {9, 21, 34, 48, 57, 66, 83};
        int target = 66;

        int left = 0;
        int right = arr.length - 1;
        int steps = 0;
        boolean found = false;

        while (left <= right) {
            int mid = (left + right) / 2;
            steps++;

            System.out.println(
                "Left=" + left +
                " Right=" + right +
                " Mid=" + mid +
                " Value=" + arr[mid]
            );

            if (arr[mid] == target) {
                System.out.println("Found at index " + mid);
                found = true;
                break;
            } else if (target < arr[mid]) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        if (!found) {
            System.out.println("Not Found");
        }

        System.out.println("Total Steps = " + steps);
    }
}