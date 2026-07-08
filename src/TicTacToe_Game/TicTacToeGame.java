package TicTacToe_Game;

import java.util.Scanner;

public class TicTacToeGame {

    static char[][] board = new char[3][3];
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        char playAgain;

        do {
            initializeBoard();
            showPositions();
            playGame();

            System.out.print("\nDo you want to play again? (Y/N): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("\nThank you for playing!");
        sc.close();
    }

    // Initialize the board
    public static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Display position guide
    public static void showPositions() {
        System.out.println("================================");
        System.out.println("       TIC TAC TOE GAME");
        System.out.println("================================");
        System.out.println("\nPosition Guide:");
        System.out.println(" 1 | 2 | 3 ");
        System.out.println("---|---|---");
        System.out.println(" 4 | 5 | 6 ");
        System.out.println("---|---|---");
        System.out.println(" 7 | 8 | 9 ");
        System.out.println();
    }

    // Display current board
    public static void displayBoard() {

        System.out.println();

        for (int i = 0; i < 3; i++) {

            System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);

            if (i < 2) {
                System.out.println("---|---|---");
            }
        }

        System.out.println();
    }

    // Main game logic
    public static void playGame() {

        char currentPlayer = 'X';
        int moves = 0;
        boolean gameOver = false;

        while (!gameOver) {

            displayBoard();

            System.out.println("Player " + currentPlayer + "'s Turn");
            System.out.print("Enter position (1-9): ");
            int position = sc.nextInt();

            if (position < 1 || position > 9) {
                System.out.println("Invalid position! Please enter a number between 1 and 9.");
                continue;
            }

            int row = (position - 1) / 3;
            int col = (position - 1) % 3;

            if (board[row][col] != ' ') {
                System.out.println("Position already occupied! Try again.");
                continue;
            }

            board[row][col] = currentPlayer;
            moves++;

            if (checkWinner(currentPlayer)) {
                displayBoard();
                System.out.println(" Player " + currentPlayer + " Wins!!");
                gameOver = true;
            } else if (moves == 9) {
                displayBoard();
                System.out.println("It's a Draw!");
                gameOver = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
    }

    // Check winning conditions
    public static boolean checkWinner(char player) {

        // Check rows and columns
        for (int i = 0; i < 3; i++) {

            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player) {
                return true;
            }

            if (board[0][i] == player &&
                board[1][i] == player &&
                board[2][i] == player) {
                return true;
            }
        }

        // Check diagonals
        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player) {
            return true;
        }

        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player) {
            return true;
        }

        return false;
    }
}