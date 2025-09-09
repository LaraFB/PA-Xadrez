package pt.isec.pa.chess.model.data.pieces;

import pt.isec.pa.chess.model.data.Board;
import pt.isec.pa.chess.model.data.Piece;
import pt.isec.pa.chess.model.data.PieceType;

import java.util.List;

public class Rook extends Piece {
    public boolean hasMoved;

    public Rook(boolean isWhite, int x, int y, Board board) {
        super(isWhite, x, y, "r",board);
        int[][]directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};// Cima, Baixo, Esquerda, Direita
        setDirections(directions);
        setNumMoves(7);
        hasMoved = false;
    }
    public Rook(String text, Board board) {
        super(text, board);
        int[][]directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};// Cima, Baixo, Esquerda, Direita
        setDirections(directions);
        setNumMoves(7);
        hasMoved = text.length() != 4;
    }
    @Override
    public void setHasMoved() {
        this.hasMoved = true;
    }
    @Override
    public boolean getHasMoved() {
        return hasMoved;
    }

    @Override
    public List<String> possiblemoves(){
        List<String> moves = super.possiblemoves();

        if(!hasMoved){
            int x = getX();
            int y = getY();
            if(x == 1){
                Piece king = getBoard().getPiece(3, y);
                if(king != null && king.getType() == PieceType.KING && king.getCastling()){
                    moves.add((char)(x + 3 + 96) + String.valueOf(y)); // Castling right
                }
            }else if(x == 8){
                Piece king = getBoard().getPiece(7, y);
                if(king != null && king.getType() == PieceType.KING && king.getCastling()){
                    moves.add((char)(x - 2 + 96) + String.valueOf(y)); // Castling left
                }
            }
        }

        return moves;
    }

    @Override
    public PieceType getType() {
        return PieceType.ROOK;
    }
    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        if (isWhite())
            str.append("R");
        else
            str.append("r");

        str.append((char) (getX()+96));
        str.append(getY());
        if (!hasMoved)
            str.append("*");
        return str.toString();
    }
}
