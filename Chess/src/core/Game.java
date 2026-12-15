package src.core;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import src.core.pieces.Piece;

@Getter
public class Game {

    private final Board board;
    private final Player playerWhite;
    private final Player playerBlack;

    private boolean whiteTurn = true;
    private int moveCount = 0;

    public Game() {
        this.board = new Board();
        this.playerWhite = new Player(Player.PlayerSide.WHITE);
        this.playerBlack = new Player(Player.PlayerSide.BLACK);
    }

    public void processMove(@NotNull String movement) {
        Move move = new Move(movement);

        Piece piece = board.getPieceAt(move.getOldPos());

        if (piece == null || piece.getSymbol() != move.getSymbol()) {
            throw new IllegalArgumentException("No matching piece found at this Square!");
        }

        Piece destination = board.getPieceAt(move.getNewPos());

        if (destination != null &&
                destination.getOwnedBy().getPlayerSide() == piece.getOwnedBy().getPlayerSide()) {
            throw new IllegalArgumentException("Cannot capture your own piece");
        }

        board.movePiece(move.getOldPos(), move.getNewPos());

        moveCount++;
        whiteTurn = !whiteTurn;
    }
}
