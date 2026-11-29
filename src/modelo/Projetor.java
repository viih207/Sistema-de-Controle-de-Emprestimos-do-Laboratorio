package modelo;

import Servico.RegraMulta;

public class Projetor extends Item {
	public Projetor() {
		super("Projetor", 2, 10.00,"","");
	}

	@Override
    public int getPrazoEmprestimo() {

		return 2;
    }

	@Override
	public RegraMulta getRegraMulta() {
		return null;
	}

}
