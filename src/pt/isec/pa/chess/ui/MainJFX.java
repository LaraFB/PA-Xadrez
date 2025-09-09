package pt.isec.pa.chess.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;

import javafx.scene.paint.Color;
import javafx.stage.Stage;
import pt.isec.pa.chess.model.ChessGameManager;
import pt.isec.pa.chess.model.ModelLog;
import pt.isec.pa.chess.ui.Panes.ListPane;
import pt.isec.pa.chess.ui.Panes.RootPane;
import pt.isec.pa.chess.ui.res.ImageManager;

public class MainJFX extends Application {
    ChessGameManager modelo;
    ModelLog modelLog;

    @Override
    public void init() throws Exception {
        super.init();
        modelo = new ChessGameManager();
        modelLog = ModelLog.getInstance();
    }

    @Override
    public void start(Stage stage){
        createStage(stage);
        createListStage(stage.getX()+stage.getWidth(),stage.getY());
       /* Stage stage1 = new Stage();
        createStage(stage1);
        stage.setOnCloseRequest(windowEvent -> {
            stage1.close();
        });
        stage1.setOnCloseRequest(windowEvent -> {
            stage.close();
        });*/
    }
    private void createStage(Stage stage) {
        RootPane root = new RootPane(modelo);
        Scene scene = new Scene(root,900,700, Color.LIGHTGRAY);
        stage.setScene(scene);
        stage.setTitle("PA Chess Game");
        Image logo = ImageManager.getImage("logo.png");
        stage.getIcons().add(logo);
        stage.setResizable(true);
        stage.show();
    }
    private void createListStage(double x, double y) {
        Stage stage = new Stage();
        ListPane listPane = new ListPane(modelLog);
        Scene scene = new Scene(listPane,300,400);
        stage.setScene(scene);
        stage.setTitle("Log List");
        Image logo = ImageManager.getImage("logo.png");
        stage.getIcons().add(logo);
        stage.setX(x);
        stage.setY(y);
        stage.show();
    }
}
