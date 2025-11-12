import java.util.HashSet;
import java.util.Set;

public class CadastroInteligente {

    public static void main(String[] args) {


        Set<Pessoa> cadastroDePessoas = new HashSet<>();

        System.out.println("Adicionando pessoas ao cadastro...");

        Pessoa p1 = new Pessoa("Ana Silva", 30);
        Pessoa p2 = new Pessoa("Joao Santos", 25);
        Pessoa p3 = new Pessoa("Maria Oliveira", 22);


        Pessoa p4 = new Pessoa("Ana Silva", 30);
        Pessoa p5 = new Pessoa("Joao Santos", 25);

        cadastroDePessoas.add(p1);
        cadastroDePessoas.add(p2);
        cadastroDePessoas.add(p3);
        cadastroDePessoas.add(p4);
        cadastroDePessoas.add(p5);

        System.out.println("\n... Adição concluída! ...");

        System.out.println("\n--- RESULTADO FINAL ---");
        System.out.println("Total de pessoas no cadastro: " + cadastroDePessoas.size());

        for (Pessoa p : cadastroDePessoas) {
            System.out.println(p);
        }

        System.out.println("\n--- EXPLICAÇÃO ---");
        System.out.println("Tentamos adicionar 5 objetos 'Pessoa' ao HashSet.");
        System.out.println("No entanto, o resultado final é " + cadastroDePessoas.size() + ".");
        System.out.println("\nPor quê?");
        System.out.println("O 'HashSet' é uma coleção que NÃO permite elementos duplicados.");
        System.out.println("Quando tentamos adicionar um objeto (ex: p4 - 'Ana Silva, 30'), o HashSet faz duas perguntas:");
        System.out.println("1. (hashCode): O 'hashCode()' deste objeto já existe?");
        System.out.println("   Como já tínhamos 'p1' (Ana Silva, 30), o 'hashCode()' de 'p4' deu o MESMO resultado. O HashSet encontrou uma colisão.");
        System.out.println("2. (equals): OK, os hashes são iguais. Mas eles são *realmente* iguais? Vamos usar o 'equals()'.");
        System.out.println("   O HashSet rodou p1.equals(p4). Como nosso método 'equals' compara 'nome' e 'idade', o resultado foi 'true'.");
        System.out.println("\nConclusão do HashSet: 'p4' é um duplicado de 'p1' e não foi adicionado.");
        System.out.println("O mesmo aconteceu entre 'p5' e 'p2'.");
        System.out.println("\nSe não tivéssemos implementado 'equals()' e 'hashCode()', o Java usaria a regra padrão (endereço de memória), e p1 e p4 seriam considerados diferentes. O resultado seria 5.");
    }
}