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
        int fromRow = getRow();
        int fromCol = getCol();
        int toRow = moveContext.getBoard().getRow(movement.getNewPos());
        int toCol = moveContext.getBoard().getColumn(movement.getNewPos());

        int dr = toRow - fromRow;
        int dc = toCol - fromCol;

        Player.PlayerSide side = getOwnedBy().getPlayerSide();
        Player.PlayerSide enemy = side == Player.PlayerSide.WHITE
                ? Player.PlayerSide.BLACK : Player.PlayerSide.WHITE;

        // Normal one-square move.
        if (Math.max(Math.abs(dr), Math.abs(dc)) == 1) {
            if (moveContext.isOccupiedByOwn(toRow, toCol, side)) {
                return false;
            }
            return !moveContext.getBoard().isSquareAttacked(toRow, toCol, enemy);
        }

        // Castling: king moves exactly two squares horizontally.
        if (dr == 0 && Math.abs(dc) == 2 && !hasMoved()) {
            return isValidCastle(moveContext, fromRow, fromCol, toCol, side, enemy);
        }

        return false;
    }

    private boolean isValidCastle(MoveContext moveContext, int row, int fromCol, int toCol,
                                  Player.PlayerSide side, Player.PlayerSide enemy) {
        boolean kingside = toCol > fromCol;
        int rookCol = kingside ? 7 : 0;

        Piece rook = moveContext.pieceAt(row, rookCol);
        if (rook == null || !(rook instanceof Rook)) {
            return false;
        }
        if (!rook.getOwnedBy().getPlayerSide().equals(side)) {
            return false;
        }
        if (rook.hasMoved()) {
            return false;
        }

        int step = kingside ? 1 : -1;
        int col = fromCol + step;
        while (col != toCol) {
            if (moveContext.pieceAt(row, col) != null) {
                return false;
            }
            col += step;
        }
        // Destination square must be empty too.
        if (moveContext.pieceAt(row, toCol) != null) {
            return false;
        }

        // King must not be in check, and must not pass through or land on an attacked square.
        int passCol = fromCol + step;
        if (moveContext.getBoard().isSquareAttacked(row, fromCol, enemy)) {
            return false;
        }
        if (moveContext.getBoard().isSquareAttacked(row, passCol, enemy)) {
            return false;
        }
        if (moveContext.getBoard().isSquareAttacked(row, toCol, enemy)) {
            return false;
        }

        return true;
    }
}
