package modelo;

public abstract class Item {
	private String tipo;
	private int prazo;
	private double multa;
	private String patrimonio;
	private String descricao;

	public Item(String tipo) {
		this(tipo,0 , 0.00, "", "");
	}
	public Item(String tipo, int prazo, double multa, String patrimonio, String descricao) {

		this.tipo = tipo;
		this.prazo = prazo;
		this.multa = multa;
		this.patrimonio = patrimonio;
		this.descricao = descricao;

	}

	public String getTipo() {
		return tipo;

	}
	public void setTipo(String tipo){
		this.tipo = tipo;
	}
	public int getPrazo() {
		return prazo;
	}
	public void setPrazo(int prazo){
		if (prazo > 0){
			this.prazo  = prazo;
		}
	}

	public double getMulta() {
		return multa;
	}
	public void setMulta(double multa){
		if (multa >= 0) {
			this.multa = multa;
		}
	}
	public String getPatrimonio(){
		return patrimonio;
	}
	public void setPatrimonio(String patrimonio){
		this.patrimonio = patrimonio;
	}
	public String getDescricao(){
		return descricao;
	}
	public void setDescricao(String descricao){
		this.descricao = descricao;
	}

	public abstract int getPrazoEmprestimo();

	@Override
	public String toString(){
		return "Tipo: " + tipo + " | Prazo: " + prazo + " dias" + " | Multa: R$ " + multa + " | patrimonio: " + patrimonio + " | Descrição: " + descricao;
	}
}