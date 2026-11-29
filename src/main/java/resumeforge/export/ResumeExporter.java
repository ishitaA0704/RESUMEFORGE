package resumeforge.export;

import javafx.embed.swing.SwingFXUtils;
import javafx.scene.Node;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.Alert;
import javafx.scene.image.WritableImage;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import javax.imageio.ImageIO;
import java.awt.Desktop;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ResumeExporter {

    public static void exportPng(Node node, Stage stage) {
        FileChooser fc = new FileChooser();
        fc.setTitle("Save Resume as PNG");
        fc.setInitialFileName("resume.png");
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("PNG Image", "*.png"));
        File file = fc.showSaveDialog(stage);
        if (file == null) return;

        try {
            SnapshotParameters params = new SnapshotParameters();
            WritableImage wi = node.snapshot(params, null);
            BufferedImage bi = SwingFXUtils.fromFXImage(wi, null);
            ImageIO.write(bi, "png", file);
            Alert ok = new Alert(Alert.AlertType.INFORMATION);
            ok.setHeaderText(null);
            ok.setContentText("Saved to:\n" + file.getAbsolutePath());
            ok.showAndWait();
        } catch (IOException ex) {
            showError("Export Failed", ex.getMessage());
        }
    }

    public static void print(Node node, Stage stage) {
        FileChooser fc = new FileChooser();
        fc.setTitle("Save PNG for Printing");
        fc.setInitialFileName("resume_print.png");
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("PNG Image", "*.png"));
        File file = fc.showSaveDialog(stage);
        if (file == null) return;

        try {
            SnapshotParameters params = new SnapshotParameters();
            WritableImage wi = node.snapshot(params, null);
            BufferedImage bi = SwingFXUtils.fromFXImage(wi, null);
            ImageIO.write(bi, "png", file);

            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.PRINT)) {
                Desktop.getDesktop().print(file);
            } else if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(file);
            } else {
                Alert ok = new Alert(Alert.AlertType.INFORMATION);
                ok.setHeaderText(null);
                ok.setContentText("Image saved. Open it to print:\n" + file.getAbsolutePath());
                ok.showAndWait();
            }
        } catch (IOException ex) {
            showError("Print Failed", ex.getMessage());
        }
    }

    private static void showError(String title, String msg) {
        Alert err = new Alert(Alert.AlertType.ERROR);
        err.setHeaderText(title);
        err.setContentText(msg);
        err.showAndWait();
    }
}
