package javaPack;

public class Use2DArray {

    public static void main(String[] args) {
        FoodSetup();
    }

    private static void FoodSetup() {
        // Initialize an array with 2 rows and 3 columns
        String[][] foodstp = {
            {"apples", "pears", "peaches"},
            {"2", "4", "5"}
        };

        for (int i = 0; i <= foodstp.length - 1; i++) { // Loop for the rows
            for (int j = 0; j <= foodstp[i].length - 1; j++) { // Loop for the columns
                System.out.print(foodstp[i][j] + " ");
            }
            System.out.println();
        }
    }
}