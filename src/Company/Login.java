package Company;

import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Login {

    private final JFrame frame;
    private final int width;
    private final int height;
    private JFXPanel jfxPanel;

    public Login(int w, int h) {
        frame = new JFrame();
        width = w;
        height = h;
    }

    public void setUpLogin() {
        frame.setTitle("Ahmed Agro");

        Image iconImage = loadIconImage();
        if (iconImage != null) {
            frame.setIconImage(iconImage);
        }

        jfxPanel = new JFXPanel();
        frame.setContentPane(jfxPanel);
        frame.setSize(width, height);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        Platform.runLater(this::setUpBackgroundVideo);
    }

    private void setUpBackgroundVideo() {
        try {
            File videoFile = new File("src" + File.separator + "Company",
                    "AQN_DA0_CPtURP7mLkBeMsqAYLPX3IHv_U5XRlzHMyhpdnIf-fwUneLWEwxZSjLaZ3AFJOyKZnzf8t7Xb_U0Xtl5l0whc8nsT7bVixDDDr4MVg.mp4");

            Media media = new Media(videoFile.toURI().toString());
            MediaPlayer player = new MediaPlayer(media);
            player.setCycleCount(MediaPlayer.INDEFINITE);
            player.setAutoPlay(true);

            MediaView view = new MediaView(player);
            view.setPreserveRatio(false);

            StackPane root = new StackPane(view);
            root.setStyle("-fx-background-color: black;");

            Scene scene = new Scene(root, width, height);
            view.fitWidthProperty().bind(scene.widthProperty());
            view.fitHeightProperty().bind(scene.heightProperty());

            jfxPanel.setScene(scene);
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }

    private Image loadIconImage() {
        try {
            File iconFile = new File("src" + File.separator + "Company",
                    "IMG_7482.PNG");
            if (iconFile.exists()) {
                return new ImageIcon(iconFile.getAbsolutePath()).getImage();
            }
        } catch (Exception ignored) {
        }
        return null;
    }
}
