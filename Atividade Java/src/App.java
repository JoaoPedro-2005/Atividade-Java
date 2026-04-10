import java.util.ArrayList;
import java.util.Collections;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Aluno> alunos = new ArrayList<>();

        alunos.add(new Aluno("Joao", 20, 7));
        alunos.add(new Aluno("Maria", 22, 9));
        alunos.add(new Aluno("Pedro", 19, 6));
        alunos.add(new Aluno("Ana", 21, 8));
        alunos.add(new Aluno("Lucas", 23, 5));
        alunos.add(new Aluno("Julia", 20, 7));
        alunos.add(new Aluno("Bruno", 24, 6));
        alunos.add(new Aluno("Fernanda", 22, 8));
        alunos.add(new Aluno("Rafael", 21, 7));
        alunos.add(new Aluno("Manuela", 19, 9));

        Collections.sort(alunos);

        System.out.println("Por nota:");
        for (Aluno a : alunos) {
            a.mostrar();
        }

        Collections.sort(alunos, new ComparadorNome());

        System.out.println("\nPor nome:");
        for (Aluno a : alunos) {
            a.mostrar();
        }

        Collections.sort(alunos, new ComparadorIdade());

        System.out.println("\nPor idade:");
        for (Aluno a : alunos) {
            a.mostrar();
        }
    }
}
