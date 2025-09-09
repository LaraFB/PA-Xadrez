package pt.isec.pa.chess.ui.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import pt.isec.pa.chess.model.ChessGameManager;
import pt.isec.pa.chess.ui.res.SoundManager;

public class BottomPane extends HBox {
    ChessGameManager data;
    Label lbJogadorW, lbJogadorB;
    ToggleButton btnSound;

    public BottomPane(ChessGameManager data) {
        this.data = data;

        createViews();
        registerHandlers();
        update();
    }

    private void createViews() {
        lbJogadorW = new Label();
        lbJogadorB = new Label();
        btnSound = new ToggleButton("Sound ON");
        btnSound.setSelected(true);
        btnSound.setStyle("-fx-background-radius: 15px; -fx-background-color: lightgray; -fx-padding: 4px 12px;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        this.setPadding(new Insets(16));
        this.getChildren().addAll(btnSound, spacer, lbJogadorW,lbJogadorB);
    }

    private void registerHandlers() {
        data.addPropertyChangeListener(ChessGameManager.PROP_GAME_STARTED, _ -> update());
        data.addPropertyChangeListener(ChessGameManager.PROP_PIECE_MOVED, _ -> update());
        btnSound.setOnAction(_ -> {
            if (btnSound.isSelected()) {
                btnSound.setText("Sound ON");
                SoundManager.setSoundOnOff(true);
            } else {
                SoundManager.stop();
                btnSound.setText("Sound OFF");
                SoundManager.setSoundOnOff(false);
            }
        });
    }

    private void update() {
        if(data.getBlackPlayer() == null || data.getWhitePlayer() == null) {
            lbJogadorW.setText("Introduza os primeiros nomes dos jogadores! ");
            lbJogadorW.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");
            lbJogadorB.setText(" ");
            lbJogadorB.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");
        }
        else{
            if(!data.getBlackPlayer().isBlank() || !data.getWhitePlayer().isEmpty()) {
                lbJogadorW.setText("White : " + data.getWhitePlayer() + " ");
                lbJogadorB.setText( "      " + "Black : " + data.getBlackPlayer() + " ");
                this.setSpacing(20);
                this.setAlignment(Pos.BASELINE_RIGHT);
            }
            if(data.isWhiteTurn()) {
                lbJogadorW.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;-fx-text-fill: #00ba81;");
                lbJogadorB.setStyle("-fx-font-weight: normal; -fx-font-size: 13px;-fx-text-fill: #000000;");
            }
            else {
                lbJogadorB.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;-fx-text-fill: #00ba81;");
                lbJogadorW.setStyle("-fx-font-weight: normal; -fx-font-size: 13px;-fx-text-fill: #000000;");
            }
        }

    }
}
