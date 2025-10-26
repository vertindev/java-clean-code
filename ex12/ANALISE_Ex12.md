# Exercício 12 - Tratamento de Erros com Exceções

O código original tem erros silenciosos. O código apenas imprime mensagem mas continua execução normalmente. O caller não sabe que falhou, o que é uma violação de contrato implícito. Também tem falta de controle de fluxo onde o caller continua assumindo que pagamento foi processado. E NullPointerException possível se metodo for null.

A solução usa exceções personalizadas. Os benefícios incluem comunicação clara que diz exatamente o que está errado e o que era esperado. Controle de fluxo explícito onde o caller sabe claramente quando falhou. Forçar tratamento onde o caller é obrigado a considerar cenários de erro. E type safety com tipo específico de exceção.

A comparação mostra que exceção customizada é muito superior a mensagem de erro. Com mensagem de erro o caller não sabe que falhou, não é forçado a tratar, a informação é limitada, não tem type safety, e não controla o fluxo. Com exceção customizada o caller sabe que falhou, é forçado a tratar, tem informação rica, tem type safety, e controla o fluxo.

Os princípios aplicados são fail fast onde falha logo e de forma visível, contratos explícitos onde método deixa claro quando pode falhar, separação de responsabilidades onde lógica de erro está separada da lógica de sucesso, e comunicação clara com mensagens de erro específicas e úteis.
