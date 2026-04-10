import java.util.Comparator;

public class ComparadorNome implements Comparator<Aluno> {
    @Override
    public int compare(Aluno a1, Aluno a2) {
        return a1.nome.compareTo(a2.nome);
    }
}
