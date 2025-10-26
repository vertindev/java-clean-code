# Exercício 3 - Análise e Solução

O código original do carrinho de compras apresenta vários problemas estruturais que afetam a qualidade e manutenibilidade.

O primeiro problema são as listas paralelas. O código usa três listas separadas, uma para produtos, outra para preços, e outra para quantidades. Essas listas precisam ficar sincronizadas o tempo todo. Isso cria um risco muito alto de inconsistência quando operações não são atômicas. Além disso, viola a coesão porque dados relacionados ficam separados.

O segundo problema é a ausência de abstração adequada. Não existe nenhuma classe que represente o conceito de item do carrinho. Isso torna o código procedural em um contexto orientado a objetos. Fica muito difícil adicionar novos atributos a um item, como desconto ou categoria.

O terceiro problema é o acoplamento com output específico. O método calcularTotal mistura a lógica de negócio, que é o cálculo, com a apresentação usando System.out.println. Isso torna impossível reutilizar para outros contextos como arquivo, API ou interface gráfica. Viola o princípio de responsabilidade única.

O quarto problema é a falta de validações. O código permite preços negativos, quantidades zero ou negativas, e produtos com nome vazio ou null. Estados inválidos podem causar comportamento indefinido.

O impacto disso na manutenibilidade é significativo. Fica difícil adicionar novos atributos a um item, como desconto ou observações. É arriscado remover itens porque pode quebrar a sincronização das listas. É propenso a bugs sutis que são difíceis de rastrear. Os testes ficam complexos porque você precisa garantir sincronização de múltiplas estruturas.

Na extensibilidade, fica impossível exportar para diferentes formatos sem duplicar código. É difícil adicionar regras de negócio como desconto por quantidade ou frete. O código fica muito específico para um contexto, limitando o reuso.

A solução implementada segue uma arquitetura bem estruturada. A classe ItemCarrinho é o modelo de domínio que representa uma entidade. Ela agrupa dados relacionados em um único objeto, tem validações no construtor seguindo Design by Contract, tem um método getSubtotal que encapsula a lógica de cálculo, e é imutável com dados finais.

A separação de responsabilidades ficou clara. A classe CarrinhoDeCompras gerencia a coleção e os cálculos. A classe ItemCarrinho representa a entidade de negócio. A interface Presenter abstrai a saída. Cada classe tem uma responsabilidade única e clara.

Implementamos inversão de dependência, onde CarrinhoDeCompras depende de uma abstração chamada Presenter. Isso permite diferentes implementações como console, arquivo, gráfico ou API. Também facilita testes usando mock de Presenter.

Criamos funções pequenas e coesas. O método getSubtotal calcula o subtotal de um item. O calcularTotal soma todos os subtotais. O adicionarProduto cria e adiciona um item validado. Cada método tem propósito claro e único.

A API ficou clara. Os métodos públicos expõem apenas o necessário. Não há vazamento de implementação das listas internas. Fazemos cópia defensiva no getItens. Temos métodos auxiliares como estaVazio e getQuantidadeItens.

Os benefícios dessa solução são muitos. A legibilidade melhorou, o código ficou expressivo e lê-se como inglês. A modularidade permite componentes reutilizáveis e independentes. O ItemCarrinho pode ser usado em outros contextos. A testabilidade melhorou porque cada componente pode ser testado isoladamente. A extensibilidade permite adicionar facilmente novos tipos de Presenter. A robustez aumentou porque as validações impedem estados inválidos. E a manutenibilidade melhorou porque mudanças ficam isoladas com baixo acoplamento.
