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

    public int getRow(@NotNull String position) {
        return 8 - Character.getNumericValue(position.charAt(1));
    }

    public int getColumn(@NotNull String position) {
        return position.charAt(0) - 'a';
    }

    public String positionAt(int row, int col) {
        return "" + (char) ('a' + col) + (8 - row);
    }

    public void removePieceAt(int row, int col) {
        grid[row][col] = null;
    }

    /**
     * Returns true if all squares strictly between (r1,c1) and (r2,c2) are empty.
     * Assumes the two squares lie on the same rank, file, or diagonal.
     */
    public boolean isPathClear(int r1, int c1, int r2, int c2) {
        int dr = Integer.compare(r2, r1);
        int dc = Integer.compare(c2, c1);
        if (dr == 0 && dc == 0) {
            return true;
        }
        int r = r1 + dr;
        int c = c1 + dc;
        while (r != r2 || c != c2) {
            if (grid[r][c] != null) {
                return false;
            }
            r += dr;
            c += dc;
        }
        return true;
    }

    /**
     * Returns true if the square (row, col) is attacked by any piece owned by bySide.
     */
    public boolean isSquareAttacked(int row, int col, Player.PlayerSide bySide) {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece piece = grid[r][c];
                if (piece == null || piece.getOwnedBy().getPlayerSide() != bySide) {
                    continue;
                }
                if (pieceAttacks(piece, r, c, row, col)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean pieceAttacks(Piece piece, int pr, int pc, int row, int col) {
        int dr = row - pr;
        int dc = col - pc;
        Player.PlayerSide side = piece.getOwnedBy().getPlayerSide();

        if (piece instanceof Pawn) {
            int direction = side == Player.PlayerSide.WHITE ? -1 : 1;
            return dr == direction && Math.abs(dc) == 1;
        }
        if (piece instanceof Knight) {
            return (Math.abs(dr) == 1 && Math.abs(dc) == 2)
                    || (Math.abs(dr) == 2 && Math.abs(dc) == 1);
        }
        if (piece instanceof King) {
            return Math.max(Math.abs(dr), Math.abs(dc)) == 1;
        }
        if (piece instanceof Rook) {
            return (dr == 0 || dc == 0) && isPathClear(pr, pc, row, col);
        }
        if (piece instanceof Bishop) {
            return Math.abs(dr) == Math.abs(dc) && Math.abs(dr) > 0 && isPathClear(pr, pc, row, col);
        }
        if (piece instanceof Queen) {
            return ((dr == 0 || dc == 0) || (Math.abs(dr) == Math.abs(dc) && Math.abs(dr) > 0))
                    && isPathClear(pr, pc, row, col);
        }
        return false;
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
