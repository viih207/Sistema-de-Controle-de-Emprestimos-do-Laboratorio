package servico;

import servico.RegraMulta;

import java.math.BigDecimal;

public class MultaIsenta implements RegraMulta {

    @Override
    public BigDecimal calcularMulta(int diasAtraso) {

        if (diasAtraso < 0) {
            throw new IllegalArgumentException(
                    "Os dias de atraso não podem ser negativos."
            );
        }

        return BigDecimal.ZERO;
    }
}