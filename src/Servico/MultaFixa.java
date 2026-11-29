package servico;

import servico.RegraMulta;

import java.math.BigDecimal;

public class MultaFixa implements RegraMulta {

    private static final BigDecimal VALOR_POR_DIA =
            new BigDecimal("5.00");

    @Override
    public BigDecimal calcularMulta(int diasAtraso) {

        if (diasAtraso < 0) {
            throw new IllegalArgumentException(
                    "Os dias de atraso não podem ser negativos."
            );
        }

        return VALOR_POR_DIA.multiply(
                BigDecimal.valueOf(diasAtraso)
        );
    }
}