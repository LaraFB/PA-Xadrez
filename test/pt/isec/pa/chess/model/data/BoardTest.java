package pt.isec.pa.chess.model.data;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {
    Board board;

    @BeforeEach
    void setUp() {
        board = new Board(8);
    }

    @Test
    void testAddPieceValid(){
        board.addPiece("e4", PieceType.PAWN, true, 5, 4);
        assertNotNull(board.getPiece(5,4));
    }

    @Test
    void testAddPieceInvalidPosition() {
        try {
            board.addPiece("i9", PieceType.PAWN, true, 9, 9);
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void testMovePieceValid() {
        board.addPiece("e4", PieceType.PAWN, true, 5, 4);
        assertTrue(board.movePiece("e4", "e5"));
    }

    @Test
    void testMovePieceInvalid() {
        board.addPiece("e4", PieceType.PAWN, true, 5, 4);
        assertFalse(board.movePiece("e4", "a4"));
    }

    @Test
    void testRemovePiece() {
        board.addPiece("e4", PieceType.PAWN, true, 5, 4);
        board.removePiece("e4");
        assertNull(board.getPiece(5, 4));
    }
}
