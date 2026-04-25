package compiladores;

import java.util.List;

import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class ErrorWindowRJR {

    private static final String DARK = "#0B2E4F";
    private static final String ERROR_RED = "#B00020";
    private static final String BG_SOFT = "#FFF5F5";

    private static boolean javafxIniciado = false;

    private static void initJavaFX() {
        if (!javafxIniciado) {
            new JFXPanel();
            javafxIniciado = true;
        }
    }

    public static void mostrar(String codigoFuente, List<ErrorInfoRJR> errores) {
        initJavaFX();

        Platform.runLater(() -> {
            Stage stage = new Stage();
            stage.setTitle("Errores detectados - Proyecto1RJR");

            BorderPane root = new BorderPane();
            root.setPadding(new Insets(12));
            root.setStyle("-fx-background-color: white; -fx-font-family: 'Montserrat', 'Segoe UI', Arial;");

            ImageView headerImage = new ImageView();
            var resource = ErrorWindowRJR.class.getResource("/images/EncabezadoAppProyecto.jpeg");

            if (resource != null) {
                headerImage.setImage(new Image(resource.toExternalForm()));
            } else {
                System.out.println("No se encontró la imagen en /images/EncabezadoAppProyecto.jpeg");
            }

            headerImage.setPreserveRatio(true);
            headerImage.setFitHeight(120);
            headerImage.setSmooth(true);

            HBox headerBox = new HBox(headerImage);
            headerBox.setAlignment(Pos.CENTER);
            headerBox.setPadding(new Insets(0, 0, 10, 0));

            Label title = new Label("Diagnóstico visual de errores");
            title.setStyle(
                    "-fx-font-size: 20px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-text-fill: " + ERROR_RED + ";"
            );

            Label subtitle = new Label("Se detectaron errores léxicos o sintácticos");
            subtitle.setStyle(
                    "-fx-font-size: 13px;" +
                    "-fx-text-fill: " + DARK + ";"
            );

            VBox titleBox = new VBox(4, title, subtitle);
            titleBox.setAlignment(Pos.CENTER);
            titleBox.setPadding(new Insets(0, 0, 12, 0));

            StringBuilder sb = new StringBuilder();
            sb.append("===== ERRORES DETECTADOS =====\n\n");

            for (ErrorInfoRJR e : errores) {
                sb.append(e.toString()).append("\n");
            }

            sb.append("\n===== CÓDIGO ANALIZADO =====\n\n");

            String[] lineas = codigoFuente.split("\n", -1);
            for (int i = 0; i < lineas.length; i++) {
                int numeroLinea = i + 1;
                boolean tieneError = errores.stream().anyMatch(err -> err.getLinea() == numeroLinea);

                if (tieneError) {
                    sb.append(">> ");
                } else {
                    sb.append("   ");
                }

                sb.append(String.format("%03d | %s%n", numeroLinea, lineas[i]));
            }

            TextArea errorArea = new TextArea(sb.toString());
            errorArea.setEditable(false);
            errorArea.setWrapText(true);
            errorArea.setStyle(
                    "-fx-control-inner-background: " + BG_SOFT + ";" +
                    "-fx-font-family: 'Consolas';" +
                    "-fx-font-size: 13px;" +
                    "-fx-text-fill: " + ERROR_RED + ";" +
                    "-fx-border-color: " + ERROR_RED + ";" +
                    "-fx-border-radius: 10;" +
                    "-fx-background-radius: 10;"
            );

            ScrollPane scrollPane = new ScrollPane(errorArea);
            scrollPane.setFitToWidth(true);
            scrollPane.setFitToHeight(true);

            VBox topBox = new VBox(headerBox, titleBox);
            topBox.setAlignment(Pos.CENTER);

            root.setTop(topBox);
            root.setCenter(scrollPane);

            Scene scene = new Scene(root, 1250, 800, Color.WHITE);
            stage.setScene(scene);
            stage.show();
        });
    }
}