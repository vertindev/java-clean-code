# Exercício 11 - Sinalização Explícita de Erros

O código original tem retorno boolean limitado. O método validar retorna apenas true ou false, sem informar o motivo da falha. O caller não sabe como corrigir, o que dificulta o debugging. Também tem falhas silenciosas onde NullPointerException é lançada se cpf for null, e não trata entrada inválida de forma amigável.

A solução usa o padrão Resultado com classes de resposta. As vantagens sobre boolean são informação rica onde retorna não apenas se, mas por quê. Type safety onde o compilador força tratamento adequado. Extensível onde fica fácil adicionar mais informações. E self-documenting onde a API fica clara sobre retornos possíveis.

A implementação permite que você use o resultado de forma clara. Você chama validar e obtém um ResultadoValidacao. Se for válido, processa. Se não, exibe o motivo específico.

A comparação mostra que antes você só tinha true ou false sem saber por que falhou. Depois você sabe exatamente por que falhou e pode registrar no log ou mostrar ao usuário de forma apropriada.

Os benefícios são debugging facilitado com mensagens de erro específicas, melhor experiência do usuário com feedback claro sobre como corrigir, manutenibilidade com código mais expressivo e fácil de entender, e robustez com tratamento consistente de erros.
