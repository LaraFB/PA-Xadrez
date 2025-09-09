package pt.isec.pa.chess.model.data;

import pt.isec.pa.chess.model.Memento.IMemento;
import pt.isec.pa.chess.model.Memento.IOriginator;
import pt.isec.pa.chess.model.data.pieces.Pawn;

import java.io.*;
import java.util.List;
import java.util.Random;

/**
 * Represents a chess game, managing the board state, player turns, Learning mode and the game status.
 *
 * @author group-16
 * @version 1.0.0
 *
 * @see ChessGame
 */

public class ChessGame implements IOriginator,Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * Represents the chess board of the game.
     */
    private Board board;
    /**
     * Indicates whether it is the white player's turn.
     */
    private boolean whiteTurn = true;
    /**
     * Array to store the player names.
     */
    private String[] playerNames = null;
    /**
     * Represents the name of the white player.
     */
    private String whitePlayer = null;
    /**
     * Represents the name of the black player.
     */
    private String blackPlayer = null;
    /**
     * A flag that indicate whether the game has started or not.
     */
    private boolean hasGameStarted = false;
    /**
     * Represents the size of the chess board.
     */
    private final int BOARD_SIZE = 8;
    /**
     * A flag that indicates whether the game is in Learning mode.
     */
    private boolean LearningMode = false;
    /**
     * A flag that indicates whether a piece has been captured during the last move.
     */
    private boolean captured = false;

    /**
     * Initializes a new ChessGame with an empty board of the default size.
     */
    public ChessGame() {
        this.board = new Board(BOARD_SIZE);
    }

    /**
     * Represents a memento that stores the state of the chess game.
     */
    private static class Memento implements IMemento
    {
         Board stateBoard;
         boolean stateTurn;
        Memento(ChessGame game)
        {
            this.stateBoard = game.board.clone();
            this.stateTurn = game.whiteTurn;
        }
    }

    /**
     * Method to get the size of the chess board.
     * @return the size of the chess board.
     */
    public int getBoardSize() {
        return BOARD_SIZE;
    }

    /**
     * Method to check if it is the white player's turn.
     * @return true if it is the white player's turn, false otherwise.
     */
    public boolean isWhiteTurn() {
        return whiteTurn;
    }

    /*
    * Sets up the chessboard with the initial positions of all pieces.
    * Initializes the game state to indicate that the game has started.
    */
    public void initializeBoard(){
        PieceType[] pieceOrder = {PieceType.ROOK, PieceType.KNIGHT, PieceType.BISHOP, PieceType.QUEEN, PieceType.KING, PieceType.BISHOP, PieceType.KNIGHT, PieceType.ROOK};
        //firstPlayer();
        for (int i = 0; i < 8; i++) {
            char col = (char) ('a' + i);
            board.addPiece(col + "1", pieceOrder[i], true, i + 1, 1);
            board.addPiece(col + "2", PieceType.PAWN, true, i + 1, 2);
            board.addPiece(col + "7", PieceType.PAWN, false, i + 1, 7);
            board.addPiece(col + "8", pieceOrder[i], false, i + 1, 8);
        }
        hasGameStarted = true;
    }
    /**
     * Method to clean the chess board, removing all pieces.
     */
    public void cleanBoard(){
        board.cleanBoard();
    }
    /**
     * Method to check if the game has started.
     * @return true if the game has started, false otherwise.
     */
    public boolean hasGameStarted() {
        return hasGameStarted;
    }

    /**
     * Method to check if the game is over.
     * The game is checking if the king is in check and there are no more legal moves,
     * or if the king is not in check but there are no more legal moves (stalemate),
     * or if there are not enough pieces left on the board to continue the game.
     * @return true if the game is over, false otherwise.
     */
    public boolean isGameOver() {
        if(isKingInCheck(isWhiteTurn()) && noMoreMoves(isWhiteTurn()))
            return true;//perdeu //System.out.println(isWhiteTurn() ? "Checkmate! Black wins!" : "Checkmate! White wins!.");

        if(!isKingInCheck(isWhiteTurn()) && noMoreMoves(isWhiteTurn()))
            return true; // empate //System.out.println("Empate! Stalemate");

        return notEnoughPieces(); //empate //System.out.println("Empate! Not enough pieces!");
    }

    /**
     * Method to check if the king is in check.
     * @return true if the king is in check, false otherwise.
     */
    public boolean isCheck(){
        return board.isPieceAttacked(findKing(board,isWhiteTurn()));
    }
    /**
    * Method to check if a piece was captured during the last move.
    * @return true if a piece was captured, false otherwise.
    */
    public boolean capturedPiece(){
        return captured;
    }

    /**
     * Moves a piece from one position to another on the board.
     * Validates the move, checks for captures, and updates the game state.
     *
     * @param from The starting position of the piece.
     * @param to The target position of the piece.
     * @return A `MovePiece` ENUM indicating the result of the move (SUCCESS, FAILURE, PROMOTION).
     */
    public MovePiece movePiece(String from, String to) {
        if (from == null || to == null) {
            System.out.println("Invalid move.");
            return MovePiece.FAILURE;
        }
        int x = from.charAt(0) - 96;
        int y = Integer.parseInt(from.substring(1));
        Piece piece = board.getPiece(x,y);
        if (piece == null)
            return MovePiece.FAILURE;
        if (!piece.possiblemoves().contains(to))
            return MovePiece.FAILURE;
        if (piece.isWhite() != whiteTurn)
            return MovePiece.FAILURE; //System.out.println("It's not your turn.");

        if(piece.possiblemoves().contains(findKing(board,!piece.isWhite())))
            return MovePiece.FAILURE;

        Board clone = board.clone();
        captured = (clone.getPiece((to.charAt(0) - 96), Integer.parseInt(to.substring(1)))) != null;
        clone.movePiece(from, to);

        if (clone.isPieceAttacked(findKing(clone,piece.isWhite())))
            return MovePiece.FAILURE;

        if(board.movePiece(from,to))
            whiteTurn = !whiteTurn;

        if (board.getPiece(to.charAt(0) - 96, Integer.parseInt(to.substring(1))) != null) {
            Piece piecce = board.getPiece(to.charAt(0) - 96, piece.isWhite() ? Integer.parseInt(to.substring(1)) - 1 : Integer.parseInt(to.substring(1)) + 1);
            if (piecce != null && piecce.getType() == PieceType.PAWN && ((Pawn) piecce).getEnpassant()){
                board.removePiece(piecce.getPosition());
                captured = true;
            }
        }

        if (piece.getType() == PieceType.KING) {
            if(!piece.getHasMoved() && (to.equals("c1") || to.equals("c8") || to.equals("g1") || to.equals("g8"))){
                piece.setCastling();

                if (piece.getX() == 3){
                    whiteTurn = !whiteTurn;
                    movePiece("a" + piece.getY(), "d" + piece.getY()); // Castling left
                }else if (piece.getX() == 7){
                    whiteTurn = !whiteTurn;
                    movePiece("h" + piece.getY(), "f" + piece.getY()); // Castling right
                }
                piece.setCastling();
            }
            piece.setHasMoved(); //hasKingMoved = true;

        }
        else if (piece.getType() == PieceType.ROOK)
            piece.setHasMoved(); //hasRookMoved = true;
        else if (piece.getType() == PieceType.PAWN)
            piece.setHasMoved();
        if (piece.getType() == PieceType.PAWN && Math.abs(from.charAt(1) - to.charAt(1)) == 2) {
           int[][] dx = {{-1}, {1}};

            for (int[] d : dx) {
                int adjX = to.charAt(0) - 96 + d[0];
                if (!board.inBoard(adjX, Integer.parseInt(to.substring(1))))
                    continue;

                Piece piecceEnPassant = board.getPiece(adjX, Integer.parseInt(to.substring(1)));
                if (piecceEnPassant != null && piecceEnPassant.getType() == PieceType.PAWN && piecceEnPassant.isWhite() != piece.isWhite()) {
                    ((Pawn) piecceEnPassant).setEnpassant(true);
                    ((Pawn) board.getPiece(to.charAt(0)-96, Integer.parseInt(to.substring(1)))).setEnpassant(true);
                }
            }
        }


        if(piece.getType() == PieceType.PAWN && (piece.isWhite() && piece.getY() == 8) || (!piece.isWhite() && piece.getY() == 1))
            return MovePiece.PROMOTION;
        
        return MovePiece.SUCCESS;
    }

    /**
     * Finds the position of the king on the board.
     * @param board the chess board to search for the king.
     * @param isWhite true if is searching for the white king, false if searching for the black king.
     * @return the position of the King or null if is not found.
     */
    private String findKing(Board board,boolean isWhite) {
        for (Piece piece : board.getAllPieces())
            if (piece.getType() == PieceType.KING && piece.isWhite() == isWhite)
                return piece.getPosition();
        return null;
    }

    /**
     * Checks if the king is in check.
     * @param isWhite true if checking the white king, false if checking the black king.
     * @return true if the king is in check, false otherwise.
     */
    private boolean isKingInCheck(boolean isWhite) {
        String kingPos = findKing(board, isWhite);
        if (kingPos == null)
            return false;
        return board.isPieceAttacked(kingPos);
    }

    /**
     * Checks if there are no more legal moves for the player.
     * @param isWhite true if checking for the white player, false if checking for the black player.
     * @return true if there are no more legal moves, false otherwise.
     */
    private boolean noMoreMoves(boolean isWhite) {
        for (Piece piece : board.getAllPieces()) {
            if (piece.isWhite() == isWhite) {
                for (String move : piece.possiblemoves()) {
                    Board cloneBoard = board.clone();
                    cloneBoard.movePiece(piece.getPosition(), move);
                    if (!cloneBoard.isPieceAttacked(findKing(cloneBoard, isWhite)))
                        return false;
                }
            }
        }
        return true; // todas as jogadas legais resultam em check
    }

    /**
     * Checks if there are not enough pieces left on the board to continue the game.
     * @return true if there are not enough pieces, false otherwise.
     */
    private boolean notEnoughPieces() {
        int whitePieces = 0;
        int blackPieces = 0;
        int whiteBishops = 0;
        int blackBishops = 0;

        // Contar peças no tabuleiro
        for (Piece piece : board.getAllPieces()) {
            if (piece != null) {
                if (piece.isWhite()) {
                    whitePieces++;
                    if (piece.getType() == PieceType.BISHOP)
                        whiteBishops++;
                } else {
                    blackPieces++;
                    if (piece.getType() == PieceType.BISHOP)
                        blackBishops++;
                }
            }
        }

        if (whitePieces == 2 && blackPieces == 2)
            return true;
        if (whitePieces == 3 && blackPieces == 2)
            return true;
        if (whitePieces == 3 && blackPieces == 3)
            return whiteBishops == 1 && blackBishops == 1;

        return false;
    }

    /**
     * Gets the type of the piece at the specified position on the board.
     * @param col the column of the piece (1-8).
     * @param row the row of the piece (1-8).
     * @return the type of the piece as String, or null if there is no piece at that position.
     */
    public String getPieceTypeAt(int col, int row) {
       Piece piece = board.getPiece(col, row);
        return (piece != null) ? piece.getType().toString() : null;
    }

    /**
     * Gets the color of the piece at the specified position on the board.
     * @param col the column of the piece (1-8).
     * @param row the row of the piece (1-8).
     * @return true if the piece is white, false if it is black.
     */
    public boolean getPieceColorAt(int col, int row) {
        return board.getPiece(col, row).isWhite();
    }

    /**
     * Checks if there is a piece at the specified position on the board.
     * @param col the column of the piece (1-8).
     * @param row the row of the piece (1-8).
     * @return true if there is a piece, false otherwise.
     */
    public boolean isThereAPiece (int col, int row){
        return board.getPiece(col, row) != null;
    }

    /**
     * Select if there is a possible piece at the specified position on the board.
     * @param col the column of the piece (1-8).
     * @param row the row of the piece (1-8).
     * @return and array with the possible moves for the piece at that position.
     */
    public List<String> getPossibleMovesForPieceAt(int col, int row) {
        Piece piece = board.getPiece(col, row);
        return (piece != null) ? piece.possiblemoves() : null;
    }

    //Ficheiros
    /**
     * Imports a chess game from a file.
     * The file should contain the current turn and the positions of all pieces.
     * @param fileName The name of the file to import the game from.
     */
    public void importGame(String fileName) {
        File file = new File(fileName);
        if (!file.exists())
            return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            StringBuilder stringJoiner = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                stringJoiner.append(line);
            }

            String[] parts = stringJoiner.toString().split(",");
            if (parts.length == 0)
                return;

            String color = parts[0].trim().toUpperCase();
            if (color.equals("WHITE"))
                whiteTurn = true;
            else if (color.equals("BLACK"))
                whiteTurn = false;
            else
                return;

            for (int i = 1; i < parts.length; i++) {
                String pieceText = parts[i].trim();
                if (!pieceText.isEmpty())
                    board.addPieceFromText(pieceText);
            }
            hasGameStarted = true;
        } catch (IOException _) {
        }
    }

    /**
     * Exports a chess game from a file
     * @param fileName the name of the file to export the game to.
     */
    public void exportGame(String fileName) {
        try {
            Writer writer = new FileWriter(fileName);
            writer.write((isWhiteTurn() ? "WHITE" : "BLACK") + ",");
            StringBuilder str = new StringBuilder();
            for (int i = 0; i < 8; i++) {
                for (int j = 0; j < 8; j++) {
                    Piece piece = board.getPiece(j + 1, i + 1);
                    if (piece != null) {
                        str.append(piece);
                        str.append(",");
                    }
                }
            }

            str.setLength(str.length() - 1);
            writer.write(str.toString());
            writer.close();
        } catch (IOException _) {
        }
    }

    //Nome Jogadores
    /**
     * Sets the names of the players.
     * The first player will be assigned as the white player and the second as the black player.
     * @param playerNames An array containing the names of the players.
     * @return true if the names were set successfully, false if any name is blank.
     */
    public boolean setPlayerNames(String[] playerNames) {
        if(playerNames[0].isBlank() || playerNames[1].isBlank())
             return false;
        this.playerNames = playerNames;
        firstPlayer();
        return true;
    }
    /**
     * Randomly assigns the first player to either white or black.
     * This method is called when the player names are set.
     */
    private void firstPlayer() {
        if (new Random().nextBoolean()) {
            whitePlayer = playerNames[0];
            blackPlayer = playerNames[1];
        } else {
            whitePlayer = playerNames[1];
            blackPlayer = playerNames[0];
        }
    }
    /**
     * Gets the name of the white player.
     * @return the name of the white player.
     */
    public String getWhitePlayer() {
        return whitePlayer;
    }
    /**
     * Gets the name of the black player.
     * @return the name of the black player.
     */
    public String getBlackPlayer() {
        return blackPlayer;
    }

    /**
     * Method that take care of the promotion of a pawn to another piece type.
     * @param pos the position of the pawn that is being promoted.
     * @param pieceType the type of piece to promote the pawn
     */
    public void promotion(String pos, PieceType pieceType) {
        Piece old = board.getPiece(pos.charAt(0) - 'a' + 1, Integer.parseInt(pos.substring(1)));
        board.removePiece(pos);
        Piece promoted = pieceType.createPiece(board, old.isWhite(), old.getX(), old.getY());
        board.addPiece(pos, promoted.getType(), old.isWhite(), old.getX(), old.getY());

        if (isKingInCheck(!old.isWhite()) && noMoreMoves(!old.isWhite())) {
            hasGameStarted = false;
        } else if (!isKingInCheck(!old.isWhite()) && noMoreMoves(!old.isWhite())) {
            hasGameStarted = false;
        }
    }

    /**
     * Checks if the game is in Learning mode.
     * @return true if the game is in Learning mode, false otherwise.
     */
    public boolean isLearningMode() {
        return LearningMode;
    }

    /**
     * Sets the Learning mode of the game.
     * @param learningMode true to enable Learning mode, false to disable it.
     */
    public void setLearningMode(boolean learningMode) {
        LearningMode = learningMode;
    }

    /**
     * Method that Override the method from the IMemento interface to save the current state of the chess game.
     * @return A memento containing the current state of the chess game.
     */
    @Override
    public IMemento save() {
        return new Memento(this);
    }

    /**
     * Method that Override the method from the IMemento interface to restore the state of the chess game from a memento.
     * @param memento The memento containing the saved state of the chess game.
     */
    @Override
    public void restore(IMemento memento) {
        if (memento instanceof Memento m) {
            this.board = m.stateBoard;
            this.whiteTurn = m.stateTurn;
        }
    }

}
