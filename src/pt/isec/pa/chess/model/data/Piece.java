package pt.isec.pa.chess.model.data;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public abstract class Piece implements Serializable,Cloneable {
    @Serial
    private static final long serialVersionUID = 1L;
    private final boolean isWhite;
    private int y;
    private int x; //letras
    private final String symbol;
    private Board board;
    private int [] [] directions;
    private int numMoves;

    public Piece(boolean isWhite, int x, int y, String symbol,Board board) {
        this.isWhite = isWhite;
        this.x = x;
        this.y = y;
        this.symbol = isWhite ? symbol.toUpperCase() : symbol.toLowerCase();
        this.board = board;
    }
    public Piece(String text, Board board) {
        this.board = board;
        this.symbol = String.valueOf(text.charAt(0));
        this.isWhite = Character.isUpperCase(text.charAt(0));
        this.x = text.charAt(1) - 'a' + 1;
        this.y = Integer.parseInt(text.substring(2,3));
    }

    public int getY() {
        return y;
    }
    public int getX() {
        return x;
    }
    public String getPosition(){
        return (char) (getX() + 96) + "" + getY();
    }
    public abstract PieceType getType();

    public boolean isWhite() {
        return isWhite;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public void setDirections(int[][] directions) {
        this.directions = directions;
    }
    public void setNumMoves(int numMoves) {
        this.numMoves = numMoves;
    }

    public Board getBoard() {
        return board;
    }

    public List<String> possiblemoves(){
        List <String> moves = new ArrayList<>();

        for (int[] position: directions) {
            int newX = getX();
            int newY = getY();
            int moveCount = 0;

            while (moveCount < numMoves) {
                newX += position[0];
                newY += position[1];
                moveCount++;

                if (!getBoard().inBoard(newX, newY))
                    break; // Fora do tabuleiro

                Piece piece = getBoard().getPiece(newX, newY);
                if (piece != null && piece.isWhite() == this.isWhite())
                    break;

                moves.add((char)(newX + 96) + String.valueOf(newY));
                if (piece != null)
                    break; // não adiciona para além da captura
            }
        }
        return moves;
    }
    public boolean getHasMoved() { return false;}
    public void setHasMoved() {}

    public boolean getCastling() { return false;}
    public void setCastling() {}
    @Override
    public Piece clone() {
        try {
            Piece clonedPiece = (Piece) super.clone();
            if (this.directions != null) {
                clonedPiece.directions = new int[this.directions.length][this.directions[0].length];
                for (int i = 0; i < this.directions.length; i++)
                    System.arraycopy(this.directions[i], 0, clonedPiece.directions[i], 0, this.directions[i].length);

            }
            return clonedPiece;

        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
    @Override
    public String toString() {
        return symbol +(char) (x + 96) + y;
    }
}