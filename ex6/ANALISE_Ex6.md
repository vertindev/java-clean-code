# Exercício 6 - Funções Pequenas e Coesas

O código original tem um método que faz múltiplas coisas ao mesmo tempo. Ele imprime o cabeçalho, imprime as linhas de dados, imprime o rodapé, e ainda formata as linhas. Isso dificulta muito a reutilização porque você não consegue reutilizar apenas a formatação de linha, ou apenas o cabeçalho. Mudanças em formatação exigem modificar o método inteiro. Também dificulta os testes porque fica difícil testar apenas a formatação isoladamente, e fazer mock do System.out é trabalhoso.

A solução foi dividir tudo em métodos pequenos com propósito único. Isso traz vários benefícios. Primeiro, a reutilização melhorou. Agora você pode usar formatarLinhaCliente em outros contextos, e pode reutilizar imprimirCabecalho em relatórios diferentes.

Segundo, a testabilidade melhorou. Cada método pode ser testado isoladamente. Você pode testar apenas a formatação, ou apenas o cabeçalho. Não precisa mockar o System.out para testes unitários.

Terceiro, a legibilidade melhorou. O código agora lê-se como frases em inglês. Você tem um método principal que chama imprimirCabecalho, imprimirLinhas, e imprimirRodape. Fica muito claro o que está acontecendo.

Quarto, a manutenibilidade melhorou. Mudanças ficam isoladas. Se você quer mudar a formatação de linha, edita apenas o método formatarLinhaCliente. Se quer mudar o cabeçalho, edita apenas o imprimirCabecalho.

Os princípios aplicados foram Single Responsibility, onde cada método faz uma coisa. DRY, onde a separação evita duplicação futura. Clean Code, com código autoexplicativo. E testabilidade, onde fica fácil isolar e testar cada parte.
