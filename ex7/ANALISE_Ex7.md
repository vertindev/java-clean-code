# Exercício 7 - Contratos Explícitos e Validações

O código original permite problemas sérios que comprometem a integridade dos dados. Primeiro, permite depósitos negativos. Você pode depositar valores negativos e o saldo fica negativo. Segundo, permite saques superiores ao saldo, também deixando o saldo negativo. Terceiro, permite estados inválidos como saldo negativo, conta com titular null ou vazio, e saldo inicial negativo. Quarto, não tem contratos explícitos. Os métodos não comunicam suas pré-condições, o comportamento fica indefinido em casos inválidos, e não há feedback sobre o motivo da falha.

O impacto disso na manutenibilidade é que bugs ficam difíceis de rastrear e o comportamento fica imprevisível. Na robustez, o sistema fica vulnerável a dados inválidos e há violação de regras de negócio.

A solução usou Design by Contract. As validações implementadas incluem verificação no construtor para garantir que o titular não pode ser vazio ou null, e que o saldo inicial não pode ser negativo. Nos depósitos, verificamos que o valor deve ser positivo e mostramos mensagem clara sobre o erro. Nos saques, verificamos que o valor deve ser positivo, que o saldo deve ser suficiente, e mostramos mensagem com detalhes incluindo saldo atual versus solicitado.

Os benefícios são contratos explícitos, onde métodos comunicam claramente suas expectativas. Falhas visíveis, onde erros são detectados cedo e não silenciosamente. Mensagens úteis, onde desenvolvedores sabem exatamente o que está errado. E estados válidos garantidos, onde é impossível criar conta ou transação inválida.
