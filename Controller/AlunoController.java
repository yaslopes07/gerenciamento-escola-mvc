package Controller;

import Model.Aluno;
import java.util.ArrayList;
import java.util.List;

public class AlunoController {

    private static List<Aluno> listarAlunos = new ArrayList<>();

    public static List<Aluno> cadastarAluno(String nome, String email, String mat){
        Aluno novoAluno = new Aluno(nome, email, mat);
        listarAlunos.add(novoAluno);
        return listarAlunos;
    }

    public static List<Aluno> getListaDeAlunos(){
        return listarAlunos;
    }
}