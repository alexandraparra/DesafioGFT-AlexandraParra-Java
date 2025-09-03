package desafio02;

public class Professor extends Pessoa{
    private String disciplina;

    public Professor(String nome, String disciplina) {
        super(nome);
        this.disciplina = disciplina;
    }

    public String apresentar() {
        return super.apresentar() + ", professor(a) de " + disciplina + ".";
    }
}
