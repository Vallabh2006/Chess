package src.core;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import src.core.pieces.Piece;
import src.core.pieces.King;
import src.core.pieces.Pawn;
import src.core.pieces.Rook;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Game {

    private final Board board;
    private final Player playerWhite;
    private final Player playerBlack;

    private boolean whiteTurn = true;
    private int moveCount = 0;

    private Move lastMove;
    private String enPassantTarget;
    private final List<MoveRecord> moveHistory = new ArrayList<>();

    public Game() {
        this.board = new Board();
        this.playerWhite = new Player(Player.PlayerSide.WHITE);
        this.playerBlack = new Player(Player.PlayerSide.BLACK);
    }

    public void processMove(@NotNull String movement) {
        Move move = new Move(movement);

        Piece piece = board.getPieceAt(move.getOldPos());

        if (piece == null || Character.toUpperCase(piece.getSymbol()) != Character.toUpperCase(move.getSymbol())) {
            throw new IllegalArgumentException("No matching piece found at this Square!");
        }

        Player.PlayerSide turn = whiteTurn
                ? Player.PlayerSide.WHITE : Player.PlayerSide.BLACK;
        if (piece.getOwnedBy().getPlayerSide() != turn) {
            throw new IllegalArgumentException("Not your turn!");
        }

        Piece destination = board.getPieceAt(move.getNewPos());
        if (destination != null &&
                destination.getOwnedBy().getPlayerSide() == piece.getOwnedBy().getPlayerSide()) {
            throw new IllegalArgumentException("Cannot capture your own piece");
        }

        MoveContext context = new MoveContext(board, lastMove, turn, enPassantTarget);

        if (!piece.isValidMove(move, context)) {
            throw new IllegalArgumentException("Invalid move for " + piece.getSymbol());
        }

        int fromRow = board.getRow(move.getOldPos());
        int fromCol = board.getColumn(move.getOldPos());
        int toRow = board.getRow(move.getNewPos());
        int toCol = board.getColumn(move.getNewPos());

        boolean destinationEmpty = board.getPieceAt(move.getNewPos()) == null;

        // Execute the move.
        board.movePiece(move.getOldPos(), move.getNewPos());
        piece.setHasMoved(true);

        // Castling side effect: move the rook.
        if (piece instanceof King && Math.abs(toCol - fromCol) == 2) {
            executeCastle(board, fromRow, fromCol, toCol, turn);
        }

        // En passant side effect: remove the captured pawn beside the destination.
        if (piece instanceof Pawn &&
                Math.abs(toCol - fromCol) == 1 &&
                destinationEmpty) {
            board.removePieceAt(fromRow, toCol);
        }

        // En passant target: only after a pawn double-step.
        if (piece instanceof Pawn && Math.abs(toRow - fromRow) == 2) {
            enPassantTarget = move.getNewPos();
        } else {
            enPassantTarget = null;
        }

        moveHistory.add(new MoveRecord(piece, fromRow, fromCol, toRow, toCol));
        lastMove = move;

        moveCount++;
        whiteTurn = !whiteTurn;
    }

    private void executeCastle(Board board, int row, int fromCol, int toCol,
                               Player.PlayerSide side) {
        boolean kingside = toCol > fromCol;
        int rookFromCol = kingside ? 7 : 0;
        int rookToCol = fromCol + (kingside ? 1 : -1);

        Piece rook = board.getPieceAt(board.positionAt(row, rookFromCol));
        board.movePiece(board.positionAt(row, rookFromCol), board.positionAt(row, rookToCol));
        if (rook instanceof Rook) {
            rook.setHasMoved(true);
        }
    }
}
