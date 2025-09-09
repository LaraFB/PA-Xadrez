package pt.isec.pa.chess.model.data.pieces;

import pt.isec.pa.chess.model.data.Board;
import pt.isec.pa.chess.model.data.Piece;
import pt.isec.pa.chess.model.data.PieceType;
import java.util.ArrayList;
import java.util.List;

public class Pawn extends Piece{
    private boolean hasMoved = false;
    private boolean enpassant = false;

    public Pawn(boolean isWhite, int x, int y,Board board) {
        super(isWhite, x, y, "p", board);
    }
    public Pawn(String text, Board board) {
        super(text, board);
    }

    private void addArray(List<String> moves, int x, int y) {
//        Board tempBoard = getBoard().clone();
//        tempBoard.movePiece(this, x, y);
//        if (!tempBoard.isKingInCheck(this.isWhite()))
        moves.add((char) (x + 96) + String.valueOf(y));
    }
    @Override
    public PieceType getType() {
        return PieceType.PAWN;
    }
    @Override
    public List<String> possiblemoves() {
        List<String> moves = new ArrayList<>();
        int direction = isWhite() ? 1 : -1;
        int newX = getX();
        int newY = getY() + direction;

        if (getBoard().inBoard(newX, newY) && getBoard().getPiece(newX, newY) == null) {
            addArray(moves,newX,newY);

            //não moveu ⇾ pode 2 casas
            if (!hasMoved) {
                newY = newY + direction; //add + 1
                if (getBoard().inBoard(newX, newY) && getBoard().getPiece(newX, newY) == null)
                    addArray(moves,newX,newY);
            }
        }

        // Capturar
        int[][] captureDirections = {{-1, direction}, {1, direction}};
        for (int[] d : captureDirections) {
            newX = getX() + d[0];
            newY = getY() + d[1];
            Piece piece = getBoard().getPiece(newX, newY);

            if (getBoard().inBoard(newX, newY))
                if (piece != null && piece.isWhite() != this.isWhite())
                    addArray(moves,newX,newY);
        }
        //en passant
        if (enpassant) {
            int movement = isWhite() ? 1 : -1;
            int[][] enPassant = {{-1, 0}, {1, 0}};

            for (int[] a : enPassant) {
                int x =  getX() + a[0];
                if (!getBoard().inBoard(x, getY()))
                    continue;

                if (getBoard().getPiece(x, getY()) instanceof Pawn adjacent)
                    if (adjacent.isWhite() != this.isWhite() && adjacent.getEnpassant())
                        if (getBoard().getPiece(x, getY() + movement) == null)
                            addArray(moves, x, getY() + movement);
            }
        }
        return moves;
    }
    public void setEnpassant(boolean enPassant) {
        this.enpassant = enPassant;
    }
    public boolean getEnpassant() {
        return enpassant;
    }
    @Override
    public void setHasMoved() {
        this.hasMoved = true;
    }
    @Override
    public boolean getHasMoved() {
        return hasMoved;
    }
}
