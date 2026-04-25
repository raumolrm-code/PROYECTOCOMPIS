package compiladores;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class LexerMetadataService {

    private final Path g4File;
    private volatile Map<String, String> tokenToLiteralCache = Collections.emptyMap();
    private volatile long lastLoadedMillis = -1;

    public LexerMetadataService(Path g4File) {
        this.g4File = g4File;
    }

    /** Lee el .g4 actual y devuelve TOKEN -> literal (solo reglas tipo: TOKEN : 'literal';). */
    public Map<String, String> getTokenToLiteral() {
        try {
            if (g4File == null || !Files.exists(g4File)) return Collections.emptyMap();

            long lm = Files.getLastModifiedTime(g4File).toMillis();
            if (lm == lastLoadedMillis && !tokenToLiteralCache.isEmpty()) return tokenToLiteralCache;

            Map<String, String> map = new LinkedHashMap<>(G4KeywordEditor.readKeywordLiterals(g4File));
            tokenToLiteralCache = map;
            lastLoadedMillis = lm;
            return map;

        } catch (Exception ex) {
            return Collections.emptyMap();
        }
    }
}