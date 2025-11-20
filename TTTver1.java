import java.util.Scanner;

// ---------- TicTacToe CLASS ----------
class TicTacToe {
    char[] board = {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};
    char player = 'X';

    void printBoard() {
        System.out.println();
        System.out.println(" " + board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("---+---+---");
        System.out.println(" " + board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("---+---+---");
        System.out.println(" " + board[6] + " | " + board[7] + " | " + board[8]);
        System.out.println();
    }

    boolean checkWinner() {
        return
            (board[0] == player && board[1] == player && board[2] == player) ||
            (board[3] == player && board[4] == player && board[5] == player) ||
            (board[6] == player && board[7] == player && board[8] == player) ||

            (board[0] == player && board[3] == player && board[6] == player) ||
            (board[1] == player && board[4] == player && board[7] == player) ||
            (board[2] == player && board[5] == player && board[8] == player) ||

            (board[0] == player && board[4] == player && board[8] == player) ||
            (board[2] == player && board[4] == player && board[6] == player);
    }

    void switchPlayer() {
        player = (player == 'X') ? 'O' : 'X';
    }
}

// ---------- MAIN CLASS ----------
public class TTTver1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TicTacToe game = new TicTacToe();

        int moves = 0;   // NEW — count moves

        while (true) {

            game.printBoard();

            System.out.print("Player " + game.player + " enter (1-9): ");
            int pos = sc.nextInt() - 1;

            if (pos < 0 || pos > 8) {
                System.out.println("Invalid position!");
                continue;
            }

            if (game.board[pos] != ' ') {
                System.out.println("Already taken! Try again.");
                continue;
            }

            game.board[pos] = game.player;
            moves++;  // increase move count

            if (game.checkWinner()) {
                game.printBoard();
                System.out.println("Player " + game.player + " WINS!");
                break;
            }

            // ✔ Check for draw
            if (moves == 9) {
                game.printBoard();
                System.out.println("Match Draw!");
                break;
            }

            game.switchPlayer();
        }

        sc.close();
    }
}
