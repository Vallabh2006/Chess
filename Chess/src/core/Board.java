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

       char piece = movement.toCharArray()[0];
       String oldPosition = movement.substring(1, 3);
       String newPosition = movement.substring(3, 5);

       boolean pieceFound = false;
       boolean oldPosCorrect = false;
       int oldIpos = 0;
       int oldJpos = 0;

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (grid[i][j] == piece) {
                    pieceFound = true;

                    oldJpos = oldPosition.charAt(0) - 'a';

                    oldIpos = 8 - Character.getNumericValue(oldPosition.toCharArray()[1]);

                    if (i == oldIpos && j == oldJpos)
                        oldPosCorrect = true;
                }
            }
        }

        if (!pieceFound)
            throw new IllegalArgumentException("Please enter the correct piece that exists on the board!");
        if (!oldPosCorrect) {
            throw new IllegalArgumentException("No existing piece found at this square!");
        }

        grid[oldIpos][oldJpos] = '.';

        int newIpos = 8 - Character.getNumericValue(newPosition.toCharArray()[1]);
        int newJpos = newPosition.charAt(0) - 'a';
        grid[newIpos][newJpos] = piece;
    }

}
