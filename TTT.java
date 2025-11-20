import java.util.Scanner;

public class TTT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] b = {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};
        char player = 'X';

        while (true) {
            System.out.println();
            System.out.println(" " + b[0] + " | " + b[1] + " | " + b[2]);
            System.out.println("---+---+---");
            System.out.println(" " + b[3] + " | " + b[4] + " | " + b[5]);
            System.out.println("---+---+---");
            System.out.println(" " + b[6] + " | " + b[7] + " | " + b[8]);
            System.out.println();

            System.out.print("Player " + player + " enter (1-9): ");
            int pos = sc.nextInt() - 1;      

            if (pos < 0 || pos > 8) {
                System.out.println("Invalid position!");
                continue;
            }

            if (b[pos] != ' ') {
                System.out.println("Already taken! Try again.");
                continue;
            }

            b[pos] = player;   
            if ((b[0] == player && b[1] == player && b[2] == player) ||
                (b[3] == player && b[4] == player && b[5] == player) ||
                (b[6] == player && b[7] == player && b[8] == player) ||
                (b[0] == player && b[3] == player && b[6] == player) ||
                (b[1] == player && b[4] == player && b[7] == player) ||
                (b[2] == player && b[5] == player && b[8] == player) ||
                (b[0] == player && b[4] == player && b[8] == player) ||
                (b[2] == player && b[4] == player && b[6] == player)) {

                System.out.println();
                System.out.println("Player " + player + " WINS!");
                break;
            }

            if (player == 'X')
                player = 'O';
            else
                player = 'X';
        }

        sc.close();
    }
}
