package src.core.pieces;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.jetbrains.annotations.NotNull;
import src.core.Move;
import src.core.MoveContext;
import src.core.Player;

@Getter
@ToString
@EqualsAndHashCode
public abstract class Piece {

    private int row, col;
    private final Player ownedBy;

    public Piece(int row, int col, Player ownedBy) {
        this.row = row;
        this.col = col;
        this.ownedBy = ownedBy;
    }

    public void setPosition(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public abstract char getSymbol();

    public abstract boolean isValidMove(@NotNull Move movement,
                                        @NotNull MoveContext moveContext);
}
