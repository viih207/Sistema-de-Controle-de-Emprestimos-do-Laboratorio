package itens;

public class Projetor extends item {
	public Projetor() {
		super("Projetor", 2, 10.00);
	}
	@Override
    public int getPrazoEmprestimo() {
        return 2;
    }

}
