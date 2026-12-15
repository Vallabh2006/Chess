package src.core;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.jetbrains.annotations.NotNull;
import src.core.pieces.*;

@Getter
@ToString
@EqualsAndHashCode
public class Board {

    private final Piece[][] grid = new Piece[8][8];

    public Board() {
        buildPieces();
    }

    public Piece getPieceAt(String position) {
        int row = getRow(position);
        int col = getColumn(position);

        return grid[row][col];
    }

    public void movePiece(@NotNull String oldPosition, @NotNull String newPosition) {
        int oldRow = getRow(oldPosition);
        int oldCol = getColumn(oldPosition);

        int newRow = getRow(newPosition);
        int newCol = getColumn(newPosition);

        Piece piece = grid[oldRow][oldCol];
        if (piece == null) {
            throw new IllegalArgumentException("No piece at " + oldPosition);
        }

        grid[newRow][newCol] = piece;
        grid[oldRow][oldCol] = null;
        piece.setPosition(newRow, newCol);
    }

    private int getRow(@NotNull String position) {
        return 8 - Character.getNumericValue(position.charAt(1));
    }

    private int getColumn(@NotNull String position) {
        return position.charAt(0) - 'a';
    }

    private void buildPieces() {
        grid[0][0] = new Rook(0, 0, new Player(Player.PlayerSide.BLACK));
        grid[0][1] = new Knight(0, 1, new Player(Player.PlayerSide.BLACK));
        grid[0][2] = new Bishop(0, 2, new Player(Player.PlayerSide.BLACK));
        grid[0][3] = new Queen(0, 3, new Player(Player.PlayerSide.BLACK));
        grid[0][4] = new King(0, 4, new Player(Player.PlayerSide.BLACK));
        grid[0][5] = new Bishop(0, 5, new Player(Player.PlayerSide.BLACK));
        grid[0][6] = new Knight(0, 6, new Player(Player.PlayerSide.BLACK));
        grid[0][7] = new Rook(0, 7, new Player(Player.PlayerSide.BLACK));

        for (int i = 0; i < 8; i++) {
            grid[1][i] = new Pawn(1, i, new Player(Player.PlayerSide.BLACK));
        }

        grid[7][0] = new Rook(7, 0, new Player(Player.PlayerSide.WHITE));
        grid[7][1] = new Knight(7, 1, new Player(Player.PlayerSide.WHITE));
        grid[7][2] = new Bishop(7, 2, new Player(Player.PlayerSide.WHITE));
        grid[7][3] = new Queen(7, 3, new Player(Player.PlayerSide.WHITE));
        grid[7][4] = new King(7, 4, new Player(Player.PlayerSide.WHITE));
        grid[7][5] = new Bishop(7, 5, new Player(Player.PlayerSide.WHITE));
        grid[7][6] = new Knight(7, 6, new Player(Player.PlayerSide.WHITE));
        grid[7][7] = new Rook(7, 7, new Player(Player.PlayerSide.WHITE));

        for (int i = 0; i < 8; i++) {
            grid[6][i] = new Pawn(6, i, new Player(Player.PlayerSide.WHITE));
        }
    }
}
