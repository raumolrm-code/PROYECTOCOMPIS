package compiladores;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Token;

import compiladores.antlr.Proyecto1RJRLexer;

public class TokenizerService {

    public static class TokenRow {
        public final int num;
        public final String categoria;
        public final String tipo;
        public final String lexema;
        public final String posicion;
        public final String descripcion;

        public TokenRow(int num, String categoria, String tipo, String lexema, String posicion, String descripcion) {
            this.num = num;
            this.categoria = categoria;
            this.tipo = tipo;
            this.lexema = lexema;
            this.posicion = posicion;
            this.descripcion = descripcion;
        }
    }

    /** Nuevo overload: tokeniza usando metadata del .g4 actual. */
    public static List<TokenRow> tokenizeFile(Path file, Map<String, String> tokenToLiteral) throws Exception {
        String input = Files.readString(file);

        Proyecto1RJRLexer lexer = new Proyecto1RJRLexer(CharStreams.fromString(input));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        tokens.fill();

        List<TokenRow> rows = new ArrayList<>();
        int i = 1;

        for (Token t : tokens.getTokens()) {
            int type = t.getType();

            String symbolic = (type == Token.EOF) ? "EOF" : Proyecto1RJRLexer.VOCABULARY.getSymbolicName(type);
            if (symbolic == null) {
                String literal = Proyecto1RJRLexer.VOCABULARY.getLiteralName(type);
                symbolic = (literal != null) ? literal : String.valueOf(type);
            }

            String lexeme = t.getText();
            String pos = t.getLine() + ":" + (t.getCharPositionInLine() + 1);

            // Normaliza impresión de lexema para tabla
            String lexPrintable = (lexeme == null) ? "" :
                    lexeme.replace("\r", "\\r").replace("\n", "\\n").replace("\t", "\\t");

            // ----- CATEGORIZACIÓN DINÁMICA -----
            String categoria;
            String descripcion;

            if ("EOF".equals(symbolic)) {
                categoria = "FIN";
                descripcion = "Fin del archivo";
            }
            // Literales típicos (ajusta estos nombres si tu lexer usa otros)
            else if ("ID".equals(symbolic)) {
                categoria = "IDENTIFICADOR";
                descripcion = "Nombre (ID)";
            }
            else if (isNumberToken(symbolic)) {
                categoria = "LITERAL";
                descripcion = "Número";
            }
            else if (isStringToken(symbolic)) {
                categoria = "LITERAL";
                descripcion = "Cadena";
            }
            // Si el token existe en el .g4 como TOKEN : 'literal';
            else if (tokenToLiteral != null && tokenToLiteral.containsKey(symbolic)) {
                String lit = tokenToLiteral.get(symbolic);

                // Heurística: si el literal es “palabra”, keyword; si son símbolos, operador/puntuación
                if (isOperatorLiteral(lit)) {
                    categoria = "OPERADOR";
                    descripcion = "Operador ('" + lit + "')";
                } else if (isPunctuationLiteral(lit)) {
                    categoria = "PUNTUACION";
                    descripcion = "Puntuación ('" + lit + "')";
                } else {
                    categoria = "KEYWORD";
                    descripcion = "Reservada ('" + lit + "')";
                }
            }
            else {
                categoria = "OTRO";
                descripcion = "Token reconocido";
            }

            rows.add(new TokenRow(i++, categoria, symbolic, lexPrintable, pos, descripcion));
        }

        return rows;
    }

    /** Mantengo compatibilidad: si alguien llama la firma vieja, cae aquí (sin metadata). */
    public static List<TokenRow> tokenizeFile(Path file) throws Exception {
        return tokenizeFile(file, Map.of());
    }

    private static boolean isNumberToken(String symbolic) {
        // Ajusta según tu .g4 real: INT/FLOAT/NUM/NUMBER/etc.
        return "INT".equals(symbolic) || "FLOAT".equals(symbolic) || "NUM".equals(symbolic) || "NUMBER".equals(symbolic);
    }

    private static boolean isStringToken(String symbolic) {
        // Ajusta según tu .g4 real: STRING/STR/TEXT/etc.
        return "STRING".equals(symbolic) || "STR".equals(symbolic) || "TEXT".equals(symbolic);
    }

    private static boolean isOperatorLiteral(String lit) {
        if (lit == null) return false;
        return switch (lit) {
            case "+", "-", "*", "/", "%", "=", "==", "!=", "<", ">", "<=", ">=", "&&", "||", "!" -> true;
            default -> false;
        };
    }

    private static boolean isPunctuationLiteral(String lit) {
        if (lit == null) return false;
        return switch (lit) {
            case "(", ")", "{", "}", "[", "]", ";", ":", ",", "." -> true;
            default -> false;
        };
    }
}