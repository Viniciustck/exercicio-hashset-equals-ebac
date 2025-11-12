# Exercício: Coleções, HashSet e o Contrato equals/hashCode

Este projeto é uma atividade prática do curso **Full Stack** da **EBAC (Escola Britânica de Artes Criativas e Tecnologia)**.

O objetivo é praticar o uso da coleção `HashSet` e entender a importância fundamental de sobrescrever (override) os métodos `equals()` e `hashCode()` para o correto funcionamento de coleções baseadas em hash.

## Descrição da Tarefa

O programa simula um "Cadastro Inteligente" que impede a duplicidade de usuários. A regra de negócio é que "duas pessoas são iguais se tiverem o mesmo nome E a mesma idade".

### 1. `Pessoa.java` (O Molde / POJO)

Esta classe define o objeto `Pessoa` e contém a lógica de igualdade:
* **Atributos:** `nome` (String) e `idade` (int).
* **`toString()`:** Implementado para imprimir o objeto de forma legível.
* **`equals(Object o)`:** Sobrescrito para comparar os campos `nome` e `idade`. Retorna `true` apenas se ambos forem idênticos.
* **`hashCode()`:** Sobrescrito para gerar um código hash baseado nos *mesmos campos* (`nome` e `idade`). Isso cumpre o **Contrato equals/hashCode**.

### 2. `CadastroInteligente.java` (O Programa Principal)

Esta classe contém o método `main()` e demonstra o `HashSet` em ação:
1.  Cria um `Set<Pessoa>` do tipo `HashSet`.
2.  Cria 5 instâncias de `Pessoa`, onde 2 delas são duplicatas lógicas de outras 2 (mesmo nome e idade, mas objetos de memória diferentes).
3.  Adiciona as 5 instâncias ao `HashSet`.
4.  Exibe o tamanho final do conjunto (que será 3, não 5).
5.  Exibe os elementos do conjunto, provando que apenas os únicos permaneceram.
6.  Imprime no console uma explicação técnica detalhada do porquê o `HashSet` se comportou dessa maneira.

## Conceitos Praticados

* **Coleções (`Set`):** Uso da interface `Set` e da implementação `HashSet` para armazenar elementos únicos.
* **`hashCode()`:** Entendido como a "primeira checagem" ou a "etiqueta de gaveta". Quando o `HashSet` vai guardar um objeto, ele primeiro pergunta o `hashCode()` para saber *em qual gaveta* (bucket) deve colocá-lo.
* **`equals()`:** Entendido como a "verificação final" ou "tira-teima". Se o `HashSet` encontra dois objetos com o *mesmo hashCode* (na mesma gaveta), ele usa o `.equals()` para determinar se eles são *realmente* idênticos.
* **Contrato `equals()` e `hashCode()`:** A regra de ouro do Java: "Se `a.equals(b)` for `true`, então `a.hashCode()` DEVE ser igual a `b.hashCode()`". Se esse contrato for quebrado, o `HashSet` (e `HashMap`) não funcionará.
* **`java.util.Objects`:** Uso dos métodos helper `Objects.equals()` e `Objects.hash()` para implementar os métodos de forma segura (à prova de `null`) e correta.

## Como Executar
Este projeto contém duas classes. Para rodar o programa, execute o método `main()` da classe `CadastroInteligente.java`.