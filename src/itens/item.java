package itens;

public abstract class item {
	private String tipo;
	private int prazo;
	private double multa;

	public item(String tipo) {
		this.tipo = tipo;
	}
	public item(String tipo, int prazo, double multa) {
		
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
}