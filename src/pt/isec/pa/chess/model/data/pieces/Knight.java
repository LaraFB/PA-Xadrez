package pt.isec.pa.chess.model.data.pieces;

import pt.isec.pa.chess.model.data.Board;
import pt.isec.pa.chess.model.data.Piece;
import pt.isec.pa.chess.model.data.PieceType;

public class Knight extends Piece {
    public Knight(boolean isWhite, int x, int y,Board board) {
        super(isWhite, x, y, "n", board);
        int[][] directions = {{2, 1}, {2, -1}, {-2, 1}, {-2, -1}, {1, 2}, {1, -2}, {-1, 2}, {-1, -2}};
        setDirections(directions);
        setNumMoves(1);
    }
    public Knight(String text, Board board)
    {
        super(text, board);
        int[][] directions = {{2, 1}, {2, -1}, {-2, 1}, {-2, -1}, {1, 2}, {1, -2}, {-1, 2}, {-1, -2}};
        setDirections(directions);
        setNumMoves(1);
    }
    @Override
    public PieceType getType() {
        return PieceType.KNIGHT;
    }
}
