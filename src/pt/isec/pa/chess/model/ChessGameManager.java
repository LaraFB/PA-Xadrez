package pt.isec.pa.chess.model;

import pt.isec.pa.chess.model.Memento.CareTaker;
import pt.isec.pa.chess.model.data.*;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import java.util.List;

/**
 * ChessGameManager is responsible for managing the chess game logic and state.
 *
 * @author group-16
 * @version 1.0.0
 *
 * @see ChessGameManager
 */

public class ChessGameManager {
    /**
     * A Group of constants representing property names for property change events.
     */
    public static final String PROP_PIECE_MOVED = "pieceMoved";
    public static final String PROP_GAME_OVER = "gameOver";
    public static final String PROP_GAME_STARTED = "gameStarted";
    public static final String PROP_SQUARE_SELECTED = "squareSelected";
    /**
     * ChessGame instance that holds the current state of the chess game.
     */
    private ChessGame game;
    /**
     * PropertyChangeSupport object to manage property change listeners.
     */
    private PropertyChangeSupport pcs;
    /**
     * CareTaker instance to manage the Memento pattern for undo/redo functionality.
     */
    private final CareTaker careTaker;

    /**
     * Constructs a new ChessGameManager with a default ChessGame instance.
     * Initializes the PropertyChangeSupport and CareTaker for managing game state and undo/redo functionality.
     */
    public ChessGameManager() {
        game = new ChessGame();
        pcs = new PropertyChangeSupport(this);
        careTaker = new CareTaker(game);
    }

    /*
    * Adds a PropertyChangeListener to this ChessGameManager.
    */
    public void addPropertyChangeListener(String property, PropertyChangeListener listener) {
        pcs.addPropertyChangeListener(property, listener);
    }

    /**
     * Returns the current ChessGame instance.
     *
     * @return The current ChessGame instance
     */
    public int getBoardSize() {
        return game.getBoardSize();
    }
    /**
    * Returns the current ChessGame instance.
    *
    * @return The turn of the player
    */
    public boolean isWhiteTurn() {
        return game.isWhiteTurn();
    }

    /**
     * Initializes the chess board for a new game.
     * Resets the CareTaker and initializes the game board.
     * Fires a property change event indicating that the game has started.
     */
    public void initializeBoard() {
        careTaker.reset();
        game.initializeBoard();
        pcs.firePropertyChange(PROP_GAME_STARTED, false, true);
    }

    /**
     * Checks if the game has started.
     *
     * @return true if the game has started, false otherwise
     */
    public boolean hasGameStarted() {
        return game.hasGameStarted();
    }
    /**
     * Checks if the game is over.
     *
     * @return true if the game has over, false otherwise
     */
    public boolean isGameOver() {
        return game.isGameOver();
    }

    /**
     * Moves a piece from one position to another.
     * Saves the current game state before making the move.
     * Fires property change events for piece movement and game over status.
     *
     * @param from The starting position of the piece
     * @param to The target position of the piece
     * @return MovePiece object containing information about the move, or null if the move is invalid
     */
    public MovePiece movePiece(String from, String to) {
        careTaker.save();
        MovePiece result = game.movePiece(from, to);
        if (result != MovePiece.FAILURE) {
            pcs.firePropertyChange(PROP_PIECE_MOVED, null, result);
            if (game.isGameOver()) {
                pcs.firePropertyChange(PROP_GAME_OVER, false, true);
            }
        }
        return result;
    }

    /**
     * Checks if the current player is in check.
     *
     * @return true if the current player is in check, false otherwise
     */
    public boolean isCheck(){
        return game.isCheck();
    }
    /**
     * Checks if the current player has captured a piece.
     *
     * @return true if a piece has been captured, false otherwise
     */
    public boolean captureCheck() {
        return game.capturedPiece();
    }
    /**
     * Returns the type of piece at the specified position on the board.
     *
     * @param col The column index of the piece
     * @param row The row index of the piece
     * @return The type of piece at the specified position.
     */
    public String getPieceAt(int col, int row) {
        int modelRow = game.getBoardSize() - row;
        int modelCol = col + 1;
        return game.getPieceTypeAt(modelCol, modelRow);
    }

