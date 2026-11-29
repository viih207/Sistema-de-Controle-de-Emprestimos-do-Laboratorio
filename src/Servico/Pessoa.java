package servico;

public class Pessoa {

    private String matricula;
    private String nome;

    public Pessoa(String matricula, String nome) {

        setMatricula(matricula);
        setNome(nome);

    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {

        if (matricula == null || matricula.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "A matrícula não pode ser vazia."
            );
        }

        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O nome não pode ser vazio."
            );
        }

        this.nome = nome;
    }

    @Override
    public String toString() {

        return "Matrícula: " + matricula
                + " | Nome: " + nome;
    }
}