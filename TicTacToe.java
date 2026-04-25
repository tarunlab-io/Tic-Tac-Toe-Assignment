import java.util.Random;
import java.util.Scanner;

public class TicTacToe {
    private char[][] board;
    private char player1Symbol;
    private char player2Symbol;
    private int currentPlayer;

    public TicTacToe() {
        board = new char[3][3];
        initializeBoard();
    }

    // UC1: Initialize the board with '-'
    private void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    // UC1: Display the board
    public void displayBoard() {
        System.out.println("Current Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // UC2: Toss to decide first player and symbols
    public void performToss() {
        Random rand = new Random();
        int toss = rand.nextInt(2); // 0 or 1
        if (toss == 0) {
            currentPlayer = 1;
            player1Symbol = 'X';
            player2Symbol = 'O';
            System.out.println("Toss result: Player 1 starts first with symbol 'X'");
        } else {
            currentPlayer = 2;
            player2Symbol = 'X';
            player1Symbol = 'O';
            System.out.println("Toss result: Player 2 starts first with symbol 'X'");
        }
    }

    // UC3: Accept user slot input (1-9)
    public int getSlotInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter slot number (1-9): ");
        return sc.nextInt();
    }

    // UC4: Convert slot (1-9) to row and column
    public int[] convertSlotToIndices(int slot) {
        int index = slot - 1; // 0-based indexing
        int row = index / 3;
        int col = index % 3;
        return new int[]{row, col};
    }

    // UC5: Validate the user move
    public boolean validateMove(int row, int col) {
        // Boundary check (Row and column must be 0-2)
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Invalid input: Position out of bounds.");
            return false;
        }
        // Cell empty check
        if (board[row][col] != '-') {
            System.out.println("Invalid move: Cell already occupied.");
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        game.displayBoard();
        game.performToss();
        
        int slot = game.getSlotInput();
        int[] indices = game.convertSlotToIndices(slot);
        
        if (game.validateMove(indices[0], indices[1])) {
            System.out.println("Move is valid. Proceeding...");
        } else {
            System.out.println("Move is invalid. Action rejected.");
        }
    }
}
