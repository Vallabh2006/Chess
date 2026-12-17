package src.core.pieces;

import org.jetbrains.annotations.NotNull;
import src.core.Move;
import src.core.MoveContext;
import src.core.Player;

public class King extends Piece {

    public King(int row, int col, Player ownedBy) {
        super(row, col, ownedBy);
    }

    @Override
    public char getSymbol() {
        return getOwnedBy().getPlayerSide() == Player.PlayerSide.WHITE ? 'K' : 'k';
    }

    @Override
    public boolean isValidMove(@NotNull Move movement, @NotNull MoveContext moveContext) {
        return false;
    }
}
