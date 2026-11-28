# Sistema de Gerenciamento de Abrigos e Resgates de Animais

Trabalho final da disciplina - Programação Orientada a Objetos (2026.2)
Universidade Federal do Ceará - Campus Crateús
Professor: Alan Lopes Melo

## Autor

- Rodrigo Macedo Amancio 
- Repositório: [gerenciamento-abrigo-animais](https://github.com/rodrigoafk/gerenciamento-abrigo-animais)

## Sobre o sistema

Aplicação em Java feita para rodar via terminal, simulando o gerenciamento de um abrigo de animais resgatados. É possível cadastrar usuários, registrar animais, acompanhar atendimentos médicos, gerenciar pedidos de adoção, agendar eventos e emitir relatórios básicos.

Como não usa banco de dados, tudo fica salvo em listas na memória enquanto o programa estiver rodando. Logo ao iniciar, o sistema pede a data atual para calcular a validade das vacinas.

## Como executar

É necessário ter o JDK instalado (versão 8 ou superior).

Abra o projeto em uma IDE, como IntelliJ IDEA, Eclipse ou NetBeans, e execute a classe principal.Main.

## Perfis de acesso

Qualquer pessoa pode criar uma conta na tela inicial escolhendo um dos quatro perfis:

- Administrador: cadastra, edita e remove animais, avalia pedidos de adoção (aprova, rejeita ou registra devolução), gerencia usuários, agenda atividades, envia avisos gerais e gera relatórios.
- Veterinário: registra vacinas, consultas, medicamentos e cirurgias, atualiza o estado de saúde dos animais e consulta o histórico médico.
- Voluntário: consulta os animais disponíveis, assume o acompanhamento de algum animal, se inscreve nas atividades do abrigo e vê seu histórico de participações.
- Adotante: visualiza os animais disponíveis (com busca e filtros), faz solicitações de adoção e acompanha o status dos pedidos.

## Organização dos pacotes

- entidades: classes base do sistema (Usuario e suas subclasses, Animal, RegistroMedico e suas subclasses, SolicitacaoAdocao, Atividade, Data) e a interface Notificavel.
- enums: tipos fixos usados no sistema (Especie, Porte, EstadoSaude, StatusAdocao, StatusSolicitacao e TipoAtividade).
- excecoes: exceções personalizadas criadas para validar entradas e barrar ações inválidas nas regras de negócio.
- gestao: classes que guardam as listas estáticas e concentram a lógica do sistema (GestaoAnimais, GestaoAdocoes, GestaoUsuarios, GestaoRegistrosMedicos e GestaoAtividades).
- menus: menus de console separados por perfil de usuário e utilitários de entrada (MenuInicial, MenuComum, MenuAdministradorAbrigo, MenuVeterinario, MenuVoluntario e MenuAdotante).
- principal: onde fica a classe Main que inicia o programa.

## Aplicações de POO

- Herança e classes abstratas: Usuario e RegistroMedico servem de base para os perfis de usuário e tipos de atendimento médico, evitando repetição de atributos e métodos comuns.
- Polimorfismo: cada tipo de usuário implementa seu próprio menu e sua própria regra de quais animais pode visualizar (exibirMenu e getListaAnimaisVisiveis). Nos registros médicos, o método getResumo muda conforme o tipo de atendimento (vacina, consulta, medicamento ou cirurgia).
- Interface: Usuario implementa Notificavel para padronizar o envio e a leitura de notificações.
- Encapsulamento: os atributos são privados e os getters que devolvem listas (como histórico médico, notificações e listas gerais) retornam cópias para evitar alterações diretas de fora da classe.
- Estáticos e constantes: as classes de gestão usam listas e métodos estáticos para compartilhar os dados entre os menus, além de contadores para gerar IDs e constantes como Animal.MESES_DO_ANO e GestaoUsuarios.NUMERO_DIGITOS_CPF.
- Exceções: além de validar CPF, senha e buscas, as exceções controlam as regras de negócio do abrigo.

## Regras de negócio implementadas

1. Animais que já foram adotados não podem ser excluídos do sistema (validado em GestaoAnimais.removerAnimal).
2. Não é possível registrar duas vacinas no mesmo animal na mesma data (GestaoRegistrosMedicos.verificarVacinaDuplicada).
3. Tentar adotar um animal já adotado ou em tratamento crítico dispara exceção (GestaoAdocoes.solicitarAdocao).
4. Apenas usuários com perfil de veterinário conseguem registrar atendimentos ou alterar o estado de saúde (GestaoRegistrosMedicos.usuarioPossuiAutorizacao).
5. Apenas administradores podem aprovar ou rejeitar pedidos de adoção (GestaoAdocoes.avaliarSolicitacao).
6. Animais em tratamento crítico ficam ocultos na listagem de adoção e bloqueados para solicitação (GestaoAnimais.animaisDisponiveis).

