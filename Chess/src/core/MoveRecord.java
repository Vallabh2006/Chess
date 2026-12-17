package src.core;

import src.core.pieces.Piece;

public record MoveRecord (
        Piece piece,
        int fromRow,
        int fromCol,
        int toRow,
        int toCol
) {}
