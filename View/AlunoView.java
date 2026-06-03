package View;

import Controller.AlunoController;
import Model.Aluno;
import java.util.List;

public class AlunoView {

    public static void criarAluno(){
        System.out.println();
        System.out.println("-----------------------");
        System.out.println("---Cadastro de aluno---");

        String nome = InputHelper.lerTexto(" >> Nome:");
        String email = InputHelper.lerTexto(" >> Email:");
        String mat = InputHelper.lerTexto(" >> Matricula:");

        List<Aluno> alunos = AlunoController.cadastarAluno(nome, email, mat);

        System.out.println("\n[Sucesso] Aluno cadastrado com êxito!");
        System.out.println("-----------------------");
    }

    public static void listarAlunos(){
        System.out.println();
        System.out.println("-----------------------");
        System.out.println("----Lista de alunos----");

        List<Aluno> lista = AlunoController.getListaDeAlunos();

        if (lista.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado no sistema.");
        } else {
            // Percorre a lista exibindo os dados de cada aluno estruturado
            for (int i = 0; i < lista.size(); i++) {
                Aluno aluno = lista.get(i);
                System.out.println((i + 1) + ". Nome: " + aluno.getNome() + " | Mat: " + aluno.getMatricula() + " | Email: " + aluno.getEmail());
            }
        }

        System.out.println("-----------------------");
    }
}