/*
 Program Name : Tic Tac Toe
 Description  :
 This program implements a simple Tic Tac Toe game using Java.
 The game is played on a 3x3 board by two players (X and O).
 Players enter row and column numbers to place their symbol.
 The board is displayed in box format after each move.
 The program checks for win and draw conditions.
*/

import java.util.Scanner;

public class tictactoe {

    static char[][] game = new char[3][3];   // game board
    static char player = 'X';                // current player

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        initialize();     // initialize board

        while (true) {

            display();    // show board
            input(sc);    // take input

            if (winner()) {
                display();
                System.out.println("Player " + player + " wins!");
                break;
            }

            if (draw()) {
                display();
                System.out.println("It's a draw!");
                break;
            }

            // change player
            player = (player == 'X') ? 'O' : 'X';
        }

        sc.close();
    }

    // fill board with empty spaces
    static void initialize() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                game[i][j] = ' ';
            }
        }
    }

    // print board in box style
    static void display() {
        System.out.println();
        System.out.println("  0   1   2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(game[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) System.out.println("  --+---+--");
        }
        System.out.println();
    }

    // take row and column from user
    static void input(Scanner sc) {
        int r, c;

        while (true) {
            System.out.print("Player " + player + " enter row and column: ");
            r = sc.nextInt();
            c = sc.nextInt();

            if (r < 0 || r > 2 || c < 0 || c > 2) {
                System.out.println("Invalid position. Try again.");
            } else if (game[r][c] != ' ') {
                System.out.println("Box already filled.");
            } else {
                game[r][c] = player;
                break;
            }
        }
    }

    // check winning conditions
    static boolean winner() {

        for (int i = 0; i < 3; i++) {
            if (game[i][0] == player && game[i][1] == player && game[i][2] == player)
                return true;

            if (game[0][i] == player && game[1][i] == player && game[2][i] == player)
                return true;
        }

        if (game[0][0] == player && game[1][1] == player && game[2][2] == player)
            return true;

        if (game[0][2] == player && game[1][1] == player && game[2][0] == player)
            return true;

        return false;
    }

    // check draw condition
    static boolean draw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (game[i][j] == ' ')
                    return false;
            }
        }
        return true;
    }
}