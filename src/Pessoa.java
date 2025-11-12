import java.util.Objects;

public class Pessoa {

    // 1. Atributos
    private String nome;
    private int idade;

    // 2. Construtor
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // 3. Getters (para o programa principal ler os dados)
    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    // 4. toString()
    @Override
    public String toString() {
        return "Pessoa{nome='" + nome + "', idade=" + idade + "}";
    }

    // 5. equals()
    @Override
    public boolean equals(Object o) {

        if (this == o) return true;


        if (o == null || getClass() != o.getClass()) return false;

        Pessoa pessoa = (Pessoa) o;

        // 6. A Comparação:
        return idade == pessoa.idade &&
                Objects.equals(nome, pessoa.nome); // Objects.equals é seguro (checa null)
    }

    // 7. hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(nome, idade);
    }
}