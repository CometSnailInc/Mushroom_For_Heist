import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.Scene;

public class MFHStage extends Stage {

    public MFHStage() {
        super();
        
        this.setTitle("Captain Toad: Mushroom for Heist");
        this.setWidth(800);
        this.setHeight(600);
        this.setOnCloseRequest(e -> System.exit(0));

        this.setupScene();
    }

    private void setupScene() {
        Label firstLabel = new Label("Hi! This is my first -label-. Spike says hi.");
        Scene mainScene = new Scene(firstLabel, 800, 600);
        this.setScene(mainScene);
    }

    public void showStage() {
        this.show();
    }
}
