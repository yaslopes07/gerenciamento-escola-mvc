package Model;

public class Aluno extends Pessoa {

    private String matricula;

    public Aluno(String nome, String email, String mat) {
        super(nome, email);
        this.matricula = mat;
    }

    public String getMatricula() {
        return matricula;
    }
}