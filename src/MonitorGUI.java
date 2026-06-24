import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MonitorGUI extends Application {
    private Label memLabel = new Label("System initializing...");

    @Override
    public void start(Stage primaryStage) {
        
        VBox root = new VBox(15); 
        root.setAlignment(Pos.CENTER);
        
        root.setStyle("-fx-background-color: #2b2b2b; -fx-padding: 20;");

        
        memLabel.setStyle("-fx-text-fill: #00ff00; -fx-font-size: 18px; -fx-font-family: 'Monospaced';");
        
        root.getChildren().add(memLabel);

        Scene scene = new Scene(root, 350, 150);
        primaryStage.setScene(scene);
        primaryStage.setTitle("System Monitor Pro");
        primaryStage.show();

        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> updateStats()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void updateStats() {
        try {
            var stats = SystemStats.getMemoryInfo();
            long total = stats.get("MemTotal") / 1024;
            long free = stats.get("MemFree") / 1024;
            long used = total - free;
            double percentage = (double) used / total * 100;
            
            memLabel.setText(String.format("RAM USAGE: %.2f%%\n\nUSED: %d MB\nTOTAL: %d MB", 
                             percentage, used, total));
        } catch (Exception e) {
            memLabel.setText("Error reading system data");
        }
    }
}