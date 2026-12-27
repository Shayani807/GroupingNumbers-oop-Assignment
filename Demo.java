
import java.util.Scanner;

public class Demo {

    static final String RESET = "\u001B[0m";
    static final String BLUE = "\u001B[94m";
    static final String CYAN = "\u001B[96m";
    static final String GREEN = "\u001B[92m";
    static final String RED = "\u001B[91m";
    static final String YELLOW = "\u001B[93m";
    static final String WHITE = "\u001B[97m";

    // Display application logo and title
    public static void displayLogo() {

        System.out.println(CYAN);
        System.out.println("==============================================================");
        System.out.println("       +-----+ +-----+ +-----+ +-----+ +-----+");
        System.out.println("       |  7  | |  2  | |  9  | |  4  | |  1  |");
        System.out.println("       +-----+ +-----+ +-----+ +-----+ +-----+");
        System.out.println();
        System.out.println("                 N U M B E R  S O R T E R");
        System.out.println("==============================================================");

        System.out.println(WHITE);
        System.out.println("              Grouping Numbers by Digit Count");
        System.out.println("              Java Programming Assignment");
        System.out.println("                         iCET");

        System.out.println(BLUE);
        System.out.println("==============================================================");
        System.out.println(RESET);
    }

    // Count the digits manually
    public static int countDigits(int number) {

        int count = 0;

        while (number > 0) {
            number = number / 10;
            count++;
        }

        return count;
    }

    // Search the entire array for duplicates
    public static boolean isDuplicate(int[][] numbers, int number) {

        for (int i = 0; i < numbers.length; i++) {

            for (int j = 0; j < numbers[i].length; j++) {

                if (numbers[i][j] == number) {
                    return true;
                }
            }
        }

        return false;
    }

    // Expand the two-dimensional array manually
    public static int[][] expand2DArray(int[][] numbers) {

        int[][] newArray = new int[numbers.length + 1][];

        for (int i = 0; i < numbers.length; i++) {
            newArray[i] = numbers[i];
        }

        newArray[numbers.length] = new int[0];

        return newArray;
    }

    // Expand an individual row manually
    public static int[] expand1DArray(int[] row, int number) {

        int[] newRow = new int[row.length + 1];

        for (int i = 0; i < row.length; i++) {
            newRow[i] = row[i];
        }

        newRow[row.length] = number;

        return newRow;
    }

    // Add a number to the correct digit group
    public static int[][] addNumber(int[][] numbers, int number) {

        int digits = countDigits(number);

        for (int i = 0; i < numbers.length; i++) {

            if (countDigits(numbers[i][0]) == digits) {

                numbers[i] = expand1DArray(numbers[i], number);

                return numbers;
            }
        }

        numbers = expand2DArray(numbers);

        numbers[numbers.length - 1] =
                expand1DArray(numbers[numbers.length - 1], number);

        return numbers;
    }

    // Sort digit groups using Bubble Sort
    public static void sortDigitGroups(int[][] numbers) {

        for (int i = 0; i < numbers.length - 1; i++) {

            for (int j = 0; j < numbers.length - 1 - i; j++) {

                if (countDigits(numbers[j][0]) >
                    countDigits(numbers[j + 1][0])) {

                    int[] temp = numbers[j];

                    numbers[j] = numbers[j + 1];

                    numbers[j + 1] = temp;
                }
            }
        }
    }

    // Sort numbers inside each group using Bubble Sort
    public static void sortNumbers(int[][] numbers) {

        for (int i = 0; i < numbers.length; i++) {

            for (int j = 0; j < numbers[i].length - 1; j++) {

                for (int k = 0;
                     k < numbers[i].length - 1 - j; k++) {

                    if (numbers[i][k] > numbers[i][k + 1]) {

                        int temp = numbers[i][k];

                        numbers[i][k] = numbers[i][k + 1];

                        numbers[i][k + 1] = temp;
                    }
                }
            }
        }
    }

    // Display numbers in a formatted layout
    public static void displayResults(int[][] numbers) {

        for (int i = 0; i < numbers.length; i++) {

            System.out.print(
                YELLOW + countDigits(numbers[i][0])
                + " digits\t| " + WHITE
            );

            for (int j = 0; j < numbers[i].length; j++) {

                System.out.print(numbers[i][j] + "\t");
            }

            System.out.println(RESET);
        }
    }

    // Display section headings
    public static void displayHeading(String title, String colour) {

        System.out.println();
        System.out.println(colour);
        System.out.println("======================================================================");
        System.out.println("                 " + title);
        System.out.println("======================================================================");
        System.out.println(RESET);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[][] numbers = new int[0][];

        displayLogo();

        // Read and validate user inputs
        while (true) {

            System.out.print(
                CYAN +
                "Input a positive integer (Press -1 to terminate) : "
                + WHITE
            );

            if (!input.hasNext()) {
                break;
            }

            if (!input.hasNextInt()) {

                System.out.println(
                    RED + "Invalid input, try again..." + RESET
                );

                input.next();

                continue;
            }

            int number = input.nextInt();

            if (number == -1) {
                break;
            }

            if (number <= 0) {

                System.out.println(
                    RED + "Invalid input, try again..." + RESET
                );

                continue;
            }

            if (isDuplicate(numbers, number)) {

                System.out.println(
                    RED + number +
                    " is duplicate, try again..." + RESET
                );

                continue;
            }

            numbers = addNumber(numbers, number);
        }

        // Check whether the array is empty
        if (numbers.length == 0) {

            System.out.println(
                YELLOW + "No numbers were entered." + RESET
            );

            input.close();

            return;
        }

        // Display original insertion order
        displayHeading(
            "Print Results (Insertion Order)", BLUE
        );

        displayResults(numbers);

        // Sort the groups and numbers
        sortDigitGroups(numbers);

        sortNumbers(numbers);

        // Display sorted results
        displayHeading(
            "Print Sorted Results", GREEN
        );

        displayResults(numbers);

        System.out.println(GREEN);
        System.out.println("======================================================================");
        System.out.println("               Program Completed Successfully!");
        System.out.println("======================================================================");
        System.out.println(RESET);

        input.close();
    }
}
