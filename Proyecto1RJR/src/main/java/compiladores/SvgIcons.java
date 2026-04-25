package compiladores;

import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.SVGPath;

public final class SvgIcons {

    private SvgIcons() {}

    // Define las cadenas numéricas que representan los vectores gráficos escalables.
    private static final String PENCIL =
            "M3 17.25V21h3.75L17.81 9.94l-3.75-3.75L3 17.25z " +
            "M20.71 7.04a1.003 1.003 0 0 0 0-1.42l-2.34-2.34a1.003 1.003 0 0 0-1.42 0l-1.83 1.83 3.75 3.75 1.84-1.82z";

    private static final String REFRESH =
            "M17.65 6.35A7.95 7.95 0 0 0 12 4V1L7 6l5 5V7" +
            "a5 5 0 1 1-5 5H5a7 7 0 1 0 12.65-5.65z";

    private static final String FOLDER =
            "M10 4l2 2h8a2 2 0 0 1 2 2v10a2 2 0 0 1-2 2H4" +
            "a2 2 0 0 1-2-2V6a2 2 0 0 1 2-2h6z";

    private static final String PLAY =
            "M8 5v14l11-7L8 5z";

    private static final String SAVE =
            "M17 3H5a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14" +
            "a2 2 0 0 0 2-2V7l-4-4z " +
            "M12 19a3 3 0 1 1 0-6 3 3 0 0 1 0 6z " +
            "M6 5h9v4H6V5z";

    private static final String BROOM =
            "M16 2l-1 1 6 6 1-1-6-6z " +
            "M13 5l-9 9c-1.5 1.5-1.5 4 0 5.5S8 21 9.5 19.5l9-9-5.5-5.5z";

    // Modela e inyecta la geometría vectorial proporcionada dentro de un envoltorio de contenedor visual configurable en escala y color.
    public static Node icon(String pathData, double size, Paint fill) {
        SVGPath svg = new SVGPath();
        svg.setContent(pathData);
        svg.setFill(fill);

        double scale = size / 24.0;
        svg.setScaleX(scale);
        svg.setScaleY(scale);

        StackPane wrap = new StackPane(svg);
        wrap.setMinSize(size, size);
        wrap.setPrefSize(size, size);
        wrap.setMaxSize(size, size);
        return wrap;
    }

    // Inicializa la presentación gráfica del icono de edición.
    public static Node pencil(double size, Paint fill) { return icon(PENCIL, size, fill); }
    // Inicializa la presentación gráfica del icono de actualización.
    public static Node refresh(double size, Paint fill) { return icon(REFRESH, size, fill); }
    // Inicializa la presentación gráfica del icono de explorador de archivos.
    public static Node folder(double size, Paint fill) { return icon(FOLDER, size, fill); }
    // Inicializa la presentación gráfica del icono de ejecución.
    public static Node play(double size, Paint fill) { return icon(PLAY, size, fill); }
    // Inicializa la presentación gráfica del icono de almacenamiento.
    public static Node save(double size, Paint fill) { return icon(SAVE, size, fill); }
    // Inicializa la presentación gráfica del icono de limpieza.
    public static Node broom(double size, Paint fill) { return icon(BROOM, size, fill); }
}