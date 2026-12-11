package src;

import org.jetbrains.annotations.NotNull;
import src.core.Board;

import java.util.Scanner;

public class Chess {
    public static void main(String[] args) {
        Board board = new Board();
        Scanner sc = new Scanner(System.in);

        printBoard(board);

        while (true) {
            System.out.println("Enter a move (format <piece><oldpos><newpos> eg: Ng1f3):");
            String move = sc.nextLine();

            if (move == null || move.isBlank()|| move.equalsIgnoreCase("quit"))
                break;

            board.processMovement(move);
            System.out.println("You entered: " + move);

            printBoard(board);
        }

        sc.close();
    }

    private static void printBoard(@NotNull Board board) {
        String clearSequence = "\033[H\033[2J"; // clears the terminal
        System.out.print(clearSequence);
        System.out.flush();

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                System.out.print(board.getGrid()[i][j] + "  ");
            }
            System.out.println();
        }
    }
}