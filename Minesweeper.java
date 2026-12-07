import java.util.ArrayList;
import java.util.Scanner;

public class Minesweeper {

    static void PrintBoard(String[][] hiddenGrid) {
        System.out.print("     ");
        for (int i = 1; i < 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("   +-------------------+");
        for (int i = 1; i < 10; i++) {
            System.out.println(" " + i + " | # # # # # # # # # |");
        }
        System.out.println("   +-------------------+");

        // This is the actual printboard!

        // System.out.print(" ");
        // for (int i = 1; i < 10; i++) {
        // System.out.print(i + " ");
        // }
        // System.out.println();
        // System.out.println(" +-------------------+");
        // for (int i = 0; i < 9; i++) {
        // System.out.print(" " + (i + 1) + " | ");
        // for (int j = 0; j < 9; j++) {
        // System.out.print(hiddenGrid[i][j] + " ");
        // }
        // System.out.println("|");
        // }
        // System.out.println(" +-------------------+");
    }

    static void PrintBoard(int row, int column, String action, String[][] displayGrid, String[][] hiddenGrid) {
    }

    static boolean Reveal(int row, int column, String[][] displayGrid, String[][] hiddenGrid) {
        if ((row - 1) < 0 || (row - 1) > 8 || (column - 1) < 0 || (column - 1) > 8
                || !displayGrid[row - 1][column - 1].equals("#")) {
            return false;
        } else {
            displayGrid[row - 1][column - 1] = hiddenGrid[row - 1][column - 1];
        }
        if (displayGrid[row - 1][column - 1].equals(" ")) {
            Reveal((row - 1), (column + 1), displayGrid, hiddenGrid);
            Reveal(row, (column + 1), displayGrid, hiddenGrid);
            Reveal((row + 1), (column + 1), displayGrid, hiddenGrid);
            Reveal((row - 1), column, displayGrid, hiddenGrid);
            Reveal((row + 1), column, displayGrid, hiddenGrid);
            Reveal((row - 1), (column - 1), displayGrid, hiddenGrid);
            Reveal(row, (column - 1), displayGrid, hiddenGrid);
            Reveal((row + 1), (column - 1), displayGrid, hiddenGrid);
        }
        if (hiddenGrid[row - 1][column - 1].equals("X")) {
            return true;
        } else {
            return false;
        }
    }

    static int[] Surroundings(int row, int column) {
        int[] surroundings = new int[16];
        surroundings[0] = row - 1;
        surroundings[1] = column + 1;
        surroundings[2] = row - 1;
        surroundings[3] = column;
        surroundings[4] = row - 1;
        surroundings[5] = column - 1;
        surroundings[6] = row;
        surroundings[7] = column + 1;
        surroundings[8] = row;
        surroundings[9] = column - 1;
        surroundings[10] = row + 1;
        surroundings[11] = column + 1;
        surroundings[12] = row + 1;
        surroundings[13] = column;
        surroundings[14] = row + 1;
        surroundings[15] = column - 1;
        return surroundings;
    }

    /*
     * static void Action(Scanner scanner) {
     * Object[] inputs = new Object[3];
     * System.out.print("Enter row #: ");
     * inputs[0] = scanner.nextInt();
     * System.out.print("Enter column #: ");
     * inputs[1] = scanner.nextInt();
     * System.out.print("Enter action, r for reveal, f for flag: ");
     * inputs[2] = scanner.next();
     * return inputs;
     * }
     */

    static int PromptRow(Scanner scanner) {
        System.out.print("Enter row #: ");
        return scanner.nextInt();
    }

    static int PromptColumn(Scanner scanner) {
        System.out.print("Enter column #: ");
        return scanner.nextInt();
    }

    static String PromptAction(Scanner scanner) {
        System.out.print("Enter action, r for reveal, f for flag: ");
        return scanner.next();
    }

    static int Check(int row, int column, boolean[][] grid, int number) {
        if (row < 0 || row > 8 || column < 0 || column > 8) {
            return 0;
        }
        if (grid[row][column] == true) {
            return 1;
        }
        return 0;
    }

    static int FindNumber(int row, int column, boolean[][] grid) {
        int number = 0;
        number += Check((row - 1), (column + 1), grid, number);
        number += Check((row - 1), column, grid, number);
        number += Check((row - 1), (column - 1), grid, number);
        number += Check(row, (column + 1), grid, number);
        number += Check(row, (column - 1), grid, number);
        number += Check((row + 1), (column + 1), grid, number);
        number += Check((row + 1), column, grid, number);
        number += Check((row + 1), (column - 1), grid, number);
        return number;
    }

    static int Index(boolean[] array, boolean[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            if (grid[i] == array) {
                return i;
            }
        }
        return 0;
    }

    /*
     * static String[][] Size(Scanner scanner) {
     * boolean rerun = true;
     * String[][] grid = new String[0][0];
     * 
     * while (rerun) {
     * System.out.print("Enter difficulty setting (e, m, or h): ");
     * String difficulty = scanner.next();
     * if (difficulty.equals("e")) {
     * grid = new String[8][10];
     * rerun = false;
     * } else if (difficulty.equals("m")) {
     * grid = new String[14][18];
     * rerun = false;
     * } else if (difficulty.equals("h")) {
     * grid = new String[20][24];
     * rerun = false;
     * } else {
     * System.out.println("INVALID INPUT");
     * }
     * }
     * 
     * for (String[] array : grid) {
     * for (String value : array) {
     * value = "#";
     * }
     * }
     * 
     * return grid;
     * }
     */

    public static void main(String[] args) {
        String[][] displayGrid = new String[9][9];
        boolean[][] mineGrid = new boolean[9][9];
        String[][] hiddenGrid = new String[9][9];
        for (int i = 0; i < displayGrid.length; i++) {
            for (int j = 0; j < displayGrid[i].length; j++) {
                displayGrid[i][j] = "#";
            }
        }
        for (int i = 0; i < mineGrid.length; i++) {
            for (int j = 0; j < mineGrid[i].length; j++) {
                mineGrid[i][j] = false;
            }
        }
        for (int i = 0; i < 10; i++) {
            int row = (int) (Math.random() * 9);
            int column = (int) (Math.random() * 9);
            if (mineGrid[row][column] == true) {
                i--;
                continue;
            } else {
                mineGrid[row][column] = true;
                hiddenGrid[row][column] = "X";
            }
        }
        for (boolean[] array : mineGrid) {
            for (int i = 0; i < array.length; i++) {
                if (!array[i]) {
                    hiddenGrid[Index(array, mineGrid)][i] = String
                            .valueOf(FindNumber(Index(array, mineGrid), i, mineGrid));
                    if (hiddenGrid[Index(array, mineGrid)][i].equals("0")) {
                        hiddenGrid[Index(array, mineGrid)][i] = " ";
                    }
                } else {
                    continue;
                }
            }
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println();
        System.out.println("WELCOME TO MINESWEEPER!!!");
        System.out.println();
        PrintBoard(hiddenGrid);
        System.out.println();
        while (true) {
            // PrintBoard(PromptRow(scanner), PromptColumn(scanner), PromptAction(scanner),
            // displayGrid, hiddenGrid);
            boolean end = false;
            int row = PromptRow(scanner);
            int column = PromptColumn(scanner);
            String action = PromptAction(scanner);
            System.out.print("     ");
            for (int i = 1; i < 10; i++) {
                System.out.print(i + " ");
            }
            System.out.println();
            System.out.println("   +-------------------+");
            for (int i = 1; i < 10; i++) {
                if (i == row) {
                    System.out.print(" " + i + " | ");
                    for (int j = 1; j < 10; j++) {
                        if (j == column) {
                            switch (action) {
                                case "r":
                                    if (Reveal(row, column, displayGrid, hiddenGrid)) {
                                        end = true;
                                    }
                                    System.out.print(displayGrid[row - 1][column - 1] + " ");
                                    break;
                                case "f":
                                    switch (displayGrid[i - 1][j - 1]) {
                                        case "#" -> {
                                            displayGrid[i - 1][j - 1] = "F";
                                            System.out.print(displayGrid[row - 1][column - 1] + " ");
                                        }
                                        case "F" -> {
                                            displayGrid[i - 1][j - 1] = "#";
                                            System.out.print(displayGrid[row - 1][column - 1] + " ");
                                        }
                                        default -> {
                                            continue;
                                        }
                                    }
                                    break;
                                default:

                            }
                        } else {
                            System.out.print(displayGrid[i - 1][j - 1] + " ");
                        }
                    }
                    System.out.println("|");
                } else {
                    System.out.print(" " + i + " | ");
                    for (int k = 1; k < 10; k++) {
                        System.out.print(displayGrid[i - 1][k - 1] + " ");
                    }
                    System.out.println("|");
                    // System.out.println("jhghjhgvbj");
                }
            }
            System.out.println("   +-------------------+");
            if (end) {
                System.out.println();
                System.out.println("GAME OVER!");
                System.exit(0);
            }
        }
    }
}