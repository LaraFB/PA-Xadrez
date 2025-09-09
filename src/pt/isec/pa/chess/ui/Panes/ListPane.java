package pt.isec.pa.chess.ui.Panes;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import pt.isec.pa.chess.model.ModelLog;

public class ListPane extends VBox {
    ListView<String> listView;
    Button btnClear;
    ModelLog log;

    public ListPane(ModelLog log) {
        this.log = log;
        createViews();
        registerHandlers();
        update();
    }

    private void createViews() {
        listView = new ListView<>();
        listView.setStyle("-fx-focus-color: transparent;-fx-faint-focus-color: transparent;-fx-border-color: transparent; -fx-background-insets: 0;");
        btnClear = new Button("Clear Logs");
        btnClear.setStyle("-fx-background-color: lightblue; -fx-text-fill: black;");

        this.setStyle("-fx-background-color: white; ");
        this.setSpacing(10);
        this.setPadding(new Insets(0, 0, 10, 0));
        this.setAlignment(Pos.CENTER);
        this.getChildren().addAll(listView, btnClear);
    }

    private void registerHandlers() {
        log.addPropertyChangeListener(ModelLog.PROP_LOG, _ -> update());
        btnClear.setOnAction(_ -> ModelLog.getInstance().clearLogs());
    }

    private void update() {
        listView.getItems().clear();
        listView.getItems().addAll(log.getLogs());
    }
}
