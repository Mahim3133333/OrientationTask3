import java.util.Random;

public class OrientationTask3_2 {
    public static void main(String[] args) {

        int[] ages = {20, 21, 22, 23, 24, 25, 26, 28, 30, 35};
        int[] limits = {16, 34, 52, 68, 82, 89, 94, 96, 98, 100};
        int[] counts = new int[ages.length];

        Random random = new Random(20);

        for (int i = 0; i < 1000; i++) {
            int number = random.nextInt(100) + 1;

            int j = 0;

            while (number > limits[j]) {
                j++;
            }

            counts[j]++;
        }

        System.out.println("Age\tCount\tPercentage");

        for (int i = 0; i < ages.length; i++) {
            System.out.println(ages[i] + "\t" + counts[i]
                    + "\t" + counts[i] / 10.0 + "%");
        }
    }
}