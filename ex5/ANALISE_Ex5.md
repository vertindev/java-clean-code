# Exercício 5 - Separação em Camadas

A solução implementada separa o sistema em três camadas bem definidas: Interface, Controle e Serviço/Modelo.

A camada de Interface é representada pela interface InterfaceUsuario, que tem métodos para exibir mensagens e erros. Isso abstrai a apresentação e permite múltiplas implementações.

A camada de Controle é representada pela classe ControleBancario. Ela orquestra o fluxo das operações e trata os erros de forma amigável para o usuário. Separa completamente as preocupações da interface.

A camada de Serviço é a classe ServicoBancario, que contém toda a lógica de negócio complexa. Ela não tem acoplamento com a interface do usuário e é fácil de testar.

A camada de Modelo é a classe Conta, que encapsula os dados e comportamentos básicos. Ela valida estados internos e é reutilizável em outros contextos.

Os benefícios dessa separação são claros. O modelo fica independente e reutilizável. O serviço contém apenas lógica de negócio, sem preocupações de apresentação. A interface pode ser implementada de diferentes formas sem afetar o resto do sistema. E o controle orquestra tudo, tratando erros de forma apropriada.

Essa arquitetura em camadas segue o padrão MVC e facilita muito a manutenção e evolução do código.
