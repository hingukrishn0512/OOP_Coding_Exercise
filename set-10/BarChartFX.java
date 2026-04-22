import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.geometry.Pos;

public class BarChartFX extends Application {

    public void start(Stage stage) {

        HBox root = new HBox(20);
        root.setAlignment(Pos.BOTTOM_CENTER);

        // Data
        String[] names = {"Projects", "Quizzes", "Midterm", "Final"};
        int[] values = {20, 10, 30, 40};
        Color[] colors = {Color.RED, Color.BLUE, Color.GREEN, Color.ORANGE};

        for (int i = 0; i < values.length; i++) {
            VBox box = new VBox(5);
            box.setAlignment(Pos.BOTTOM_CENTER);

            Rectangle rect = new Rectangle(50, values[i] * 3); // scale height
            rect.setFill(colors[i]);

            Label label = new Label(names[i] + " - " + values[i] + "%");

            box.getChildren().addAll(rect, label);
            root.getChildren().add(box);
        }

        Scene scene = new Scene(root, 400, 300);
        stage.setTitle("Bar Chart");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}