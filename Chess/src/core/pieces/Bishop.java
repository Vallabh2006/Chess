package src.core.pieces;

import org.jetbrains.annotations.NotNull;
import src.core.Move;
import src.core.MoveContext;
import src.core.Player;

public class Bishop extends Piece {

    public Bishop(int row, int col, Player ownedBy) {
        super(row, col, ownedBy);
    }

    @Override
    public char getSymbol() {
        return getOwnedBy().getPlayerSide() == Player.PlayerSide.WHITE ? 'B' : 'b';
    }

    @Override
    public boolean isValidMove(@NotNull Move movement, @NotNull MoveContext moveContext) {
        int fromRow = getRow();
        int fromCol = getCol();
        int toRow = moveContext.getBoard().getRow(movement.getNewPos());
        int toCol = moveContext.getBoard().getColumn(movement.getNewPos());

        int dr = Math.abs(toRow - fromRow);
        int dc = Math.abs(toCol - fromCol);

        if (dr == 0 || dr != dc) {
            return false;
        }

        if (!moveContext.getBoard().isPathClear(fromRow, fromCol, toRow, toCol)) {
            return false;
        }

        return !moveContext.isOccupiedByOwn(toRow, toCol, getOwnedBy().getPlayerSide());
    }
}
