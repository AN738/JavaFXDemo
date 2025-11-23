import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class MenuStatusFX extends Application {
    @Override
    public void start(Stage stage) {
        Label status = new Label("Ready");
        Menu file = new Menu("File");
        MenuItem newDoc = new MenuItem("New");
        MenuItem exit = new MenuItem("Exit");
        file.getItems().addAll(newDoc, new SeparatorMenuItem(), exit);

        Menu help = new Menu("Help");
        MenuItem about = new MenuItem("About");
        help.getItems().add(about);

        MenuBar bar = new MenuBar(file, help);

        newDoc.setOnAction(e -> status.setText("New document created."));
        about.setOnAction(e -> status.setText("CSC 222 JavaFX examples."));
        exit.setOnAction(e -> stage.close());

        BorderPane root = new BorderPane();
        root.setTop(bar);
        root.setBottom(status);

        stage.setScene(new Scene(root, 420, 240));
        stage.setTitle("Menu + Status Demo");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
