package src;

import org.jetbrains.annotations.NotNull;
import src.core.Board;
import src.core.Game;
import src.core.pieces.Piece;

import java.util.Scanner;

public class Chess {
    public static void main(String[] args) {
        Game game = new Game();
        Board board = game.getBoard();

        Scanner sc = new Scanner(System.in);

        printBoard(board);

        while (true) {
            System.out.println("Enter a move (format <piece><oldpos><newpos> eg: Ng1f3):");
            String move = sc.nextLine();

            if (move == null || move.isBlank()|| move.equalsIgnoreCase("quit"))
                break;

            game.processMove(move);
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
                Piece cell = board.getGrid()[i][j];
                System.out.print((cell == null ? '.' : cell.getSymbol()) + "  ");
            }
            System.out.println();
        }
    }
}