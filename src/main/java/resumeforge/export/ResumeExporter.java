package resumeforge.export;

import javafx.embed.swing.SwingFXUtils;
import javafx.print.PrinterJob;
import javafx.scene.Node;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.Alert;
import javafx.scene.image.WritableImage;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import javax.imageio.ImageIO;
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
            Alert err = new Alert(Alert.AlertType.ERROR);
            err.setHeaderText("Export Failed");
            err.setContentText(ex.getMessage());
            err.showAndWait();
        }
    }

    public static void print(Node node, Stage stage) {
        PrinterJob job = PrinterJob.createPrinterJob();
        if (job == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("No Printer Available");
            alert.setContentText("No printer was found. Connect a printer or use a PDF printer driver.");
            alert.showAndWait();
            return;
        }
        boolean proceed = job.showPrintDialog(stage);
        if (proceed) {
            boolean printed = job.printPage(node);
            if (printed) {
                job.endJob();
            }
        }
    }
}
