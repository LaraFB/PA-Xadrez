package pt.isec.pa.chess.model.data;

import pt.isec.pa.chess.model.data.pieces.*;

public enum PieceType {
    KING, QUEEN, BISHOP, KNIGHT, ROOK, PAWN;

    public Piece createPiece(Board board, boolean isWhite, int x, int y) {
        return switch (this) {
            case ROOK -> new Rook(isWhite, x, y, board);
            case KNIGHT -> new Knight(isWhite, x, y, board);
            case BISHOP -> new Bishop(isWhite, x, y, board);
            case QUEEN -> new Queen(isWhite, x, y, board);
            case KING -> new King(isWhite, x, y, board);
            case PAWN -> new Pawn(isWhite, x, y, board);
        };
    }

    public static Piece createPieceFromText(String text, Board board) {
        if (text == null || text.length() < 3)
            throw new IllegalArgumentException("Invalid piece text: " + text);

        char symbol = text.charAt(0);

        return switch (Character.toLowerCase(symbol)) {
            case 'p' -> new Pawn(text, board);
            case 'r' -> new Rook(text, board);
            case 'n' -> new Knight(text, board);
            case 'b' -> new Bishop(text, board);
            case 'q' -> new Queen(text, board);
            case 'k' -> new King(text, board);
            default -> throw new IllegalArgumentException("Unknown piece symbol: " + symbol);
        };
    }



}
