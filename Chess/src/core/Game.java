package src.core;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;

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

        char piece = board.getPieceAt(move.getOldPos());

        if (piece != move.getSymbol()) {
            throw new IllegalArgumentException("No matching piece found at this Square!");
        }

        char destination = board.getPieceAt(move.getNewPos());

        if (destination != '.' &&
                Character.isUpperCase(destination) == Character.isUpperCase(piece)) {
            throw new IllegalArgumentException("Cannot capture your own piece");
        }

        board.movePiece(move.getOldPos(), move.getNewPos());

        moveCount++;
        whiteTurn = !whiteTurn;
    }
}
