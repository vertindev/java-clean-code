# Exercício 4 - Análise e Solução

O código original mistura várias responsabilidades em uma única classe, o que dificulta a manutenção e extensão do sistema.

O primeiro problema são as listas paralelas. O código usa duas listas, uma de livros e outra de disponibilidade, que precisam ficar sincronizadas. Isso sempre cria risco de inconsistência de dados.

O segundo problema é a ausência de uma abstração para representar um livro. Sem uma entidade Livro, toda a lógica de disponibilidade fica espalhada na classe de controle. Quando você precisar adicionar novos atributos como ISBN, autor ou categoria, vai ter que mexer em vários lugares.

O terceiro problema é que a classe SistemaBiblioteca faz tudo: gerencia a coleção, busca livros, controla empréstimos, controla devoluções e ainda imprime saída. Isso viola o princípio de responsabilidade única.

O quarto problema é o acoplamento com a saída. O código usa System.out.println misturado com a lógica de negócio, o que dificulta reutilizar esse código em outros contextos.

Por último, faltam validações explícitas. O código não detecta se alguém tenta emprestar um livro já emprestado, ou se tenta devolver um livro que já está disponível.

A solução foi separar em duas classes específicas. A classe Livro é uma entidade de domínio que representa um livro e gerencia seu próprio estado. Isso encapsula a lógica de disponibilidade, previne estados inválidos, é reutilizável em outros contextos e fácil de testar isoladamente.

A classe Biblioteca é um serviço que gerencia a coleção e as operações de empréstimo. Tem busca centralizada e reutilizável, não fica acoplada a uma saída específica, e foca na lógica de negócio.

Em resumo, ao invés de ter uma classe fazendo tudo, agora temos cada classe com uma responsabilidade bem definida.
