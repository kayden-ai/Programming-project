public class OrientationTask3_2 {
    public static void main(String[] args) {
        int[][] groupA = {
                {15, 19},
                {40, 20},
                {65, 21},
                {80, 22},
                {90, 23},
                {96, 25},
                {100, 28}
        };

        int[][] groupB = {
                {10, 20},
                {25, 22},
                {55, 24},
                {80, 26},
                {95, 30},
                {100, 35}
        };

        System.out.println("--- Test Run 1 (Group A) ---");
        runTest(groupA, 28, 1000);

        System.out.println("\n--- Test Run 2 (Group A again) ---");
        runTest(groupA, 28, 1000);

        System.out.println("\n--- Test Run 3 (Group B) ---");
        runTest(groupB, 35, 1000);
    }

    public static void runTest(int[][] distribution, int maxAge, int draws) {
        int[] counts = new int[maxAge + 1];

        for (int i = 0; i < draws; i++) {
            int x = (int) (Math.random() * 100) + 1;
            int j = 0;
            while (x > distribution[j][0]) {
                j++;
            }
            counts[distribution[j][1]]++;
        }

        System.out.println("Age  Count    %-share");
        for (int age = 0; age <= maxAge; age++) {
            if (counts[age] != 0) {
                System.out.printf("%-4d %-8d %.2f%%\n", age, counts[age], (double) counts[age] / draws * 100);
            }
        }
    }
}