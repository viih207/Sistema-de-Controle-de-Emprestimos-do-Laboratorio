package modelo;

import servico.RegraMulta;

public class Projetor extends Item {

	private final RegraMulta regraMulta;

	public Projetor(RegraMulta regraMulta) {
		super("Projetor","","",false);

		if (regraMulta == null){
			throw new IllegalArgumentException(
					"A regra de multa não pode ser nula"
			);
		}
		this.regraMulta = regraMulta;
	}

	@Override
    public int getPrazoEmprestimo() {

		return 2;
    }

	@Override
	public RegraMulta getRegraMulta() {
		return regraMulta;
	}

}
