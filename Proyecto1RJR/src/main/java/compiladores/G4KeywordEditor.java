package compiladores;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class G4KeywordEditor {

    // Instancia el patrón de búsqueda regular para identificar reglas léxicas con formato clave-valor estricto.
    private static final Pattern LEX_RULE = Pattern.compile(
            "(?m)^(\\w+)\\s*:\\s*'([^']*)'\\s*;\\s*$"
    );

    // Instancia el patrón de validación para asegurar la sintaxis compatible con los identificadores nominales de ANTLR.
    private static final Pattern VALID_TOKEN_NAME = Pattern.compile("^[A-Z_][A-Z0-9_]*$");

    // Procesa el archivo de gramática y extrae un diccionario ordenado de los nombres de los tokens y sus respectivos literales.
    public static Map<String, String> readKeywordLiterals(Path g4File) throws Exception {
        String text = Files.readString(g4File);

        Map<String, String> map = new LinkedHashMap<>();
        Matcher m = LEX_RULE.matcher(text);
        while (m.find()) {
            map.put(m.group(1), m.group(2));
        }
        return map;
    }

    // Efectúa la sustitución algorítmica de los identificadores de tokens y de sus literales subyacentes a lo largo de todo el archivo gramatical.
    public static void applyRenamesAndLiterals(Path g4File,
                                               Map<String, String> renameMap,
                                               Map<String, String> literalMap) throws Exception {

        String text = Files.readString(g4File);

        // Verifica y aplica la reasignación léxica de todos los elementos modificados comprobando que cumplan el formato esperado.
        for (Map.Entry<String, String> e : renameMap.entrySet()) {
            String oldName = e.getKey();
            String newName = e.getValue();

            if (oldName == null || newName == null) continue;
            if (oldName.equals(newName)) continue;

            if (!VALID_TOKEN_NAME.matcher(newName).matches()) {
                throw new IllegalArgumentException("Token invalido: " + newName +
                        " (usa MAYUSCULAS, numeros y _; no empezar con numero)");
            }

            text = replaceWholeWord(text, oldName, newName);
        }

        // Reconecta las equivalencias de valores utilizando expresiones regulares para regenerar la capa léxica.
        Matcher m = LEX_RULE.matcher(text);
        StringBuffer sb = new StringBuffer();

        while (m.find()) {
            String tokenName = m.group(1);
            String oldLiteral = m.group(2);

            String updatedLiteral = literalMap.getOrDefault(tokenName, oldLiteral);
            String replacement = tokenName + " : '" + updatedLiteral + "';";

            m.appendReplacement(sb, Matcher.quoteReplacement(replacement));
        }
        m.appendTail(sb);

        Files.writeString(g4File, sb.toString());
    }

    // Garantiza el aislamiento contextual forzando límites de palabra para evitar reemplazar subcadenas coincidentes en tokens mayores.
    private static String replaceWholeWord(String text, String oldWord, String newWord) {
        Pattern p = Pattern.compile("\\b" + Pattern.quote(oldWord) + "\\b");
        Matcher m = p.matcher(text);
        return m.replaceAll(Matcher.quoteReplacement(newWord));
    }
}