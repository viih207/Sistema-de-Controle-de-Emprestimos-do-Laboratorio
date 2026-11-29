package modelo;

import Servico.RegraMulta;

public class Notebook extends Item  {
	public Notebook(){
		super("Notebook",7, 5.00, "", "");
	}

	@Override
	public int getPrazoEmprestimo() {
		return 7;
	}

	@Override
	public RegraMulta getRegraMulta() {
		return null;
	}

}
