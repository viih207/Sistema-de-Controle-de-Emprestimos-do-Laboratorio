package modelo;

import Servico.RegraMulta;

public class KitComponentes extends Item {
    public KitComponentes(){
        super("KitComponentes", 15, 0.00,"","");

    }
    @Override
    public int getPrazoEmprestimo(){
        return 15;
    }

    @Override
    public RegraMulta getRegraMulta() {
        return null;
    }
}
