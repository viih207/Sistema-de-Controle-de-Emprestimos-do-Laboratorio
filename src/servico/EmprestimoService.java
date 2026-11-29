package servico;

import java.util.ArrayList;

import modelo.Item;
import modelo.Notebook;
import modelo.Projetor;
import modelo.KitComponentes;

public class EmprestimoService {

    ArrayList<Item> itens = new ArrayList<>();

    public void testeLista() {

        itens.add(new Notebook());
        itens.add(new Projetor());
        itens.add(new KitComponentes());

        System.out.println(itens.size());

        for (int i = 0; i < itens.size(); i++) {
            System.out.println(itens.get(i).getPrazoEmprestimo());
        }
    }

    public void listarNotebooks() {

        for (int i = 0; i < itens.size(); i++) {

            if (itens.get(i) instanceof Notebook) {
                System.out.println(itens.get(i).getPrazoEmprestimo());
            }

        }

    }
    public void cadastrarItem(Item item) {
        itens.add(item);
    }
}
