package org.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

// Operações intermediárias (não executam sozinhas)
//  | Método      | Função                          |
//  | ----------- | ------------------------------------------------------ |
//  | filter()    | Filtra elementos pelo predicado                        |
//  | map()       | Transforma elementos (lista original não é modificada) |
//  | flatMap()   | Achata listas de listas                                |
//  | distinct()  | Remove duplicatas                                      |
//  | sorted()    | Ordena elementos                                       |
//  | limit(n)    | Pega apenas os primeiros n                             |
//  | skip(n)     | Pula os primeiros n                                    |
//  | peek()      | Executa ação para debug                                |

// Operações terminais (executam o pipeline)
//  | Método        | Função                                          |
//  | ------------- | ----------------------------------------------- |
//  | forEach()     | Executa ação para cada elemento                 |
//  | collect()     | Coleta em lista, set, mapa, etc. (Collectors)   |
//  | reduce()      | Reduz a stream a um único valor                 |
//  | count()       | Conta elementos                                 |
//  | findFirst()   | Primeiro elemento                               |
//  | findAny()     | Algum elemento                                  |
//  | allMatch()    | Todos correspondem ao predicado?                |
//  | anyMatch()    | Algum corresponde?                              |
//  | noneMatch()   | Nenhum corresponde?                             |


public class Main {

    public static void main(String[] args) {
        exercicio1();
        exercicio2();
        exercicio3();
        exercicio4();
        testeParallelStream();
    }

    private static void exercicio1() {
        //   Filtrar apenas números pares
        //   Multiplicar cada número por 2
        //   Ordenar em ordem decrescente
        //   Coletar em uma lista e imprimir

        System.out.println("----- Exercício 1 -----");

        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        List<Integer> resultado = numeros.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 2)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println(resultado);
    }

    private static void exercicio2() {
        //   Filtrar palavras com mais de 5 letras
        //   Transformar em maiúsculas
        //   Ordenar alfabeticamente
        //   Imprimir cada uma

        System.out.println("----- Exercício 2 -----");

        List<String> palavras = Arrays.asList("java", "stream", "api", "lambda", "paralelo", "filter");

        palavras.stream()
                .filter(p -> p.length() > 5)
                .map(p -> p.toUpperCase())
                .sorted()
                .forEach(System.out::println);
    }

    private static void exercicio3() {
        //   Somar todos os números usando reduce
        //   Calcular a média usando mapToInt().average()

        System.out.println("----- Exercício 3 -----");

        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Integer soma = numeros.stream()
                .reduce(0, Integer::sum);

        Double media = numeros.stream()
                .mapToInt(Integer::intValue)    // converte para IntStream
                .average()                      // retorna OptionalDouble
                .orElse(0.0);             // valor default caso lista vazia

        System.out.println("Soma = " + soma);
        System.out.println("Média = " + media);
    }

    private static void exercicio4() {
        //  Criar uma List<List<Integer>> e usar flatMap para transformar em uma única lista de inteiros ordenados.

        System.out.println("----- Exercício 4 -----");

        List<List<Integer>> listaDeListas = Arrays.asList(
                Arrays.asList(3, 5, 1),
                Arrays.asList(4, 2),
                Arrays.asList(9, 7, 8)
        );

        List<Integer> resultado = listaDeListas.stream()
                .flatMap(List::stream)      // transforma cada List<Integer> em Stream<Integer>
                .sorted()
                .collect(Collectors.toList());

        System.out.println(resultado);
    }

    private static void testeParallelStream() {
        System.out.println("----- Parallel Stream -----");

        List<String> palavras = Arrays.asList("java", "stream", "api", "lambda", "paralelo", "filter");

        palavras.parallelStream()
                .forEach(p -> System.out.println(Thread.currentThread() + " - " + p));

        palavras.stream()
                .forEach(p -> System.out.println(Thread.currentThread() + " - " + p));
    }

}