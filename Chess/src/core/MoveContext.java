package src.core;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import src.core.pieces.Piece;

@Getter
@RequiredArgsConstructor
public class MoveContext {

    private final Board board;
    private final Move lastMove;
    private final Player.PlayerSide turn;
    private final String enPassantTarget;

    public boolean isOccupiedByEnemy(int row, int col, Player.PlayerSide side) {
        Piece piece = board.getGrid()[row][col];
        return piece != null && piece.getOwnedBy().getPlayerSide() != side;
    }

    public boolean isOccupiedByOwn(int row, int col, Player.PlayerSide side) {
        Piece piece = board.getGrid()[row][col];
        return piece != null && piece.getOwnedBy().getPlayerSide() == side;
    }

    public Piece pieceAt(int row, int col) {
        return board.getGrid()[row][col];
    }
}
