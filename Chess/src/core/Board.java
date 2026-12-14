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

    public char getPieceAt(String position) {
        int row = getRow(position);
        int col = getColumn(position);

        return grid[row][col];
    }

    public void movePiece(@NotNull String oldPosition, @NotNull String newPosition) {
        int oldRow = getRow(oldPosition);
        int oldCol = getColumn(oldPosition);

        int newRow = getRow(newPosition);
        int newCol = getColumn(newPosition);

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
