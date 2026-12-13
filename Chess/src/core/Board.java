package src.core;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.jetbrains.annotations.NotNull;

@Getter
@ToString
@EqualsAndHashCode
public class Board {

    char @NotNull [][] grid = {
            {'r', 'n', 'b', 'q', 'k', 'b', 'n', 'r'}, // 8
            {'p', 'p', 'p', 'p', 'p', 'p', 'p', 'p'}, // 7
            {'.', '.', '.', '.', '.', '.', '.', '.'}, // 6
            {'.', '.', '.', '.', '.', '.', '.', '.'}, // 5
            {'.', '.', '.', '.', '.', '.', '.', '.'}, // 4
            {'.', '.', '.', '.', '.', '.', '.', '.'}, // 3
            {'P', 'P', 'P', 'P', 'P', 'P', 'P', 'P'}, // 2
            {'R', 'N', 'B', 'Q', 'K', 'B', 'N', 'R'}, // 1
        //    a    b    c    d    e    f    g    h
    };

    public void processMovement(@NotNull String movement) {
        // format (for now) -> <piece> <oldPosition> <newPosition>
        // eg: Ng1f3 will move knight from g1 to f3

        Move move = new Move(movement);
        char symbol = move.getSymbol();
        String oldPosition = move.getOldPos();
        String newPosition = move.getNewPos();

        int oldRow = getRow(oldPosition);
        int oldCol = getColumn(oldPosition);
        int newRow = getRow(newPosition);
        int newCol = getColumn(newPosition);

        if (grid[oldRow][oldCol] != symbol)
            throw new IllegalArgumentException("No matching piece found at this square!");

        char destination = grid[newRow][newCol];

        if (destination != '.' && Character.isUpperCase(destination) == Character.isUpperCase(symbol))
            throw new IllegalArgumentException("Cannot capture your own piece!");

        movePiece(oldRow, oldCol, newRow, newCol);
    }

    private void movePiece(int oldRow, int oldCol, int newRow, int newCol) {
        grid[newRow][newCol] = grid[oldRow][oldCol];
        grid[oldRow][oldCol] = '.';
    }

    private int getRow(@NotNull String position) {
        return 8 - Character.getNumericValue(position.charAt(1));
    }

    private int getColumn(@NotNull String position) {
        return position.charAt(0) - 'a';
    }
}
