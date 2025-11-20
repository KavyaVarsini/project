import java.util.InputMismatchException;
import java.util.Scanner;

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


public class TTTver2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TicTacToe game = new TicTacToe();

        int moves = 0;

        while (true) {

            game.printBoard();

            int pos = -1;   


            try {
                System.out.print("Player " + game.player + " enter (1-9): ");
                pos = sc.nextInt() - 1;  
            } 
            catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a NUMBER from 1 to 9.");
                sc.nextLine();            
            }

            if (pos < 0 || pos > 8) {
                System.out.println("Invalid position! Enter between 1-9.");
                continue;
            }

            if (game.board[pos] != ' ') {
                System.out.println("Position already taken! Try another.");
                continue;
            }

            game.board[pos] = game.player;
            moves++;

            if (game.checkWinner()) {
                game.printBoard();
                System.out.println("Player " + game.player + " WINS!");
                break;
            }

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
