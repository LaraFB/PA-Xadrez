package pt.isec.pa.chess.ui.Panes;

import javafx.geometry.Insets;
import javafx.scene.layout.Pane;
import pt.isec.pa.chess.model.ChessGameManager;
import pt.isec.pa.chess.ui.Panes.outros.BoardJFX;

public class CenterPane extends Pane {
    ChessGameManager data;
    BoardJFX board;

    public BoardJFX getBoard() {
        return board;
    }

    public CenterPane(ChessGameManager data) {
        this.data = data;

        createViews();
        registerHandlers();
        update();
    }
    private void createViews() {
        this.setPadding(new Insets(16));
        board = new BoardJFX(data);
        this.getChildren().add(board);
    }

    private void registerHandlers() {
        widthProperty().addListener((_, _, _) -> {
            board.setSize(getWidth(), getHeight());
            board.update();
        });

        heightProperty().addListener((_, _, _) -> {
            board.setSize(getWidth(), getHeight());
            board.update();
        });
    }

    private void update() {
    }
}
