package pt.isec.pa.chess.ui.Panes.outros;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import pt.isec.pa.chess.model.ChessGameManager;
import pt.isec.pa.chess.ui.res.ImageManager;

import static javafx.geometry.Pos.CENTER;

public class GameOver extends Stage {
    ChessGameManager data;

    Label lbWinner, lbError;
    Button btnConfirm;

    public GameOver(ChessGameManager data) {
        this.data=data;

        createViews();
        registerHandlers();
        update();
    }

    private void createViews() {
        Label lbTitle = new Label("GAME OVER");
        lbTitle.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        if (data.isWhiteTurn())
            lbWinner = new Label("Vencedor: " + data.getBlackPlayer());
        else
            lbWinner = new Label("Vencedor: " + data.getWhitePlayer());
        lbWinner.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        btnConfirm = new Button("OK");
        btnConfirm.setPrefHeight(40);
        btnConfirm.setPrefWidth(100);
        btnConfirm.setStyle("-fx-background-color: #90EE90; -fx-font-weight: bold;");
        btnConfirm.setPrefWidth(100);

        lbError = new Label();
        VBox root = new VBox(lbTitle, lbWinner, lbError, btnConfirm);
        root.setStyle("-fx-background-color: rgba(255,255,255,0.98);");
        root.setAlignment(CENTER);
        root.setSpacing(10);
        root.setPadding(new Insets(24));
        Scene scene = new Scene(root,300,200);
        this.setTitle("Game Over");
        this.getIcons().add(ImageManager.getImage("logo.png"));
        this.setScene(scene);
        this.setResizable(false);
    }

    private void registerHandlers() {
        btnConfirm.setOnAction(_ -> this.close());
    }

    private void update() {
    }
}
