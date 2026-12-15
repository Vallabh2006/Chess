package src.core.pieces;

import org.jetbrains.annotations.NotNull;
import src.core.Move;
import src.core.Player;

public class Knight extends Piece {

    public Knight(int row, int col, Player ownedBy) {
        super(row, col, ownedBy);
    }

    @Override
    public char getSymbol() {
        return getOwnedBy().getPlayerSide() == Player.PlayerSide.WHITE ? 'N' : 'n';
    }

    @Override
    public boolean isValidMove(@NotNull Move movement) {
        return false;
    }
}
