import java.util.Random;
import java.util.Scanner;

public class battleships {
    static final int SIZE = 10;
    static final int[] SHIP_SIZES = {5, 4, 3, 3, 2};

    static boolean[][] hasShip = new boolean[SIZE][SIZE];
    static char[][] board = new char[SIZE][SIZE];

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // start with an empty board
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                board[r][c] = '.';
            }
        }

        placeShips();

        int shipCells = 0;
        for (int s : SHIP_SIZES) shipCells += s;

        int hits = 0;
        int shots = 0;

        System.out.println("=== BATTLESHIP ===");
        System.out.println("Guess like a7 (letter = row, number = column). Type 'quit' to exit.");

        while (hits < shipCells) {
            printBoard();
            System.out.print("Your guess: ");
            String input = in.nextLine().trim().toLowerCase();

            if (input.equals("quit")) {
                System.out.println("Game over. Thanks for playing!");
                return;
            }

            int[] pos = parseGuess(input);
            if (pos == null) {
                System.out.println("Invalid input. Try something like a7 or j10.");
                continue;
            }

            int row = pos[0];
            int col = pos[1];

            if (board[row][col] != '.') {
                System.out.println("You already guessed that one!");
                continue;
            }

            shots++;
            if (hasShip[row][col]) {
                board[row][col] = 'H';
                hits++;
                System.out.println("HIT!");
            } else {
                board[row][col] = '-';
                System.out.println("Miss.");
            }
        }

        printBoard();
        System.out.println("You sank all the ships in " + shots + " shots!");
    }

    static void placeShips() {
        Random rand = new Random();

        for (int size : SHIP_SIZES) {
            boolean placed = false;
            while (!placed) {
                boolean horizontal = rand.nextBoolean();
                int row = rand.nextInt(horizontal ? SIZE : SIZE - size + 1);
                int col = rand.nextInt(horizontal ? SIZE - size + 1 : SIZE);

                boolean free = true;
                for (int i = 0; i < size; i++) {
                    int r = horizontal ? row : row + i;
                    int c = horizontal ? col + i : col;
                    if (hasShip[r][c]) {
                        free = false;
                        break;
                    }
                }

                if (free) {
                    for (int i = 0; i < size; i++) {
                        int r = horizontal ? row : row + i;
                        int c = horizontal ? col + i : col;
                        hasShip[r][c] = true;
                    }
                    placed = true;
                }
            }
        }
    }

    static int[] parseGuess(String input) {
        if (input.length() < 2 || input.length() > 3) return null;

        char letter = input.charAt(0);
        if (letter < 'a' || letter >= 'a' + SIZE) return null;

        int number;
        try {
            number = Integer.parseInt(input.substring(1));
        } catch (NumberFormatException e) {
            return null;
        }
        if (number < 1 || number > SIZE) return null;

        return new int[]{letter - 'a', number - 1};
    }

    static void printBoard() {
        System.out.println();
        System.out.print("   ");
        for (int c = 1; c <= SIZE; c++) {
            System.out.printf("%-3d", c);
        }
        System.out.println();

        for (int r = 0; r < SIZE; r++) {
            System.out.print((char) ('A' + r) + "  ");
            for (int c = 0; c < SIZE; c++) {
                System.out.print(board[r][c] + "  ");
            }
            System.out.println();
        }
        System.out.println();
    }
}