    /**
     * Returns the color of the piece at the specified position on the board.
     *
     * @param col The column index of the piece
     * @param row The row index of the piece
     * @return true if the piece is white, false if it is black
     */
    public boolean getPieceColorAt(int col, int row) {
        int modelRow = game.getBoardSize() - row;
        int modelCol = col + 1;
        return game.getPieceColorAt(modelCol, modelRow);
    }
    /**
     * Checks if there is a piece at the specified position on the board.
     *
     * @param col The column index of the position
     * @param row The row index of the position
     * @return true if there is a piece at the specified position, false otherwise
     */
    public boolean isThereAPiece (int col, int row){
        int modelRow = game.getBoardSize() - row;
        int modelCol = col + 1;
        return game.isThereAPiece(modelCol, modelRow);
    }
    /**
     * Selects a square on the chess board.
     * If there is a piece at the specified position, and it belongs to the current player,
     * fires a property change event indicating that the square has been selected.
     *
     * @param col The column index of the square
     * @param row The row index of the square
     */
    public void selectSquare(int col, int row) {
        if (isThereAPiece(col, row) && getPieceColorAt(col, row) == isWhiteTurn()) {
            pcs.firePropertyChange(PROP_SQUARE_SELECTED, null, new int[]{col, row});
        }
    }
    /**
     * Returns a list of possible moves for the piece at the specified position on the board.
     *
     * @param col The column index of the piece
     * @param row The row index of the piece
     * @return A list of possible moves for the piece at the specified position
     */
    public List<String> getPossibleMovesForPieceAt(int col, int row) {
        int modelRow = game.getBoardSize() - row;
        int modelCol = col + 1;
        return game.getPossibleMovesForPieceAt(modelCol, modelRow);
    }
    /**
     * Imports a chess game from a file.
     * Resets the CareTaker and imports the game state from the specified file.
     * Fires a property change event indicating that the game has started.
     *
     * @param file The file path from which to import the game
     */
    public void importGame(String file) {
        careTaker.reset();
        game.importGame(file);
        pcs.firePropertyChange(PROP_GAME_STARTED, false, true);
    }

    /**
     * Exports the current chess game state to a file.
     * Resets the CareTaker and exports the game state to the specified file.
     *
     * @param file The file path to which to export the game
     */
    public void exportGame(String file) {
        careTaker.reset();
        game.exportGame(file);
    }

    /**
     * Serializes the current chess game state to a file.
     * Uses the ChessGameSerialization utility to save the game state.
     *
     * @param file The file path to which to serialize the game
     */
    public void serializeGame(String file) {
        ChessGameSerialization.serializeChessGame(game, file);
    }

    /**
     * Deserializes a chess game from a file.
     * Loads the game state from the specified file and updates the current game instance.
     * Fires a property change event indicating that the game has started.
     *
     * @param file The file path from which to deserialize the game
     */
    public void deserializeGame(String file) {
        game = ChessGameSerialization.deserializeChessGame(file);
        pcs.firePropertyChange(PROP_GAME_STARTED, false, true);
    }

    /**
     * Sets the names of the players for the chess game.
     * Updates the player names in the game instance.
     *
     * @param playerNames An array containing the names of the players
     * @return true if the player names were set successfully, false otherwise
     */
    public boolean setPlayerNames(String[] playerNames) {
        return game.setPlayerNames(playerNames);
    }
    /**
     * Returns the names of the players in the chess game.
     *
     * @return An array containing the names of the players
     */
    public String getWhitePlayer() {return game.getWhitePlayer();}
    /**
     * Returns the names of the players in the chess game.
     *
     * @return An array containing the names of the players
     */
    public String getBlackPlayer() {return game.getBlackPlayer();}
    /**
     * Returns the current chess game instance.
     */
    public void cleanBoard(){game.cleanBoard();}

    /**
     * Handles the promotion of a pawn to a different piece type.
     */
    public void promotion(String pos, PieceType pieceType) {
        game.promotion(pos,pieceType);
        pcs.firePropertyChange(PROP_PIECE_MOVED, null, null);
        if( game.isGameOver() ) {
            pcs.firePropertyChange(PROP_GAME_OVER, false, true);
        }
    }

    /**
     * Checks if the game is in learning mode.
     *
     * @return true if the game is in learning mode, false otherwise
     */
    public boolean isLearningMode() {
        return game.isLearningMode();
    }

    /**
     * Sets the learning mode for the chess game.
     * If learning mode is enabled, the game will provide hints and guidance for players.
     *
     * @param learningMode true to enable learning mode, false to disable it
     */
    public void setLearningMode(boolean learningMode) {
        game.setLearningMode(learningMode);
    }

    /**
     * Returns the CareTaker instance for managing undo/redo functionality.
     */
    public void undo()
    {
        careTaker.undo();
        pcs.firePropertyChange(PROP_PIECE_MOVED, null, null);
    }

    /**
     * Redoes the last undone action in the chess game.
     * This method restores the game state to the state before the last undo operation.
     */
    public void redo()
    {
        careTaker.redo();
        pcs.firePropertyChange(PROP_PIECE_MOVED, null, null);
    }

    public boolean hasUndo() { return careTaker.hasUndo();}
    public boolean hasRedo() { return careTaker.hasRedo();}

    public void resetUndoRedo() { careTaker.reset();}
}
