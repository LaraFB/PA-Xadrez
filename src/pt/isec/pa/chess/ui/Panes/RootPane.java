package pt.isec.pa.chess.ui.Panes;

import javafx.application.Platform;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;
import pt.isec.pa.chess.model.ChessGameManager;
import pt.isec.pa.chess.model.ModelLog;
import pt.isec.pa.chess.ui.Panes.outros.AskPlayersNames;
import pt.isec.pa.chess.ui.Panes.outros.GameOver;
import pt.isec.pa.chess.ui.res.SoundManager;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class RootPane extends BorderPane {
    ChessGameManager modelo;
    Menu mnGame, mnMode;
    MenuItem mnNew, mnOpen,mnSave,mnQuit,mnShowMoves,mnUndo,mnRedo,mnImport,mnExport;
    CenterPane cPane;
    BottomPane bPane;
    RadioMenuItem mNormal, mnLearning;
    ToggleGroup group = new ToggleGroup();
    private boolean isThereAGame = false;

    public RootPane(ChessGameManager modelo) {
        this.modelo = modelo;

        createViews();
        registerHandlers();
        update();
    }

    private MenuBar createMenu() {
        MenuBar mb = new MenuBar();
        mnGame = new Menu("Game");
        mnNew = new MenuItem("New");
        mnOpen = new MenuItem("Open");
        mnSave = new MenuItem("Save");
        mnImport = new MenuItem("Import");
        mnExport = new MenuItem("Export");
        mnQuit = new MenuItem("Quit");
        mnGame.getItems().addAll(mnNew,mnOpen,mnSave,new SeparatorMenuItem(), mnImport,mnExport, new SeparatorMenuItem(),mnQuit);

        mnLearning = new RadioMenuItem("Learning");
        mNormal = new RadioMenuItem("Normal");

        mNormal.setToggleGroup(group);
        mnLearning.setToggleGroup(group);

        mnShowMoves = new MenuItem("Show Possible Moves");
        mnUndo = new MenuItem("Undo");
        mnRedo = new MenuItem("Redo");

        mnMode= new Menu("Mode");
        mnMode.getItems().addAll(mNormal,mnLearning,new SeparatorMenuItem(),mnShowMoves,mnUndo, mnRedo);
        mb.getMenus().addAll(mnGame,mnMode);
        return mb;
    }
    private void playGameOverSound() {
        SoundManager.stop();
        boolean winner = !modelo.isWhiteTurn();

        if (!SoundManager.isSoundOn()) return;
        List<String> soundSequence = new ArrayList<>();
        soundSequence.add("en/checkmate.mp3");
        soundSequence.add("en/game_over.mp3");
        soundSequence.add(winner ? "en/white.mp3" : "en/black.mp3");
        soundSequence.add("en/won.mp3");
        soundSequence.add(modelo.isWhiteTurn() ? "en/white.mp3" : "en/black.mp3");
        soundSequence.add("en/lost.mp3");

        SoundManager.playSoundSequence(soundSequence,0);
    }

    private void registerHandlers() {
        modelo.addPropertyChangeListener(ChessGameManager.PROP_GAME_OVER, _ -> {
            update();
            if (isThereAGame) {
                playGameOverSound ();
                GameOver gameOver = new GameOver(modelo);
                gameOver.showAndWait();
                SoundManager.stop();
            }
        });
        modelo.addPropertyChangeListener(ChessGameManager.PROP_PIECE_MOVED, _ -> update());
        modelo.addPropertyChangeListener(ChessGameManager.PROP_GAME_STARTED, _ -> update());
        FileChooser fileChooser = new FileChooser();

        mnNew.setOnAction(_ -> {
            ModelLog.getInstance().addLog("New Game.");
            AskPlayersNames names = new AskPlayersNames(modelo);
            names.showAndWait();
            ModelLog.getInstance().addLog("Cleaned Board.");
            modelo.cleanBoard();
            ModelLog.getInstance().addLog("Initialize Game.");
            modelo.initializeBoard();
            cPane.getBoard().drawBoard();
            isThereAGame = true;
        });
        mnOpen.setOnAction(_ -> {
            fileChooser.setTitle("File open...");
            fileChooser.setInitialDirectory(new File("."));
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("PA Files (*.bin)", "*.bin"),
                    new FileChooser.ExtensionFilter("All", "*.*")
            );
            File hFile = fileChooser.showOpenDialog(this.getScene().getWindow());
            if (hFile != null) {
                modelo.deserializeGame(hFile.getAbsolutePath());
                ModelLog.getInstance().addLog("O jogo foi carregado com sucesso em " + hFile.getName());
            }
            else ModelLog.getInstance().addLog("Erro a abrir o arquivo de jogo");
        });
        mnSave.setOnAction(_ -> {
            fileChooser.setTitle("File open...");
            fileChooser.setInitialDirectory(new File("."));
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("PA Files (*.bin)", "*.bin"),
                    new FileChooser.ExtensionFilter("All", "*.*")
            );
            File hFile = fileChooser.showSaveDialog(this.getScene().getWindow());
            if (hFile != null){
                modelo.serializeGame(hFile.getAbsolutePath());
                ModelLog.getInstance().addLog("O jogo foi guardado com sucesso em " + hFile.getName());
            }
            else ModelLog.getInstance().addLog("Erro a guardar o arquivo de jogo");
        });
        mnQuit.setOnAction(_ -> Platform.exit());
        mNormal.setOnAction(_ -> modelo.setLearningMode(false));
        mnLearning.setOnAction(_ -> modelo.setLearningMode(true));
        mnShowMoves.setOnAction(_ -> {
            // TODO
        });
        mnRedo.setOnAction(_ -> {
            ModelLog.getInstance().addLog("Redo.");
            modelo.redo();
        });
        mnUndo.setOnAction(_ -> {
            ModelLog.getInstance().addLog("Undo.");
            modelo.undo();
        });
        mnImport.setOnAction(_ -> {
            fileChooser.setTitle("File open...");
            fileChooser.setInitialDirectory(new File("."));
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("PA Files (*.txt)", "*.txt"),
                    new FileChooser.ExtensionFilter("All", "*.*")
            );
            File hFile = fileChooser.showOpenDialog(this.getScene().getWindow());
            if (hFile != null) {
                AskPlayersNames names = new AskPlayersNames(modelo);
                names.showAndWait();
                modelo.cleanBoard();
                modelo.importGame(hFile.getAbsolutePath());
                isThereAGame = true;
            }
            else ModelLog.getInstance().addLog("Erro a importar o arquivo de jogo");
        });
        mnExport.setOnAction(_ -> {
            fileChooser.setTitle("File open...");
            fileChooser.setInitialDirectory(new File("."));
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("PA Files (*.txt)", "*.txt"),
                    new FileChooser.ExtensionFilter("All", "*.*")
            );
            File hFile = fileChooser.showSaveDialog(this.getScene().getWindow());
            if (hFile != null)
                modelo.exportGame(hFile.getAbsolutePath());
            else ModelLog.getInstance().addLog("Erro a exportar o arquivo de jogo");
        });
        group.selectedToggleProperty().addListener((_, _, newValue) -> mnShowMoves.setDisable(newValue == mNormal));
    }

    private void createViews() {
        setStyle("-fx-background-color: white;");
        setTop(createMenu());
        setCenter(cPane = new CenterPane(modelo));
        setBottom(bPane = new BottomPane(modelo));
    }

    private void update() {
        mnUndo.setDisable(!modelo.isLearningMode() || !modelo.hasUndo());
        mnRedo.setDisable(!modelo.isLearningMode() || !modelo.hasRedo());
        mnLearning.setSelected(modelo.isLearningMode());
        mNormal.setSelected(!modelo.isLearningMode());
    }
}
