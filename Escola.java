public class Escola {
    private String nome;
    private Professor professor;

    public Escola(String nome, Professor professor) {
        this.nome = nome;
        this.professor = professor;
    }

    public void mostraEscola() {
        System.out.println("Escola: " + nome);
        System.out.println("Professor: " + professor.getNome());
    }
}