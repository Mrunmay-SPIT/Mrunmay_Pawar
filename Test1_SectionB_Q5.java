public class Test1_SectionB_Q5 {
    public static void main(String[] args) {

        int[] arr = {4, 12, 23, 31, 55, 67, 89};
        int target = 12;

        int left = 0;
        int right = arr.length - 1;
        int steps = 0;
        boolean found = false;

        while (left <= right) {
            steps++;

            int mid = (left + right) / 2;

            System.out.println("Step " + steps +
                    ": Left=" + left +
                    " Right=" + right +
                    " Mid=" + mid +
                    " Value=" + arr[mid]);

            if (arr[mid] == target) {
                found = true;
                break;
            } else if (target < arr[mid]) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        if (found) {
            System.out.println("Found");
        } else {
            System.out.println("Not Found");
        }

        System.out.println("Total Steps = " + steps);
    }
}