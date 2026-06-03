package View;

public class Sistema {

    public static void executar(){
        int op;
        do{
        mostrarMenu();
        op = InputHelper.lerNumero("|Escolha uma opção: ");
        verificarOpcao( op );
    }while (op != 0);
    }

    private static void verificarOpcao(int op) {
        switch (op){
            case 1:
                AlunoView.criarAluno();
                break;
            case 2:
                AlunoView.listarAlunos();
                break;
        }
    }

    public static void mostrarMenu(){
        System.out.println("|-------------------|");
        System.out.println("|    >Bem vindo<    |");
        System.out.println("| 1. Criar Aluno    |");
        System.out.println("| 2. Listar Alunos  |");
        System.out.println("| 0. Sair           |");
        System.out.println("|-------------------|");
    }
}
