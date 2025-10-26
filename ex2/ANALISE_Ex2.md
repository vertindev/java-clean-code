# Exercício 2 - Análise: Falhas nos Objetivos de Alta Qualidade

Existem quatro objetivos principais para garantir que o código tenha alta qualidade:

1. Legibilidade - Fácil de ler e entender
2. Redução de duplicação - DRY (Don't Repeat Yourself)
3. Facilidade de modificação - Baixo acoplamento, alta coesão
4. Eficácia na comunicação - Intenção clara através do código

O código da classe Processador falha em todos os quatro objetivos de qualidade.

Primeiro, falha na legibilidade. O nome do parâmetro dado é muito genérico e não expressa o tipo de dado esperado. O número mágico 10 aparece sem explicação de por que esse valor foi escolhido. A estrutura de condicionais aninhadas dificulta a leitura. A lógica de validação está misturada com a lógica de negócio. O resultado é que você precisa fazer um esforço mental para entender o que o código faz.

Segundo, falha na redução de duplicação. As strings literais ficam repetidas pelas mensagens, o padrão de validação não pode ser reutilizado, e se outros métodos precisarem validar strings, a lógica vai ser duplicada. Mudanças em mensagens ou validações vão exigir buscar e substituir em vários lugares.

Terceiro, falha na facilidade de modificação. As validações estão hardcoded, então mudar a regra de maior que 10 exige editar o código. Está acoplado ao System.out, então é impossível mudar o destino da saída. Mistura responsabilidades de validação, processamento e saída. Não tem método de retorno ou notificação de erro estruturado. Cada mudança de requisito vai desencadear modificações em vários pontos.

Por fim, falha na eficácia de comunicação. Não comunica claramente qual é a regra de negócio, ou seja, o que é um dado válido. As mensagens de erro são vagas e não explicam por que algo foi considerado inválido. O método processar não revela o que ele realmente faz. Não tem documentação ou comentários que expliquem a intenção. Novos desenvolvedores vão ter que descobrir a lógica através de tentativa e erro ou fazendo perguntas.
