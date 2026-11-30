package persistencia;

import java.util.ArrayList;
import java.util.List;

final class CsvUtil {
    private CsvUtil() {}

    static List<String> separar(String linha) {
        List<String> campos = new ArrayList<>();
        StringBuilder campo = new StringBuilder();
        boolean entreAspas = false;

        for (int i = 0; i < linha.length(); i++) {
            char c = linha.charAt(i);
            if (c == '"') {
                if (entreAspas && i + 1 < linha.length() && linha.charAt(i + 1) == '"') {
                    campo.append('"');
                    i++;
                } else {
                    entreAspas = !entreAspas;
                }
            } else if (c == ',' && !entreAspas) {
                campos.add(campo.toString().trim());
                campo.setLength(0);
            } else {
                campo.append(c);
            }
        }
        if (entreAspas) throw new IllegalArgumentException("Aspas não fechadas no CSV.");
        campos.add(campo.toString().trim());
        return campos;
    }

    static String campo(String valor) {
        if (valor == null) return "\"\"";
        return "\"" + valor.replace("\"", "\"\"") + "\"";
    }

    static boolean comentarioOuVazia(String linha) {
        return linha == null || linha.trim().isEmpty() || (linha.trim().startsWith("#") || linha.trim().startsWith("\"#"));
    }
}
