package pt.isec.pa.chess.model.data.pieces;

import pt.isec.pa.chess.model.data.Board;
import pt.isec.pa.chess.model.data.Piece;
import pt.isec.pa.chess.model.data.PieceType;

public class Bishop extends Piece {
    public Bishop(boolean isWhite, int x, int y, Board board) {
        super(isWhite, x, y, "b", board);
        int [] [] directions = {{-1, -1}, {-1, 1}, {1, -1}, {1, 1}}; // Baixo Esquerda, Baixo Direita, Cima Esquerda, Cima Direita
        setDirections(directions);
        setNumMoves(7);
    }

    public Bishop(String text, Board board)
    {
        super(text, board);
        int [] [] directions = {{-1, -1}, {-1, 1}, {1, -1}, {1, 1}}; // Baixo Esquerda, Baixo Direita, Cima Esquerda, Cima Direita
        setDirections(directions);
        setNumMoves(7);
    }

    @Override
    public PieceType getType() {
        return PieceType.BISHOP;
    }
}
