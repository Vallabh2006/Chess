package src.core.pieces;

import org.jetbrains.annotations.NotNull;
import src.core.Move;
import src.core.MoveContext;
import src.core.Player;

public class Queen extends Piece {

    public Queen(int row, int col, Player ownedBy) {
        super(row, col, ownedBy);
    }

    @Override
    public char getSymbol() {
        return getOwnedBy().getPlayerSide() == Player.PlayerSide.WHITE ? 'Q' : 'q';
    }

    @Override
    public boolean isValidMove(@NotNull Move movement, @NotNull MoveContext moveContext) {
        int fromRow = getRow();
        int fromCol = getCol();
        int toRow = moveContext.getBoard().getRow(movement.getNewPos());
        int toCol = moveContext.getBoard().getColumn(movement.getNewPos());

        int dr = toRow - fromRow;
        int dc = toCol - fromCol;

        boolean straight = (dr == 0 || dc == 0) && !(dr == 0 && dc == 0);
        boolean diagonal = Math.abs(dr) == Math.abs(dc) && dr != 0;

        if (!straight && !diagonal) {
            return false;
        }

        if (!moveContext.getBoard().isPathClear(fromRow, fromCol, toRow, toCol)) {
            return false;
        }

        return !moveContext.isOccupiedByOwn(toRow, toCol, getOwnedBy().getPlayerSide());
    }
}
