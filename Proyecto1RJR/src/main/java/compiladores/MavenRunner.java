package compiladores;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.file.Path;
import java.util.List;
import java.util.function.Consumer;

public class MavenRunner {

    // Inicializa un proceso del sistema para delegar comandos estructurados de Maven y redirige de forma asíncrona la respuesta hacia un consumidor de consola.
    public static int run(Path workingDir, List<String> command, Consumer<String> onLine) throws Exception {
        ProcessBuilder pb = new ProcessBuilder(command);
        pb.directory(workingDir.toFile());
        pb.redirectErrorStream(true);

        Process p = pb.start();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
            String line;
            while ((line = br.readLine()) != null) {
                onLine.accept(line);
            }
        }

        return p.waitFor();
    }
}