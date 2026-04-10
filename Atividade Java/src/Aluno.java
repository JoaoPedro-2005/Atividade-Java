public class Aluno implements Comparable<Aluno> {
    String nome;
    int idade;
    int notaFinal;
    
    public Aluno(String nome, int idade, int notaFinal) {
        this.nome = nome;
        this.idade = idade;
        this.notaFinal = notaFinal;
    }

      public void mostrar() {
        System.out.println(nome + " Idade: " + idade + " Nota: " + notaFinal);
    }

    @Override
    public int compareTo(Aluno outro) {
        return Integer.compare(this.notaFinal, outro.notaFinal);
    }
}