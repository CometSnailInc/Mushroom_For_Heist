import javafx.application.Application;
import javafx.stage.Stage;

public class MFHMain extends Application {
    @Override
    public void start(Stage primaryStage) {
        MFHStage gameStage = new MFHStage(); 
        gameStage.showStage();
    }

    public static void main(String[] args) {
        launch(args);
    }
}