
package servico;

import servico.RegraMulta;

import java.math.BigDecimal;

public class MultaProgressiva implements RegraMulta {

    private static final BigDecimal MULTA_INICIAL =
            new BigDecimal("10.00");

    private static final BigDecimal AUMENTO_DIARIO =
            new BigDecimal("5.00");

    @Override
    public BigDecimal calcularMulta(int diasAtraso) {

        if (diasAtraso < 0) {
            throw new IllegalArgumentException(
                    "Os dias de atraso não podem ser negativos."
            );
        }

        BigDecimal multaTotal = BigDecimal.ZERO;

        for (int dia = 0; dia < diasAtraso; dia++) {

            BigDecimal multaDoDia = MULTA_INICIAL.add(
                    AUMENTO_DIARIO.multiply(
                            BigDecimal.valueOf(dia)
                    )
            );

            multaTotal = multaTotal.add(multaDoDia);
        }

        return multaTotal;
    }
}