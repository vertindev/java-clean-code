# Exercício 1 - Análise de Problemas Estruturais

Este código apresenta três problemas estruturais principais que afetam a qualidade e manutenibilidade do sistema.

Primeiro, temos o uso de listas paralelas. O código usa duas listas separadas, uma de contas e outra de valores, que precisam ficar sincronizadas o tempo todo. Isso é problemático porque quando você remove uma conta de uma lista pode esquecer de remover da outra, criando inconsistência nos dados. É uma violação do princípio DRY e dificulta muito a manutenção. Além disso, reduz a coesão do código já que dados relacionados ficam logicamente separados. O impacto prático disso é o surgimento de erros sutis que são difíceis de rastrear.

O segundo problema é a ausência total de validações. O código não verifica se os valores são negativos, se as contas existem, ou se a lista está vazia antes de processar. Por exemplo, o método processarPagamentos pode criar saldos negativos sem nenhuma verificação. Isso permite que estados inconsistentes do domínio existam, tornando o comportamento do sistema imprevisível em situações extremas. Debugging fica muito mais difícil quando você não tem validações. O impacto disso aparece na forma de bugs em produção que são difíceis de reproduzir.

O terceiro problema é o acoplamento com uma saída específica. O método gerarRelatorio usa diretamente System.out.println, o que torna impossível usar essa lógica em outros contextos como escrever em arquivo, exibir em interface gráfica, ou retornar via API. Além disso, dificulta muito os testes unitários porque você precisa mockar o System.out. Isso também viola princípios de arquitetura como Inversão de Dependência e Responsabilidade Única, já que a classe está fazendo tanto a lógica de negócio quanto a apresentação. Mudanças nos requisitos de saída exigem modificar código que já estava funcionando.

Em resumo, código de baixa qualidade tem impactos diretos no custo de manutenção, na velocidade de desenvolvimento de novas funcionalidades, na taxa de defeitos em produção, e na satisfação da equipe e dos stakeholders.
