package modelo;

import servico.RegraMulta;

public class KitComponentes extends Item {

    private final RegraMulta regraMulta;
    public KitComponentes(RegraMulta regraMulta){
        super("KitComponentes","", "",false);

        if(regraMulta == null){
            throw new IllegalArgumentException(
                    "A regra de multa não pode ser nula"
            );
        }
        this.regraMulta = regraMulta;

    }
    @Override
    public int getPrazoEmprestimo(){
        return 15;
    }

    @Override
    public RegraMulta getRegraMulta() {
        return regraMulta;
    }
}
