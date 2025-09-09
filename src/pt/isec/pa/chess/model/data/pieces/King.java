package pt.isec.pa.chess.model.data.pieces;

import pt.isec.pa.chess.model.data.Board;
import pt.isec.pa.chess.model.data.Piece;
import pt.isec.pa.chess.model.data.PieceType;

import java.util.List;

public class King extends Piece {
    private boolean hasMoved;
    private boolean castling;

    public King(boolean isWhite, int x, int y, Board board) {
        super(isWhite, x, y, "k", board);
        int [] [] directions = {{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}}; // Baixo Esquerda, Baixo, Baixo Direita, Esquerda, Direita, Cima Esquerda, Cima, Cima Direita
        setDirections(directions);
        setNumMoves(1);
        hasMoved = false;
        castling = false;
    }

    public King(String text, Board board)
    {
        super(text, board);
        int [] [] directions = {{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}}; // Baixo Esquerda, Baixo, Baixo Direita, Esquerda, Direita, Cima Esquerda, Cima, Cima Direita
        setDirections(directions);
        setNumMoves(1);
        hasMoved = text.length() != 4;
        castling = false;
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
    public void setCastling() {
        this.castling = !castling;
    }
    @Override
    public boolean getCastling() {
        return castling;
    }

    @Override
    public List<String> possiblemoves() {
        List<String> moves = super.possiblemoves();

        //Castling
        if (!hasMoved){
            int x = getX();
            int y = getY();
            Piece rookLeft = getBoard().getPiece(x - 4, y);
            Piece rookRight = getBoard().getPiece(x + 3, y);

            if (rookLeft != null && rookLeft.getType() == PieceType.ROOK && !rookLeft.getHasMoved() && getBoard().getPiece(x-3,y) == null && getBoard().getPiece(x-2,y) == null && getBoard().getPiece(x-1,y) == null) {
                moves.add((char) (x - 2 + 96) + String.valueOf(y));
            }

            if (rookRight != null && rookRight.getType() == PieceType.ROOK && !rookRight.getHasMoved() && getBoard().getPiece(x+1,y) == null && getBoard().getPiece(x+2,y) == null) {
                moves.add((char) (x + 2 + 96) + String.valueOf(y));
            }
        }
        return moves;
    }

    @Override
    public PieceType getType() {
        return PieceType.KING;
    }
    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        if (isWhite())
            str.append("K");
        else
            str.append("k");
        str.append((char) (getX()+96));
        str.append(getY());
        if (!hasMoved)
            str.append("*");

        return str.toString();
    }

}
