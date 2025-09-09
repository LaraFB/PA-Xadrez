package pt.isec.pa.chess.model.data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Board implements Cloneable, Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private Map<String, Piece> board;
    private final int boardSize;
    public Board(int boardSize) {
        this.boardSize = boardSize;
        board = new HashMap<>();
    }

    //Add Pieces
    public void addPiece(String pos, PieceType type, boolean isWhite, int x, int y) throws IllegalArgumentException {
        if (pos == null || !inBoard(x,y))
            throw new IllegalArgumentException("Invalid position: " + pos);
        if (board.containsKey(pos))
            throw new IllegalArgumentException("Position " + pos + " is already occupied by " + board.get(pos));

        Piece piece = type.createPiece(this,isWhite,x,y);
        board.put(pos, piece);
    }
    public void addPieceFromText(String text) throws IllegalArgumentException {
        if (text == null || text.length() < 3)
            throw new IllegalArgumentException("Invalid position: " + text);

        String pos = text.substring(1,3);
        if (board.containsKey(pos))
            throw new IllegalArgumentException("Position " + pos + " is already occupied by " + board.get(pos));

        Piece piece = PieceType.createPieceFromText(text, this);
        board.put(pos, piece);
    }

    //Remove Pieces
    public void cleanBoard() {
        board.clear();
    }
    public void removePiece(String pos) {
        if (!board.containsKey(pos))
            throw new IllegalArgumentException("Position not occupied");
        board.remove(pos);
    }

    //Move Piece
    public boolean movePiece(String from, String to) {
        if (!board.containsKey(from))
            return false; //No piece at from

        Piece piece = board.get(from);
        if(piece.possiblemoves().contains(to)){
            removePiece(from);
            piece.setPosition(to.charAt(0) - 96, Integer.parseInt(to.substring(1)));
            board.put(to, piece);
            return true;
        }
        return false;
    }

    public Piece getPiece(int x, int y) {
        //retorna a peça (alternativamente pode apenas retornar se é a mesma cor)
        String pos = (char) (x + 96) + String.valueOf(y);
        return board.get(pos);

    }

    public Collection<Piece> getAllPieces() {
        return board.values();
    }

    public boolean inBoard(int x, int y) {
        return x >= 1 && x <= boardSize && y >= 1 && y <= boardSize;
    }
    public boolean isPieceAttacked(String pos) {
        Piece piece = findPiece(pos);
        if (piece == null) return false;

        for(Map.Entry<String, Piece> entry : board.entrySet()){
            if ( !entry.getValue().isWhite() == piece.isWhite() && entry.getValue().possiblemoves().contains(piece.getPosition()))
                return true;
        }
        return false;
    }
    private Piece findPiece(String pos) {
        for (Map.Entry<String, Piece> entry : board.entrySet())
            if (entry.getValue().getPosition().equals(pos))
                return entry.getValue();
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        boolean isEmpty;
        for (int y = 8; y >= 1; y--) {
            isEmpty = true;
            for (char x = 'a'; x <= 'h'; x++) {
                if (board.get(x + String.valueOf(y)) != null) {
                    sb.append((board.get(x + String.valueOf(y)))).append(",");
                    isEmpty = false;
                }
            }
            if (sb.length() <= 1)
                return sb.toString();

            sb.setLength(sb.length() - 1);
            if (y > 1 && !isEmpty) {
                sb.append(",");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
    @Override
    public Board clone() {
        try {
            Board clonedBoard = (Board) super.clone();
            clonedBoard.board = new HashMap<>();

            for (Map.Entry<String, Piece> entry : this.board.entrySet()) {
                Piece clonedPiece = entry.getValue().clone();
                clonedBoard.board.put(entry.getKey(), clonedPiece);
            }

            return clonedBoard;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
