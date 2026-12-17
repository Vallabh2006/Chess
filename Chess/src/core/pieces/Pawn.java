package src.core.pieces;

import org.jetbrains.annotations.NotNull;
import src.core.Move;
import src.core.MoveContext;
import src.core.Player;

public class Pawn extends Piece {

    public Pawn(int row, int col, Player ownedBy) {
        super(row, col, ownedBy);
    }

    @Override
    public char getSymbol() {
        return getOwnedBy().getPlayerSide() == Player.PlayerSide.WHITE ? 'P' : 'p';
    }

    @Override
    public boolean isValidMove(@NotNull Move movement, @NotNull MoveContext moveContext) {
        int fromRow = getRow();
        int fromCol = getCol();
        int toRow = moveContext.getBoard().getRow(movement.getNewPos());
        int toCol = moveContext.getBoard().getColumn(movement.getNewPos());

        Player.PlayerSide side = getOwnedBy().getPlayerSide();
        int direction = side == Player.PlayerSide.WHITE ? -1 : 1;
        int startRow = side == Player.PlayerSide.WHITE ? 6 : 1;

        int dr = toRow - fromRow;
        int dc = toCol - fromCol;
        boolean destinationEmpty = moveContext.pieceAt(toRow, toCol) == null;

        // Quiet move straight forward.
        if (dc == 0 && destinationEmpty) {
            if (dr == direction) {
                return true;
            }
            // Two-step from starting rank.
            if (dr == 2 * direction && fromRow == startRow) {
                int midRow = fromRow + direction;
                return moveContext.pieceAt(midRow, fromCol) == null;
            }
            return false;
        }

        // Diagonal: normal capture or en passant.
        if (Math.abs(dc) == 1 && dr == direction) {
            Piece destination = moveContext.pieceAt(toRow, toCol);
            if (destination != null && destination.getOwnedBy().getPlayerSide() != side) {
                return true; // normal capture
            }
            // En passant: destination empty and the square beside us holds the
            // enemy pawn that just made a double-step.
            if (destinationEmpty) {
                String beside = moveContext.getBoard().positionAt(fromRow, toCol);
                return beside.equals(moveContext.getEnPassantTarget());
            }
        }

        return false;
    }
}
