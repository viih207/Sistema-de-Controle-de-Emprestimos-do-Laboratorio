package modelo;

import java.util.Locale;
import servico.MultaFixa;
import servico.MultaIsenta;
import servico.MultaProgressiva;

public final class FabricaItem {
    private FabricaItem() {
    }

    public static Item criar(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()){
            throw new IllegalArgumentException(
                    "O tipo do item não pode ser vazio."
            );
        }
        switch (tipo.trim().toLowerCase(Locale.ROOT)) {
            case "notebook": return new Notebook(new MultaFixa());
            case "projetor": return new Projetor(new MultaProgressiva());
            case "kit de componentes":
            case "kit componentes":
            case "kit_componentes":
            case "kitcomponentes":
            case "kit": return new KitComponentes(new MultaIsenta());
            default: throw new IllegalArgumentException("Tipo desconhecido: " + tipo);
        }
    }
}
