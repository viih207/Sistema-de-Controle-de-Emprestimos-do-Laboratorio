package modelo;

public abstract class Item {
	private String tipo;
	private int prazo;
	private double multa;

	public Item(String tipo) {
		this.tipo = tipo;
	}
	public Item(String tipo, int prazo, double multa) {

		this.tipo = tipo;
		this.prazo = prazo;
		this.multa = multa;

	}

	public String getTipo() {
		return tipo;

	}

	public int getPrazo() {
		return prazo;
	}

	public double getMulta() {
		return multa;
	}

	public abstract int getPrazoEmprestimo();

	@Override
	public String toString(){
		return "Tipo: " + tipo + " | Prazo: " + prazo + " dias" + " | Multa: R$ " + multa;
	}
}