package resumeforge.export;

import javafx.embed.swing.SwingFXUtils;
import javafx.geometry.Rectangle2D;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.Alert;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import javafx.scene.transform.Scale;
import javafx.print.PageOrientation;
import javafx.print.PageLayout;
import javafx.print.Paper;
import javafx.print.Printer;
import javafx.print.PrinterJob;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ResumeExporter {
    private static final double SNAPSHOT_SCALE = 2.0;

    public static void exportPng(Node node, Stage stage) {
        File file = choosePngFile(stage);
        if (file == null) {
            return;
        }

        try {
            prepare(node);
            SnapshotParameters parameters = new SnapshotParameters();
            parameters.setFill(Color.WHITE);
            WritableImage image = node.snapshot(parameters, null);
            BufferedImage bufferedImage = SwingFXUtils.fromFXImage(image, null);
            if (!ImageIO.write(bufferedImage, "png", file)) {
                throw new IOException("PNG output is not supported.");
            }
            showInfo("PNG Saved", "Resume saved to:\n" + file.getAbsolutePath());
        } catch (IOException exception) {
            showError("Export Failed", exception.getMessage());
        }
    }

    public static void print(Node node, Stage stage) {
        PrinterJob job = PrinterJob.createPrinterJob();
        if (job == null) {
            showError("Print Failed", "No printer or PDF printer is available.");
            return;
        }

        PageLayout initialLayout = job.getPrinter().createPageLayout(
                Paper.A4,
                PageOrientation.PORTRAIT,
                Printer.MarginType.DEFAULT
        );
        job.getJobSettings().setPageLayout(initialLayout);

        if (!job.showPrintDialog(stage)) {
            job.cancelJob();
            return;
        }

        try {
            prepare(node);
            SnapshotParameters parameters = new SnapshotParameters();
            parameters.setFill(Color.WHITE);
            parameters.setTransform(new Scale(SNAPSHOT_SCALE, SNAPSHOT_SCALE));
            WritableImage image = node.snapshot(parameters, null);
            int imageWidth = (int) Math.rint(image.getWidth());
            int imageHeight = (int) Math.rint(image.getHeight());
            if (imageWidth <= 0 || imageHeight <= 0) {
                throw new IllegalStateException("The resume preview is empty.");
            }

            PageLayout pageLayout = job.getJobSettings().getPageLayout();
            double pointsPerPixel = pageLayout.getPrintableWidth() / imageWidth;
            double pageHeightValue = Math.max(1.0, Math.floor(
                    pageLayout.getPrintableHeight() / pointsPerPixel
            ));
            int pageHeight = (int) pageHeightValue;
            int pageCount = (imageHeight + pageHeight - 1) / pageHeight;

            for (int page = 0; page < pageCount; page++) {
                int top = page * pageHeight;
                int height = Math.min(pageHeight, imageHeight - top);
                ImageView pageView = new ImageView(image);
                pageView.setViewport(new Rectangle2D(0, top, imageWidth, height));
                pageView.setFitWidth(pageLayout.getPrintableWidth());
                pageView.setFitHeight(height * pointsPerPixel);
                pageView.setPreserveRatio(false);
                pageView.setSmooth(true);

                if (!job.printPage(pageLayout, pageView)) {
                    job.cancelJob();
                    showError("Print Failed", "The resume could not be sent to the selected printer.");
                    return;
                }
            }

            if (!job.endJob()) {
                showError("Print Failed", "The print job could not be completed.");
            }
        } catch (RuntimeException exception) {
            job.cancelJob();
            showError("Print Failed", exception.getMessage());
        }
    }

    private static File choosePngFile(Stage stage) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Save Resume as PNG");
        chooser.setInitialFileName("resume.png");
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PNG Image", "*.png"));
        File file = chooser.showSaveDialog(stage);
        if (file != null && !file.getName().toLowerCase().endsWith(".png")) {
            file = new File(file.getParentFile(), file.getName() + ".png");
        }
        return file;
    }

    private static void prepare(Node node) {
        node.applyCss();
        if (node instanceof Parent parent) {
            parent.layout();
        }
    }

    private static void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private static void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(title);
        alert.setContentText(message == null ? "An unexpected error occurred." : message);
        alert.showAndWait();
    }
}
