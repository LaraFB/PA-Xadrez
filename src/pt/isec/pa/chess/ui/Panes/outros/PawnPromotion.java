package pt.isec.pa.chess.ui.Panes.outros;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import pt.isec.pa.chess.model.ChessGameManager;
import javafx.scene.layout.VBox;
import pt.isec.pa.chess.model.data.PieceType;
import pt.isec.pa.chess.ui.res.ImageManager;

public class PawnPromotion extends Stage {
    ChessGameManager data;
    String pos;
    PieceType pieceType;
    Button btnConfirm, btnCancel;

    public PawnPromotion(ChessGameManager data, String pos) {
        this.data = data;
        this.pos = pos;
        createViews();
        registerHandlers();
        update();
    }

    private void createViews() {
        btnConfirm = new Button("Confirmar");
        btnCancel = new Button("Cancelar");

        btnConfirm.setDisable(true);

        btnConfirm.setStyle("-fx-background-color: #90EE90; -fx-font-weight: bold; -fx-pref-height: 40; -fx-pref-width: 100;");
        btnCancel.setStyle("-fx-background-color: #e14141; -fx-text-fill: white; -fx-font-weight: bold; -fx-pref-height: 40; -fx-pref-width: 100;");

        Button btnQueen = new Button("Queen");
        Button btnRook = new Button("Rook");
        Button btnBishop = new Button("Bishop");
        Button btnKnight = new Button("Knight");

        btnQueen.setOnAction(_ -> {
            pieceType = PieceType.QUEEN;
            btnConfirm.setDisable(false);
        });
        btnRook.setOnAction(_ -> {
            pieceType = PieceType.ROOK;
            btnConfirm.setDisable(false);
        });
        btnBishop.setOnAction(_ -> {
            pieceType = PieceType.BISHOP;
            btnConfirm.setDisable(false);
        });
        btnKnight.setOnAction(_ -> {
            pieceType = PieceType.KNIGHT;
            btnConfirm.setDisable(false);
        });
        VBox layout = new VBox(10, btnQueen, btnRook, btnBishop, btnKnight, btnConfirm, btnCancel);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));
        Scene scene = new Scene(layout, 300, 300);
        this.setTitle("Pawn Promotion");
        this.getIcons().add(ImageManager.getImage("logo.png"));
        this.setResizable(false);
        this.setScene(scene);

    }

    private void registerHandlers() {
        btnConfirm.setOnAction(_ -> {
            data.promotion(pos, pieceType);
            this.close();
        });

        btnCancel.setOnAction(_ -> this.close());
    }

    private void update(){}

    public static void mostraJanela( ChessGameManager data, String pos) {
        PawnPromotion janela = new PawnPromotion(data, pos);
        janela.showAndWait();
    }
}
