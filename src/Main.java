import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        //Task 11
        int[] nums11 = {2, 4, 6, 8, 1, 3, 5, 7};
        System.out.print("Array: ");
        for (int num : nums11)
            System.out.print(num + " ");
        int sum11 = 0;
        for (int i = 1; i <= 7; i += 2)
            sum11 += nums11[i];
        System.out.println("Sum: " + sum11);
        System.out.println();

        //Task 12
        int[] nums12 = {-42, 17, 0, 88, -9, 34, -71, 5, 62, -18};
        System.out.print("Array: ");
        int count12 = 0;
        for (int num : nums12) {
            System.out.print(num + " ");
            if (num % 3 == 0)
                count12++;
        }
        System.out.println("Count: " + count12);
        System.out.println();

        //Task 13
        int[] nums13 = {29, -64, 11, -3, 95, 0, -47, 52};
        System.out.print("Array: ");
        for (int num : nums13)
            System.out.print(num + " ");
        System.out.println();
        System.out.print("Search: ");
        int find13 = input.nextInt();
        boolean found13;
        for (int i = 0; i < nums13.length; i++){
            if (nums13[i] == find13) {
                found13 = true;
                System.out.println("Found at index: " + i);
                break;
            }
            if (i == nums13.length - 1)
                System.out.println("Not found.");
        }
        System.out.println();

        //Task14
        int[] nums14 = {-15, 73, 0, -84, 38, 9, -51};
        for (int num : nums14)
            System.out.print(num + " ");
        System.out.println();
        System.out.print("Limit: ");
        int lim14 = input.nextInt();
        for (int i = 0; i < nums14.length; i++) {
            if (nums14[i] > lim14)
                nums14[i] = lim14;
        }
        System.out.print("With limit: ");
        for (int num : nums14)
            System.out.print(num + " ");
        System.out.println();
        System.out.println();

        //Task15
        double[] prices15 = {47.99, 189.50, 12.25, 310.00, 84.75};
        System.out.println("Prices: ");
        for (double num : prices15)
            System.out.print(num + " ");
        System.out.println();
        double total15 = 0;
        double avg = 0;
        for (double price : prices15){
            total15 += price;
            avg += price / prices15.length;
        }
        System.out.println("Total: " + total15 + ": average: " + avg);
        System.out.println();

        //Task 16
        int[] scores16 = new int[6];
        int score16 = 0;
        int pass16 = 0;
        System.out.println("Enter 6 scores.");
        for (int i = 0; i < scores16.length; i++){
            score16 = input.nextInt();
            if (score16 > 100 || score16 < 0) {
                System.out.println("Invalid input.");
                i--;
            }
            else {
                scores16[i] = score16;
                if (score16 >= 60)
                    pass16++;
            }
        }
        System.out.println("Passed: " + pass16);
        System.out.println();

        //Task 17
        int[] nums17 = {-33, 68, 0, -19, 91, 24};
        int[] copyD = new int[nums17.length];
        System.out.print("Original: ");
        for (int num : nums17) {
            System.out.print(num + " ");
        }
        System.out.println();
        System.out.print("Doubled: ");
        for (int i = 0; i < copyD.length; i++) {
            copyD[i] = nums17[i] * 2;
            System.out.print(copyD[i] + " ");
        }
        System.out.println();
        System.out.println();

        //Task 18
        int[] nums18 = {-58, 14, 0, 82, -27, 41};
        int[] match18 = {19, 14, 6, -12, -27, -45};
        int match = 0;
        for (int num : nums18)
            System.out.print(num + " ");
        System.out.println();
        for (int num : match18)
            System.out.print(num + " ");
        System.out.println();
        for (int i = 0; i < nums18.length; i++){
            if (nums18[i] == match18[i])
                match++;
        }
        System.out.println("Matches: " + match);
        System.out.println();

        //Task 19
        int[][] matrix19 = {
                {-34, 71, 0},
                {18, -92, 46},
                {-5, 63, -29}
        };
        int sum19;
        for (int[] array : matrix19){
            for (int num : array){
                System.out.print(num + " ");
            }
            System.out.println();
        }
        System.out.print("Sums: ");
        for (int[] array : matrix19){
            sum19 = 0;
            for (int num : array)
                sum19 += num;
            System.out.print(sum19 + " ");
        }

        //Task 20
        int[][] matrix20 = {
                {-67, 23, 0, 89},
                {41, -15, 74, -98},
                {12, -53, 36, -8}
        };
        int max;
        for (int i = 0; i < matrix20.length; i++){
            max = matrix20[i][0];
            for (int j = 0; j < matrix20[i].length; j++){
                System.out.print(matrix20[i][j] + " ");
                if (matrix20[i][j] > max)
                    max = matrix20[i][j];
            }
            System.out.println(" ---> Largest number: " + max);
        }

    }
}
