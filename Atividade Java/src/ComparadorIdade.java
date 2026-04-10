import java.util.Comparator;

public class ComparadorIdade implements Comparator<Aluno> {
    @Override
    public int compare(Aluno a1, Aluno a2) {
        return Integer.compare(a1.idade, a2.idade);
    }
}
