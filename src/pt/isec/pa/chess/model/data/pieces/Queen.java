package pt.isec.pa.chess.model.data.pieces;

import pt.isec.pa.chess.model.data.Board;
import pt.isec.pa.chess.model.data.Piece;
import pt.isec.pa.chess.model.data.PieceType;

public class Queen extends Piece {
    public Queen(boolean isWhite, int x, int y, Board board) {
        super(isWhite, x, y, "q", board);
        int [] [] directions = {{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}}; // Baixo Esquerda, Baixo, Baixo Direita, Esquerda, Direita, Cima Esquerda, Cima, Cima Direita
        setDirections(directions);
        setNumMoves(7);
    }
    public Queen(String text, Board board)
    {
        super(text, board);
        int [] [] directions = {{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}}; // Baixo Esquerda, Baixo, Baixo Direita, Esquerda, Direita, Cima Esquerda, Cima, Cima Direita
        setDirections(directions);
        setNumMoves(7);
    }
    @Override
    public PieceType getType() {
        return PieceType.QUEEN;
    }
}
