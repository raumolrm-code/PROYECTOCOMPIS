package compiladores;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import compiladores.antlr.Proyecto1RJRLexer;
import compiladores.antlr.Proyecto1RJRParser;

public class App {

    public static void main(String[] args) throws Exception {

        // ── Resolución del archivo de entrada ────────────────────────────
        String inputFile = (args.length > 0)
                ? args[0]
                : "src/test/cp1_holaMundo.txt";

        Path path = Path.of(inputFile).toAbsolutePath();

        if (!Files.exists(path)) {
            System.err.println("[ERROR] No existe el archivo: " + path);
            return;
        }

        String input = Files.readString(path);

        // ── Fase I: Análisis léxico ───────────────────────────────────────
        CharStream cs = CharStreams.fromString(input);
        Proyecto1RJRLexer lexer = new Proyecto1RJRLexer(cs);

        ErrorListenerRJR lexerErrors = new ErrorListenerRJR("LEXICO");
        lexer.removeErrorListeners();
        lexer.addErrorListener(lexerErrors);

        CommonTokenStream tokens = new CommonTokenStream(lexer);

        // ── Fase II: Análisis sintáctico ─────────────────────────────────
        Proyecto1RJRParser parser = new Proyecto1RJRParser(tokens);

        ErrorListenerRJR parserErrors = new ErrorListenerRJR("SINTACTICO");
        parser.removeErrorListeners();
        parser.addErrorListener(parserErrors);

        ParseTree tree = parser.prog();

        // ── Manejo de errores léxicos / sintácticos ───────────────────────
        if (lexerErrors.tieneErrores() || parserErrors.tieneErrores()) {

            List<ErrorInfoRJR> lista = new ArrayList<>();
            lista.addAll(lexerErrors.getErrores());
            lista.addAll(parserErrors.getErrores());

            System.err.println("\n===== ERRORES DETECTADOS =====");
            lista.forEach(e -> System.err.println(e));

            // Muestra la ventana visual de errores y detiene el análisis
            ErrorWindowRJR.mostrar(input, lista);
            return;
        }

        // ── Visualización del árbol de parseo (Swing, hilo EDT) ──────────
        // Se lanza de forma asíncrona; el visitor continúa en el hilo principal
        ParseTreeViewerRJR.mostrar(tree, parser);

        // ── Fase III: Visitor semántico ───────────────────────────────────
        try {
            VisitorFaseIIIRJR visitor = new VisitorFaseIIIRJR();
            visitor.visit(tree);
            System.out.println("\n[OK] Archivo válido: " + path.getFileName());

        } catch (Exception ex) {
            System.err.println("\n[ERROR SEMANTICO] " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}