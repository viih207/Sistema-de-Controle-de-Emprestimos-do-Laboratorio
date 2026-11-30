package modelo;

import servico.RegraMulta;

public class Notebook extends Item  {

	private final RegraMulta regraMulta;

	public Notebook(RegraMulta regraMulta){
		super("Notebook");

		if (regraMulta == null){
			throw new IllegalArgumentException(
					"A regra de multa não pode ser nula."
			);
		}

		this.regraMulta = regraMulta;
	}

	@Override
	public int getPrazoEmprestimo() {
		return 7;
	}

	@Override
	public RegraMulta getRegraMulta() {
		return regraMulta;
	}

}
