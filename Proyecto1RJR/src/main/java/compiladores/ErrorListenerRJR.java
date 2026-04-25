package compiladores;

import java.util.ArrayList;
import java.util.List;

import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.Token;

public class ErrorListenerRJR extends BaseErrorListener {

    private final String tipo;
    private final List<ErrorInfoRJR> errores = new ArrayList<>();

    public ErrorListenerRJR(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public void syntaxError(
            Recognizer<?, ?> recognizer,
            Object offendingSymbol,
            int line,
            int charPositionInLine,
            String msg,
            RecognitionException e) {

        String tokenTexto = "(desconocido)";
        if (offendingSymbol instanceof Token token) {
            tokenTexto = token.getText();
        }

        errores.add(new ErrorInfoRJR(
                tipo,
                line,
                charPositionInLine + 1,
                msg,
                tokenTexto
        ));
    }

    public List<ErrorInfoRJR> getErrores() {
        return errores;
    }

    public boolean tieneErrores() {
        return !errores.isEmpty();
    }
}