package compiladores;

public class ErrorInfoRJR {
    private final String tipo;
    private final int linea;
    private final int columna;
    private final String mensaje;
    private final String token;

    public ErrorInfoRJR(String tipo, int linea, int columna, String mensaje, String token) {
        this.tipo = tipo;
        this.linea = linea;
        this.columna = columna;
        this.mensaje = mensaje;
        this.token = token;
    }

    public String getTipo() { return tipo; }
    public int getLinea() { return linea; }
    public int getColumna() { return columna; }
    public String getMensaje() { return mensaje; }
    public String getToken() { return token; }

    @Override
    public String toString() {
        return tipo + " | línea " + linea + ", columna " + columna +
               " | token: " + token + " | " + mensaje;
    }
}