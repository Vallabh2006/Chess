package src.core.pieces;

import org.jetbrains.annotations.NotNull;
import src.core.Move;
import src.core.MoveContext;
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
    public boolean isValidMove(@NotNull Move movement, @NotNull MoveContext moveContext) {
        int fromRow = getRow();
        int fromCol = getCol();
        int toRow = moveContext.getBoard().getRow(movement.getNewPos());
        int toCol = moveContext.getBoard().getColumn(movement.getNewPos());

        int dr = Math.abs(toRow - fromRow);
        int dc = Math.abs(toCol - fromCol);

        boolean isLMove = (dr == 1 && dc == 2) || (dr == 2 && dc == 1);
        if (!isLMove) {
            return false;
        }

        return !moveContext.isOccupiedByOwn(toRow, toCol, getOwnedBy().getPlayerSide());
    }
}
