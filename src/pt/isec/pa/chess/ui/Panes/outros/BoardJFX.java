package pt.isec.pa.chess.ui.Panes.outros;

import javafx.geometry.VPos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import pt.isec.pa.chess.model.ChessGameManager;
import pt.isec.pa.chess.model.ModelLog;
import pt.isec.pa.chess.ui.res.ImageManager;
import javafx.scene.input.MouseEvent;
import pt.isec.pa.chess.ui.res.SoundManager;
import java.util.ArrayList;
import java.util.List;

public class BoardJFX extends Canvas {
    ChessGameManager data;
    private int selectedRow = -1, selectedCol = -1;
    private static final double MARGIN_SIZE = 25.0;

    public BoardJFX(ChessGameManager data) {
        this.data = data;

        createViews();
        registerHandlers();
        update();
    }
    private void createViews() {

    }

    private void registerHandlers() {
        data.addPropertyChangeListener(ChessGameManager.PROP_PIECE_MOVED, _ -> {
            selectedCol = -1;
            selectedRow = -1;
            update();
        });
        data.addPropertyChangeListener(ChessGameManager.PROP_SQUARE_SELECTED, evt -> {
            int[] coords = (int[]) evt.getNewValue();
            selectedCol = coords[0];
            selectedRow = coords[1];
            update();
        });
        data.addPropertyChangeListener(ChessGameManager.PROP_GAME_STARTED, _ -> update());
        this.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
            if (data.isGameOver())
                return;

            double squareSize =  Math.min(getWidth() - MARGIN_SIZE * 2, getHeight() - MARGIN_SIZE * 2) / data.getBoardSize();
            int col = (int)((event.getX() - (getWidth() - (squareSize * data.getBoardSize())) / 2) / squareSize);
            int row = (int)((event.getY() - (getHeight() - (squareSize * data.getBoardSize())) / 2) / squareSize);
            String from = positionStringFormat(selectedCol, selectedRow);

            if (col < 0 || col >= data.getBoardSize() || row < 0 || row >= data.getBoardSize())
                return;
            if(selectedCol != -1 && selectedRow != -1) {
                switch (data.movePiece(positionStringFormat(selectedCol, selectedRow), positionStringFormat(col, row))){
                    case PROMOTION -> {
                        PawnPromotion.mostraJanela(data, positionStringFormat(col, row));
                        ModelLog.getInstance().addLog("Pawn Promoted");
                    }
                    case SUCCESS ->{
                        ModelLog.getInstance().addLog("Moved piece");
                        playMoveSound(from,positionStringFormat(col, row),
                                data.getPieceAt(col, row),data.getPieceColorAt(col,row), data.captureCheck(), data.isCheck());
                        selectedCol = selectedRow = -1;
                    }
                    case FAILURE ->{
                        ModelLog.getInstance().addLog("Failed to move piece");
                        selectedCol = selectedRow = -1;
                    }
                }

            }
            else{
                if (data.getPieceAt(col, row) != null && data.getPieceColorAt(col, row) == data.isWhiteTurn()) {
                    playSelectedSound(positionStringFormat(col, row),  data.getPieceAt(col, row),data.getPieceColorAt(col,row));
                    ModelLog.getInstance().addLog("Selected piece at: " + positionStringFormat(col, row));
                } else {
                    ModelLog.getInstance().addLog("Invalid selection at: " + positionStringFormat(col, row));
                }
                data.selectSquare(col, row);
            }
        });
    }

    public void update() {
        if(data.hasGameStarted())
            drawBoard();
    }

    public void drawBoard() {
        GraphicsContext gc = this.getGraphicsContext2D();
        gc.clearRect(0, 0, getWidth(), getHeight());

        double squareSize =  Math.min(getWidth() - MARGIN_SIZE * 2, getHeight() - MARGIN_SIZE * 2) / data.getBoardSize();
        double boardOriginX = (getWidth() - (squareSize * data.getBoardSize())) / 2;
        double boardOriginY = (getHeight() - (squareSize * data.getBoardSize())) / 2;

        gc.setFont(Font.font("Sans-serif", MARGIN_SIZE * 0.6));
        gc.setFill(Color.BLACK);
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setTextBaseline(VPos.CENTER);

        for (int i = 0; i < data.getBoardSize(); i++) {
            gc.fillText(String.valueOf(data.getBoardSize() - i), boardOriginX - MARGIN_SIZE / 2, boardOriginY + i * squareSize + squareSize / 2);
            gc.fillText(String.valueOf(data.getBoardSize() - i), boardOriginX +  Math.min(getWidth() - MARGIN_SIZE * 2, getHeight() - MARGIN_SIZE * 2) + MARGIN_SIZE / 2, boardOriginY + i * squareSize + squareSize / 2);

            gc.fillText(String.valueOf((char) ('a' + i)), boardOriginX + i * squareSize + squareSize / 2, boardOriginY - MARGIN_SIZE / 2);
            gc.fillText(String.valueOf((char) ('a' + i)), boardOriginX + i * squareSize + squareSize / 2, boardOriginY +  Math.min(getWidth() - MARGIN_SIZE * 2, getHeight() - MARGIN_SIZE * 2) + MARGIN_SIZE / 2);
        }

        for (int row = 0; row < data.getBoardSize(); row++) {
            for (int col = 0; col < data.getBoardSize(); col++) {
                double x = boardOriginX + col * squareSize;
                double y = boardOriginY + row * squareSize;
                gc.setFill((row + col) % 2 == 0 ? Color.BEIGE : Color.web("#dbb485"));
                gc.fillRect(x, y, squareSize, squareSize);

                if (col == selectedCol && row == selectedRow) {
                    gc.setFill(Color.LIGHTBLUE);
                    gc.fillRect(x, y, squareSize, squareSize);
                }

                if (data.isLearningMode()) {
                    if (selectedCol != -1 && selectedRow != -1 &&
                            data.getPieceColorAt(selectedCol, selectedRow) == data.isWhiteTurn()) {
                        for (String possibleMove : data.getPossibleMovesForPieceAt(selectedCol, selectedRow)) {
                            int targetCol = possibleMove.charAt(0) - 'a';
                            int targetRow = data.getBoardSize() - Character.getNumericValue(possibleMove.charAt(1));
                            if (targetCol == col && targetRow == row) {
                                gc.setFill(Color.rgb(100, 200, 100, 0.4));

                                double centerX = boardOriginX + col * squareSize + squareSize / 2;
                                double centerY = boardOriginY + row * squareSize + squareSize / 2;
                                double radius = squareSize / 4;
                                if (data.isThereAPiece(col, row)) {
                                    gc.setStroke(Color.rgb(255, 100, 100, 0.7));
                                    gc.setLineWidth(squareSize * 0.05);
                                    gc.strokeRect(boardOriginX + col * squareSize + squareSize * 0.05,
                                            boardOriginY + row * squareSize + squareSize * 0.05,
                                            squareSize * 0.9, squareSize * 0.9);
                                } else {
                                    gc.fillOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
                                }
                                break;
                            }
                        }
                    }
                }

                var piece = data.getPieceAt(col, row);
                if (piece != null) {
                    var img = ImageManager.getImage(getImgName(data.getPieceColorAt(col, row) ? "WHITE" : "BLACK", piece));
                    if (img != null)
                        gc.drawImage(img, x, y, squareSize, squareSize);
                }
            }
        }
    }


    private String getImgName(String color, String piece) {
        String corLetra = color.equalsIgnoreCase("white") ? "W" : "B";
        return "pieces/" + piece.toLowerCase() + corLetra + ".png";
    }

    private String positionStringFormat(int col, int row) {
        int boardSize = data.getBoardSize();
        char file = (char) ('a' + col);
        int rank = boardSize - row;
        return String.valueOf(file) + rank;
    }

    public void setSize(double width, double height) {
        this.setWidth(width);
        this.setHeight(height);
    }

    private void playMoveSound(String from, String to, String type, boolean isWhite, boolean captured, boolean check) {
        SoundManager.stop();
        if (!SoundManager.isSoundOn()) return;

        List<String> soundSequence = new ArrayList<>();
        if (captured)
            soundSequence.add("en/caputre.mp3");
        soundSequence.add("en/moved.mp3");
        soundSequence.add("en/"+type.toLowerCase() +".mp3");
        soundSequence.add(isWhite ? "white.mp3" : "black.mp3");
        soundSequence.add("en/from.mp3");
        soundSequence.add("en/"+from.charAt(0) +".mp3");
        soundSequence.add("en/"+from.substring(1) +".mp3");
        soundSequence.add("en/to.mp3");
        soundSequence.add("en/"+to.charAt(0) +".mp3");
        soundSequence.add("en/"+to.substring(1) +".mp3");
        if (check)
            soundSequence.add("en/check.mp3");
        SoundManager.playSoundSequence(soundSequence,0);
    }
    private void playSelectedSound(String from, String type, boolean isWhite) {
        SoundManager.stop();
        if (!SoundManager.isSoundOn()) return;
        List<String> soundSequence = new ArrayList<>();
        soundSequence.add("en/selected.mp3");
        soundSequence.add(isWhite ? "en/white.mp3" : "en/black.mp3");
        soundSequence.add("en/"+type.toLowerCase() +".mp3");
        soundSequence.add("en/on.mp3");
        soundSequence.add("en/"+from.charAt(0) +".mp3");
        soundSequence.add("en/"+from.substring(1) +".mp3");

        SoundManager.playSoundSequence(soundSequence,0);
    }
}
