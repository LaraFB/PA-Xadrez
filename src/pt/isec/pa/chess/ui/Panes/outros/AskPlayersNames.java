package pt.isec.pa.chess.ui.Panes.outros;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import pt.isec.pa.chess.model.ChessGameManager;
import pt.isec.pa.chess.ui.res.ImageManager;

public class AskPlayersNames extends Stage {
    ChessGameManager data;
    Label lbError;
    TextField []tfJogador = new TextField[2];
    Button btnConfirm, btnCancel;

    public AskPlayersNames(ChessGameManager data) {
        this.data=data;

        createViews();
        registerHandlers();
        update();
    }

    private void createViews() {
        this.setTitle("PA Chess Game");
        VBox fieldsBox = new VBox(10);
        for(int i=0; i<2; i++) {
            tfJogador[i] = new TextField();
            tfJogador[i].setPrefWidth(200);
            Label lb = new Label("Jogador " + (i+1) + ":");
            lb.setStyle("-fx-font-weight: bold;-fx-min-width: 100px;");
            HBox field = new HBox(10, lb, tfJogador[i]);
            field.setAlignment(Pos.BASELINE_LEFT);
            fieldsBox.getChildren().add(field);
        }
        fieldsBox.setSpacing(10);

        btnConfirm = new Button("Confirm");
        btnConfirm.setStyle("-fx-background-color: #90EE90; -fx-font-weight: bold; -fx-pref-height: 40; -fx-pref-width: 100;");
        btnCancel  = new Button("Cancel");
        btnCancel.setStyle("-fx-background-color: #e14141; -fx-text-fill: white; -fx-font-weight: bold; -fx-pref-height: 40; -fx-pref-width: 100;");

        HBox hbbtns = new HBox(20,btnConfirm, btnCancel);
        hbbtns.setPadding(new Insets(10));
        hbbtns.setAlignment(Pos.CENTER);

        lbError = new Label("Nomes inválidos!");
        lbError.setStyle("-fx-text-fill: red;");
        lbError.setVisible(false);

        VBox root = new VBox(10,fieldsBox,hbbtns, lbError);
        root.setStyle("-fx-background-color: rgba(255,255,255,0.98);");
        root.setPadding(new Insets(24));
        this.getIcons().add(ImageManager.getImage("logo.png"));
        this.setScene(new Scene(root,300,200));
        this.setResizable(false);
    }

    private void registerHandlers() {
        btnCancel.setOnAction(_ -> this.close());
        btnConfirm.setOnAction(_ -> {
            String[] names = { tfJogador[0].getText(), tfJogador[1].getText()};
            if(data.setPlayerNames(names)) {
                lbError.setVisible(false);
                this.close();
            }
            else
                lbError.setVisible(true);
        });
    }

    private void update() {
    }
}
