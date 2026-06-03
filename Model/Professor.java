package Model;

public class Professor extends Pessoa {

    private String codigoFuncional;

    public Professor(String nome, String email, String codigoFuncional) {
        super(nome, email);
        this.codigoFuncional = codigoFuncional;
    }

    public String getCodigoFuncional() {
        return codigoFuncional;
    }
}