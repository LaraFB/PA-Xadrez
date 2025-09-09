package pt.isec.pa.chess.model.data;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ChessGameTest {
    private ChessGame chessGame;

    @BeforeEach
    void setUp() {
        chessGame = new ChessGame();
    }

    @Test
    void testInitializeBoard() {
        chessGame.initializeBoard();
        assertTrue(chessGame.hasGameStarted());
        assertTrue(chessGame.isThereAPiece(1,1));
        assertTrue(chessGame.isThereAPiece(8,8));
    }

    @Test
    void testGetPieceTypeAt() {
        chessGame.initializeBoard();
        assertEquals("PAWN", chessGame.getPieceTypeAt(1, 2));
    }

    @Test
    void testGetPieceColorAt() {
        chessGame.initializeBoard();
        assertTrue(chessGame.getPieceColorAt(1,2));
        assertFalse(chessGame.getPieceColorAt(1,8));
    }

    @Test
    void testMovePieceValid(){
        chessGame.initializeBoard();
        assertEquals(MovePiece.SUCCESS, chessGame.movePiece("e2", "e4"));
        assertFalse(chessGame.isWhiteTurn());
    }

    @Test
    void testMovePieceInvalid() {
        chessGame.initializeBoard();
        assertEquals(MovePiece.FAILURE, chessGame.movePiece("e2", "e5"));
        assertTrue(chessGame.isWhiteTurn());
    }

    @Test
    void testExportGameAndImportGame(){
        chessGame.initializeBoard();
        chessGame.movePiece("e2", "e4");
        String filename = "test.txt";
        chessGame.exportGame(filename);

        ChessGame importedGame = new ChessGame();
        importedGame.importGame(filename);
        assertTrue(importedGame.hasGameStarted());
        assertTrue(importedGame.isThereAPiece(5, 4)); // e4
    }

    @Test
    void testGetPossibleMoves() {
        chessGame.initializeBoard();
        List<String> moves = chessGame.getPossibleMovesForPieceAt(2,1);
        assertNotNull(moves);
    }

}
