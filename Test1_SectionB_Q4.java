public class Test1_SectionB_Q4 {
    public static void main(String[] args) {

        int[] arr = {23, 67, 4, 89, 31, 55, 12};
        int target = 89;

        int steps = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            steps++;
            System.out.println("Step " + steps + ": Checking index " + i + " value " + arr[i]);

            if (arr[i] == target) {
                System.out.println("Found");
                System.out.println("Index = " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Not Found");
        }

        System.out.println("Total Steps = " + steps);
    }
}