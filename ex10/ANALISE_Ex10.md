# Exercício 10 - Tratamento Claro de Erros

O problema identificado é que o código original tem falha silenciosa. O método processar usa toUpperCase diretamente sem verificar se dado é null. Se dado for null, uma NullPointerException é lançada, o programa pode quebrar, o debugging fica difícil, e a experiência do usuário fica ruim.

A solução implementa tratamento explícito. As validações incluem verificação de null onde lançamos IllegalArgumentException com mensagem clara. Verificação de vazio onde também lançamos IllegalArgumentException. E tratamento de erro visível onde capturamos exceções e exibimos mensagens claras no stderr.

Os benefícios são falhas visíveis onde erros não passam despercebidos, feedback claro onde usuário ou desenvolvedor sabe o que aconteceu, robustez onde o sistema não quebra silenciosamente, debugging facilitado com mensagens de erro úteis, e boa experiência do usuário com comportamento previsível.
