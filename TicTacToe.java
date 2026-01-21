import java.util.Scanner;

public class TicTacToe {
    static char[][] board = new char[3][3];
    static char player = 'X';
    static String p1, p2;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Welcome to Tic Tac Toe ---");
        System.out.print("Enter Name for Player 1 (X): ");
        p1 = sc.nextLine();
        System.out.print("Enter Name for Player 2 (O): ");
        p2 = sc.nextLine();

        boolean playAgain = true;
        while (playAgain) {
            initBoard();
            playGame(sc);
            
            System.out.print("\nWant to play again? (y/n): ");
            char choice = sc.next().toLowerCase().charAt(0);
            playAgain = (choice == 'y');
        }
        System.out.println("Thanks for playing!");
    }

    static void initBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
        player = 'X';
    }

    static void printBoard() {
        System.out.println("\nCurrent Board:");
        System.out.println("    0   1   2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " | ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n");
        }
    }

    static void playGame(Scanner sc) {
        int moves = 0;
        while (true) {
            printBoard();
            String name = (player == 'X') ? p1 : p2;
            System.out.println(name + "'s turn (" + player + ")");
            
            int r, c;
            while (true) {
                System.out.print("Enter row and col (0-2) e.g., '1 1': ");
                r = sc.nextInt();
                c = sc.nextInt();

                if (r >= 0 && r < 3 && c >= 0 && c < 3 && board[r][c] == ' ') {
                    board[r][c] = player;
                    break;
                }
                System.out.println("Invalid move! Try again.");
            }

            moves++;

            if (checkWin()) {
                printBoard();
                System.out.println("CONGRATS! " + name + " wins!");
                break;
            } else if (moves == 9) {
                printBoard();
                System.out.println("It's a DRAW!");
                break;
            }

            player = (player == 'X') ? 'O' : 'X';
        }
    }

    static boolean checkWin() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) return true;
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) return true;
        }
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) return true;
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) return true;
        
        return false;
    }
}
