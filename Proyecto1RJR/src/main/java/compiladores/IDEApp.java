package compiladores;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import compiladores.TokenizerService.TokenRow;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class IDEApp extends Application {

    // Define la paleta de colores de la interfaz.
    private static final String PRIMARY = "#0055A6";
    private static final String LIGHT = "#EAF2FF";
    private static final String DARK = "#0B2E4F";

    private static final Color ICON_LIGHT = Color.WHITE;
    @SuppressWarnings("unused")
    private static final Color ICON_DARK = Color.web(DARK);

    // Establece las rutas absolutas hacia el directorio del proyecto, los archivos de prueba y la gramática.
    private final Path projectRoot = Path.of("").toAbsolutePath();
    private final Path testFolder = projectRoot.resolve("src/test");
    private final Path g4File = projectRoot.resolve("src/main/antlr4/Proyecto1RJR.g4");

    // NUEVO: servicio para leer metadata (TOKEN -> 'literal') del .g4 actual
    private final LexerMetadataService lexerMeta = new LexerMetadataService(g4File);

    private Path selectedTxt = null;

    // Almacena las listas observables para popular las tablas de la interfaz visual.
    private final ObservableList<TokenRow> tokenRows = FXCollections.observableArrayList();
    private final ObservableList<KeywordRow> keywordRows = FXCollections.observableArrayList();

    // Define el modelo de datos para la tabla de palabras reservadas, permitiendo rastrear el token original para evitar sobrescrituras accidentales.
    public static class KeywordRow {
        public final SimpleStringProperty original = new SimpleStringProperty();
        public final SimpleStringProperty oldToken = new SimpleStringProperty();
        public final SimpleStringProperty token = new SimpleStringProperty();
        public final SimpleStringProperty literal = new SimpleStringProperty();

        public KeywordRow(String original, String oldToken, String token, String literal) {
            this.original.set(original);
            this.oldToken.set(oldToken);
            this.token.set(token);
            this.literal.set(literal);
        }
    }

    @Override
    public void start(Stage stage) throws Exception {

        // Configura la hoja de estilos CSS inyectando los colores primarios de la aplicación.
        String css = """
            .root {
                -fx-font-family: "Montserrat", "Segoe UI", Arial;
                -fx-background-color: white;
            }
            .tab-pane .tab-header-area {
                -fx-background-color: %s;
            }
            .label.title {
                -fx-font-size: 16px;
                -fx-font-weight: bold;
                -fx-text-fill: %s;
            }
            .button {
                -fx-background-color: %s;
                -fx-text-fill: white;
                -fx-font-weight: bold;
                -fx-background-radius: 10;
                -fx-padding: 8 14 8 14;
            }
            .button.secondary {
                -fx-background-color: %s;
            }
            .table-view {
                -fx-border-color: %s;
                -fx-border-radius: 10;
                -fx-background-radius: 10;
            }
            .text-area, .text-field {
                -fx-border-color: %s;
                -fx-border-radius: 10;
                -fx-background-radius: 10;
            }
        """.formatted(LIGHT, PRIMARY, PRIMARY, DARK, PRIMARY, PRIMARY);

        // Inicializa el panel de pestañas y desactiva la opción de cierre para mantener la navegación estática.
        TabPane tabs = new TabPane();
        tabs.getTabs().add(new Tab("Tokens", buildTokensTab()));
        tabs.getTabs().add(new Tab("Palabras reservadas (.g4)", buildKeywordsTab()));
        tabs.getTabs().forEach(t -> t.setClosable(false));

        // Construye el contenedor principal y el encabezado gráfico de la aplicación.
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(12));

        ImageView headerImage = new ImageView();
        var resource = getClass().getResource("/images/EncabezadoAppProyecto.jpeg");

        if (resource != null) {
            headerImage.setImage(new Image(resource.toExternalForm()));
        } else {
            System.out.println("No se encontró la imagen en /images/EncabezadoAppProyecto.jpeg");
        }

        headerImage.setPreserveRatio(true);
        headerImage.fitWidthProperty().bind(stage.widthProperty());
        headerImage.setSmooth(true);

        HBox headerBox = new HBox(headerImage);
        headerBox.setAlignment(Pos.CENTER);

        root.setTop(headerBox);
        root.setCenter(tabs);

        Scene scene = new Scene(root, 1250, 740);
        scene.getStylesheets().add("data:text/css," + css.replace("\n", "%0A"));

        stage.setTitle("Proyecto1RJR - Panel Visual");
        stage.setScene(scene);
        stage.show();

        loadKeywords();
    }

    // Construye la vista dedicada al análisis léxico, integrando selectores de archivo, consola de ejecución y tabla de resultados.
    private Pane buildTokensTab() {
        Label title = new Label("Analisis lexico: tabla de tokens");
        title.getStyleClass().add("title");

        ComboBox<String> preloaded = new ComboBox<>();
        preloaded.setPrefWidth(420);
        preloaded.setPromptText("Elegir archivo de src/test...");
        refreshPreloaded(preloaded);

        // Limpia la tabla de tokens y el archivo seleccionado al cambiar la opción en el selector desplegable.
        preloaded.valueProperty().addListener((obs, oldV, newV) -> {
            tokenRows.clear();
            selectedTxt = null;

            if (newV != null && !newV.isBlank()) {
                Path candidate = testFolder.resolve(newV);
                if (Files.exists(candidate)) {
                    selectedTxt = candidate;
                }
            }
        });

        Button btnRefresh = makeButton("Refrescar lista", SvgIcons.refresh(16, ICON_LIGHT), true);
        btnRefresh.setOnAction(e -> refreshPreloaded(preloaded));

        Button btnChoose = makeButton("Cargar archivo", SvgIcons.folder(16, ICON_LIGHT), true);
        btnChoose.setOnAction(e -> {
            tokenRows.clear();

            FileChooser fc = new FileChooser();
            fc.setTitle("Seleccionar archivo .txt");
            fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("TXT", "*.txt"));
            File f = fc.showOpenDialog(null);
            if (f != null) {
                selectedTxt = f.toPath();
                preloaded.setValue(selectedTxt.toString());
            }
        });

        Button btnClear = makeButton("Limpiar", SvgIcons.broom(16, ICON_LIGHT), true);
        btnClear.setOnAction(e -> tokenRows.clear());

        Button btnAnalyze = makeButton("Analizar tokens", SvgIcons.play(16, ICON_LIGHT), false);
        btnAnalyze.setOnAction(e -> {
            try {
                Path file = resolveSelectedTxt(preloaded);
                if (file == null || !Files.exists(file)) {
                    alert("No hay archivo seleccionado", "Selecciona un .txt de src/test o carga uno.");
                    return;
                }
                selectedTxt = file;

                // NUEVO: aviso si el lexer generado está desactualizado respecto al .g4
                if (isLexerOutdated()) {
                    alert(
                        "ANTLR desactualizado",
                        "El archivo .g4 fue modificado después del lexer generado.\n\n" +
                        "Para evitar una tabla inconsistente, ejecuta:\n" +
                        "Actualizar clases ANTLR  (mvn clean generate-sources compile)"
                    );
                }

                // NUEVO: tokenización usando metadata extraída del .g4 actual (TOKEN -> 'literal')
                tokenRows.setAll(TokenizerService.tokenizeFile(file, lexerMeta.getTokenToLiteral()));

            } catch (Exception ex) {
                alert("Error tokenizando", ex.getMessage());
            }
        });

        // Configura la consola de solo lectura para mostrar la salida de los comandos de Maven.
        TextArea console = new TextArea();
        console.setEditable(false);
        console.setPrefRowCount(9);

        Button btnExecSelected = makeButton("Ejecutar programa (.g4 actual)", SvgIcons.play(16, ICON_LIGHT), false);
        btnExecSelected.setOnAction(e -> {
            Path file = resolveSelectedTxt(preloaded);
            if (file == null || !Files.exists(file)) {
                alert("No hay archivo seleccionado", "Selecciona un .txt de src/test o carga uno.");
                return;
            }
            String arg = toMavenArg(file);
            runMaven(console, List.of(
                    "cmd", "/c",
                    "mvn exec:java \"-Dexec.mainClass=compiladores.App\" \"-Dexec.args=" + arg + "\""
            ));
        });

        Button btnClearConsole = makeButton("Limpiar terminal", SvgIcons.broom(16, ICON_LIGHT), true);
        btnClearConsole.setOnAction(e -> console.clear());

        HBox top = new HBox(10, preloaded, btnRefresh, btnChoose, btnClear, btnAnalyze, btnExecSelected, btnClearConsole);
        top.setPadding(new Insets(10));
        top.setAlignment(Pos.CENTER_LEFT);

        // Inicializa la tabla principal de tokens y configura sus dimensiones.
        TableView<TokenRow> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        table.getColumns().add(colStr("#", r -> String.valueOf(r.num), 65));
        table.getColumns().add(colStr("Categoria", r -> r.categoria, 140));
        table.getColumns().add(colStr("Tipo", r -> r.tipo, 180));
        table.getColumns().add(colStr("Lexema", r -> r.lexema, 220));
        table.getColumns().add(colStr("Linea/Col", r -> r.posicion, 120));
        table.getColumns().add(colStr("Descripcion", r -> r.descripcion, 260));

        TextField search = new TextField();
        search.setPromptText("Buscar en tokens (categoria, tipo, lexema, descripcion)...");

        FilteredList<TokenRow> filtered = new FilteredList<>(tokenRows, r -> true);
        search.textProperty().addListener((obs, ov, nv) -> {
            String q = (nv == null) ? "" : nv.trim().toLowerCase();
            if (q.isBlank()) {
                filtered.setPredicate(r -> true);
                return;
            }
            filtered.setPredicate(r ->
                    safeLower(r.categoria).contains(q)
                            || safeLower(r.tipo).contains(q)
                            || safeLower(r.lexema).contains(q)
                            || safeLower(r.descripcion).contains(q)
                            || safeLower(r.posicion).contains(q)
            );
        });

        SortedList<TokenRow> sorted = new SortedList<>(filtered);
        sorted.comparatorProperty().bind(table.comparatorProperty());
        table.setItems(sorted);

        VBox box = new VBox(10, title, top, search, table, new Label("Terminal:"), console);
        return box;
    }

    // Construuye la vista de edición de la gramática, permitiendo modificar los literales y actualizar el archivo .g4.
    private Pane buildKeywordsTab() {
        Label title = new Label("Editor de palabras reservadas (.g4): original vs palabra del lenguaje");
        title.getStyleClass().add("title");

        TableView<KeywordRow> table = new TableView<>();
        table.setEditable(false);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // Aplica un estilo visual diferente a las filas que representan tokens no definidos en el mapa original.
        table.setRowFactory(tv -> new TableRow<>() {
            @Override
            protected void updateItem(KeywordRow item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setStyle("");
                } else {
                    String orig = item.original.get() == null ? "" : item.original.get().trim();
                    if ("NO RESERVADA".equalsIgnoreCase(orig)) {
                        setStyle("-fx-background-color: #FFF3B0;");
                    } else {
                        setStyle("");
                    }
                }
            }
        });

        TableColumn<KeywordRow, String> c0 = new TableColumn<>("Instruccion original");
        c0.setCellValueFactory(d -> d.getValue().original);
        c0.setPrefWidth(220);

        TableColumn<KeywordRow, String> c1 = new TableColumn<>("Token");
        c1.setCellValueFactory(d -> d.getValue().token);
        c1.setPrefWidth(220);

        TableColumn<KeywordRow, String> c2 = new TableColumn<>("Palabra del lenguaje");
        c2.setCellValueFactory(d -> d.getValue().literal);
        c2.setPrefWidth(360);

        TableColumn<KeywordRow, Void> c3 = new TableColumn<>("Editar");
        c3.setPrefWidth(90);
        c3.setCellFactory(col -> new TableCell<>() {
            private final Button btn = makeIconOnlyButton(SvgIcons.pencil(16, ICON_LIGHT), true);
            {
                btn.setOnAction(e -> {
                    KeywordRow row = getTableView().getItems().get(getIndex());
                    showEditDialog(row);
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
                setAlignment(Pos.CENTER);
            }
        });

        table.getColumns().setAll(c0, c1, c2, c3);

        TextField search = new TextField();
        search.setPromptText("Buscar en palabras reservadas (original, token, literal)...");

        FilteredList<KeywordRow> filtered = new FilteredList<>(keywordRows, r -> true);
        search.textProperty().addListener((obs, ov, nv) -> {
            String q = (nv == null) ? "" : nv.trim().toLowerCase();
            if (q.isBlank()) {
                filtered.setPredicate(r -> true);
                return;
            }
            filtered.setPredicate(r ->
                    safeLower(r.original.get()).contains(q)
                            || safeLower(r.oldToken.get()).contains(q)
                            || safeLower(r.token.get()).contains(q)
                            || safeLower(r.literal.get()).contains(q)
            );
        });

        SortedList<KeywordRow> sorted = new SortedList<>(filtered);
        sorted.comparatorProperty().bind(table.comparatorProperty());
        table.setItems(sorted);

        TextArea console = new TextArea();
        console.setEditable(false);
        console.setPrefRowCount(10);

        Button btnReload = makeButton("Recargar .g4", SvgIcons.refresh(16, ICON_LIGHT), true);
        btnReload.setOnAction(e -> safe(this::loadKeywords, "Error recargando .g4"));

        // Guarda los cambios aplicados en la tabla directamente en el archivo .g4 y actualiza la referencia de tokens en memoria.
        Button btnSaveG4 = makeButton("Guardar .g4", SvgIcons.save(16, ICON_LIGHT), false);
        btnSaveG4.setOnAction(e -> safe(() -> {

            Map<String, String> renameMap = new LinkedHashMap<>();
            for (KeywordRow row : keywordRows) {
                String oldT = row.oldToken.get().trim();
                String newT = row.token.get().trim();
                if (!oldT.equals(newT)) renameMap.put(oldT, newT);
            }

            Map<String, String> literalMap = new LinkedHashMap<>();
            for (KeywordRow row : keywordRows) {
                String tokenFinal = row.token.get().trim();
                String literalFinal = row.literal.get().trim();
                literalMap.put(tokenFinal, literalFinal);
            }

            G4KeywordEditor.applyRenamesAndLiterals(g4File, renameMap, literalMap);

            for (KeywordRow row : keywordRows) {
                row.oldToken.set(row.token.get());
            }

            alert("Listo", "Se guardo el .g4.\nSi renombraste tokens: pulsa 'Actualizar clases ANTLR' para regenerar.");

        }, "Error guardando .g4"));

        Button btnGen = makeButton("Actualizar clases ANTLR", SvgIcons.refresh(16, ICON_LIGHT), false);
        btnGen.setOnAction(e -> runMaven(console, List.of("cmd", "/c", "mvn clean generate-sources compile")));

        HBox buttons = new HBox(10, btnReload, btnSaveG4, btnGen);
        buttons.setPadding(new Insets(10, 0, 0, 0));
        buttons.setAlignment(Pos.CENTER_LEFT);

        VBox box = new VBox(10, title, search, table, buttons, new Label("Consola:"), console);
        box.setPadding(new Insets(10));
        return box;
    }

    // Despliega una ventana de diálogo modal para modificar el nombre del token y su literal asociado.
    private void showEditDialog(KeywordRow row) {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Editar token y palabra del lenguaje");
        dialog.setHeaderText(null);

        TextField tokenField = new TextField(row.token.get());
        TextField literalField = new TextField(row.literal.get());

        tokenField.setPromptText("TOKEN (MAYUSCULAS, _, numeros)");
        literalField.setPromptText("Palabra del lenguaje (literal)");

        Label info = new Label(
                "Instruccion original: " + row.original.get() + "\n" +
                        "Token actual: " + row.token.get() + "\n" +
                        "Nota: si cambias el TOKEN, se actualiza en todo el .g4 al guardar."
        );

        GridPane gp = new GridPane();
        gp.setHgap(10);
        gp.setVgap(10);
        gp.setPadding(new Insets(10));

        gp.add(info, 0, 0, 2, 1);
        gp.add(new Label("TOKEN:"), 0, 1);
        gp.add(tokenField, 1, 1);
        gp.add(new Label("LITERAL:"), 0, 2);
        gp.add(literalField, 1, 2);

        dialog.getDialogPane().setContent(gp);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.showAndWait().ifPresent(bt -> {
            if (bt == ButtonType.OK) {
                String newToken = tokenField.getText().trim();
                String newLiteral = literalField.getText().trim();

                if (!newToken.isBlank()) row.token.set(newToken);
                if (!newLiteral.isBlank()) row.literal.set(newLiteral);
            }
        });
    }

    // Lee el archivo .g4 y cruza los tokens encontrados con el diccionario lógico para popular la tabla de edición.
    private void loadKeywords() throws Exception {
        if (!Files.exists(g4File)) {
            keywordRows.clear();
            return;
        }

        Map<String, String> map = G4KeywordEditor.readKeywordLiterals(g4File);
        Map<String, String> origMap = originalToToken();

        Map<String, String> tokenToOriginal = new LinkedHashMap<>();
        for (Map.Entry<String, String> e : origMap.entrySet()) {
            tokenToOriginal.put(e.getValue(), e.getKey());
        }

        keywordRows.setAll(
                map.entrySet().stream()
                        .map(e -> {
                            String tokenFromFile = e.getKey();
                            String literal = e.getValue();

                            String original = tokenToOriginal.get(tokenFromFile);
                            if (original == null || original.isBlank()) {
                                original = "NO RESERVADA";
                            }

                            return new KeywordRow(original, tokenFromFile, tokenFromFile, literal);
                        })
                        .toList()
        );
    }

    // Provee el mapeo estático entre los conceptos lógicos de programación y los nombres de los tokens definidos en el compilador.
    private Map<String, String> originalToToken() {
        Map<String, String> m = new LinkedHashMap<>();

        // Asigna los tipos de variables.
        m.put("int", "CUCHARADA");
        m.put("float", "CHORRITO");
        m.put("string", "RECETARIO");
        m.put("bool", "FUEGO");

        // Asigna las constantes booleanas.
        m.put("true", "ENCENDIDO");
        m.put("false", "APAGADO");

        // Asigna las operaciones de memoria.
        m.put("declare", "RESERVA");
        m.put("assign", "MARINAR");

        // Asigna los operadores aritméticos.
        m.put("+", "JUNTAR");
        m.put("-", "RETIRAR");
        m.put("*", "BATIR");
        m.put("/", "REPARTIR");
        m.put("mold", "MOLDE");

        // Asigna los operadores condicionales.
        m.put(">", "SE_PASA");
        m.put("<", "SE_QUEDA");
        m.put("==", "SABE_IGUAL");
        m.put("!=", "NO_SABE_IGUAL");
        m.put(">=", "NO_LE_FALTA");
        m.put("<=", "NO_SE_PASA");

        // Asigna los conectores lógicos.
        m.put("and", "Y_TAMBIEN");
        m.put("not", "NI_DE_BROMA");

        // Asigna las estructuras de control de flujo.
        m.put("if", "PRUEBA_SAZON");
        m.put("else", "PLAN_B");
        m.put("while", "A_FUEGO_LENTO");
        m.put("for", "RITUAL_DE_COCINA");
        m.put("break", "APAGA_FUEGO");
        m.put("continue", "SIGUE_REMOVIENDO");
        m.put("return", "SIRVE_YA");

        // Asigna las estructuras de subrutinas.
        m.put("function", "RECETA_MAESTRA");
        m.put("void", "SIN_PLATO");
        m.put("params", "INGREDIENTES");
        m.put("call", "PREPARAR");

        // Asigna las entradas y salidas estándar.
        m.put("input", "PREGUNTA_AL_CLIENTE");
        m.put("print", "SACA_AL_MOSTRADOR");

        // Asigna el manejador de dependencias.
        m.put("import", "TRAE_UTENSILIOS");

        return m;
    }

    // Instancia un botón de JavaFX con texto, icono y estilos configurados.
    private Button makeButton(String text, javafx.scene.Node icon, boolean secondary) {
        Button b = new Button(text);
        b.setGraphic(icon);
        b.setGraphicTextGap(10);
        if (secondary) b.getStyleClass().add("secondary");
        return b;
    }

    // Instancia un botón de formato cuadrado diseñado exclusivamente para alojar un icono.
    private Button makeIconOnlyButton(javafx.scene.Node icon, boolean secondary) {
        Button b = new Button();
        b.setGraphic(icon);
        b.setMinWidth(40);
        b.setPrefWidth(40);
        b.setMaxWidth(40);
        b.setAlignment(Pos.CENTER);
        if (secondary) b.getStyleClass().add("secondary");
        return b;
    }

    // Escanea la carpeta de pruebas y actualiza el menú desplegable con los archivos de texto encontrados.
    private void refreshPreloaded(ComboBox<String> cb) {
        try {
            if (!Files.exists(testFolder)) return;
            List<String> files = Files.list(testFolder)
                    .filter(p -> p.toString().endsWith(".txt"))
                    .map(p -> p.getFileName().toString())
                    .sorted()
                    .toList();
            cb.setItems(FXCollections.observableArrayList(files));
        } catch (Exception ignored) {}
    }

    // Verifica y devuelve la ruta válida basada en la selección del menú desplegable o el explorador de archivos.
    private Path resolveSelectedTxt(ComboBox<String> preloaded) {
        if (selectedTxt != null && Files.exists(selectedTxt)) return selectedTxt;

        String v = preloaded.getValue();
        if (v == null || v.isBlank()) return null;

        Path candidate = testFolder.resolve(v);
        if (Files.exists(candidate)) return candidate;

        Path raw = Path.of(v);
        if (Files.exists(raw)) return raw;

        return null;
    }

    // Genera y configura una columna de texto para las tablas visuales de JavaFX.
    private TableColumn<TokenRow, String> colStr(String name, java.util.function.Function<TokenRow, String> f, double prefWidth) {
        TableColumn<TokenRow, String> c = new TableColumn<>(name);
        c.setCellValueFactory(d -> new SimpleStringProperty(f.apply(d.getValue())));
        c.setPrefWidth(prefWidth);
        return c;
    }

    // Lanza la ejecución de procesos del sistema operativo en un hilo independiente para evitar el bloqueo de la interfaz gráfica.
    private void runMaven(TextArea console, List<String> cmd) {
        console.appendText("\n> " + String.join(" ", cmd) + "\n");

        new Thread(() -> {
            try {
                int code = MavenRunner.run(projectRoot, cmd, line ->
                        Platform.runLater(() -> console.appendText(line + "\n"))
                );
                Platform.runLater(() -> console.appendText("\n[EXIT CODE = " + code + "]\n"));
            } catch (Exception ex) {
                Platform.runLater(() -> console.appendText("\n[ERROR] " + ex.getMessage() + "\n"));
            }
        }).start();
    }

    // Captura excepciones durante la ejecución de rutinas y las presenta al usuario en una ventana de alerta.
    private void safe(ThrowingRunnable r, String title) {
        try { r.run(); }
        catch (Exception ex) { alert(title, ex.getMessage()); }
    }

    private interface ThrowingRunnable { void run() throws Exception; }

    // Genera un cuadro de diálogo informativo estándar.
    private void alert(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    // Previene excepciones de puntero nulo al estandarizar cadenas de búsqueda en formato minúscula.
    private String safeLower(String s) {
        return (s == null) ? "" : s.toLowerCase();
    }

    // Adapta las rutas absolutas del sistema operativo a un formato relativo compatible con los argumentos de compilación de Maven.
    private String toMavenArg(Path file) {
        try {
            Path abs = file.toAbsolutePath().normalize();
            Path root = projectRoot.toAbsolutePath().normalize();
            Path rel = abs.startsWith(root) ? root.relativize(abs) : abs;
            return rel.toString().replace("\\", "/");
        } catch (Exception ex) {
            return file.toString().replace("\\", "/");
        }
    }

    // NUEVO: verifica si el lexer generado está desactualizado con respecto al .g4
    private boolean isLexerOutdated() {
        try {
            if (!Files.exists(g4File)) return false;

            // Ruta típica de generación ANTLR con Maven
            Path generatedLexer = projectRoot.resolve("target/generated-sources/antlr4/compiladores/antlr/Proyecto1RJRLexer.java");
            if (!Files.exists(generatedLexer)) return true;

            long g4Time = Files.getLastModifiedTime(g4File).toMillis();
            long genTime = Files.getLastModifiedTime(generatedLexer).toMillis();
            return g4Time > genTime;

        } catch (Exception ex) {
            return false;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}