package menus;

import entidades.*;
import enums.*;
import excecoes.*;
import gestao.GestaoAdocoes;
import gestao.GestaoAnimais;
import gestao.GestaoAtividades;
import gestao.GestaoUsuarios;

import java.util.ArrayList;

public class MenuAdministradorAbrigo {

    public static void menuCadastrarAnimal(AdministradorAbrigo administradorAbrigo) {
        try {
            System.out.print("Nome do animal: ");
            String nome = MenuComum.scanner.nextLine();
            Especie especie = MenuComum.menuEscolherEspecie();
            System.out.println("Raça do animal: ");
            String raca = MenuComum.scanner.nextLine();
            int idade = MenuComum.menuCadastrarIdade();
            Porte porte = MenuComum.menuEscolherPorte();
            EstadoSaude estadoSaude = MenuComum.menuEscolherEstadoSaude();
            System.out.println("Data de resgate: ");
            Data dataResgate = MenuComum.lerData();
            StatusAdocao statusAdocao = StatusAdocao.DISPONIVEL;
            Animal animal = new Animal(nome, especie, raca, idade, porte, estadoSaude, dataResgate, statusAdocao);
            GestaoAnimais.cadastrarAnimal(administradorAbrigo, animal);
        } catch (UsuarioNaoPossuiAutorizacaoException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }

    public static void menuEditarDadosAnimal(AdministradorAbrigo administradorAbrigo, ArrayList<Animal> animaisVisiveis) {
        Animal animal = MenuComum.selecionarAnimalPorId(animaisVisiveis);
        if (animal == null) return;

        int option = -1;
        do {
            System.out.println("==================== EDITAR DADOS DO ANIMAL ====================");
            System.out.println("| Selecione uma opção:                                         |");
            System.out.println("| 1 - Editar NOME                                              |");
            System.out.println("| 2 - Editar RAÇA                                              |");
            System.out.println("| 3 - Editar PORTE                                             |");
            System.out.println("| 0 - Voltar                                                   |");
            System.out.println("================================================================");
            System.out.print("| => ");
            option = MenuComum.scanner.nextInt();
            MenuComum.scanner.nextLine();
        } while (option < 0 || option > 3);

        if (option == 0) return;

        if (option == 1) {
            System.out.print("Informe o nome do animal: ");
            String nome = MenuComum.scanner.nextLine();
            animal.setNome(nome);
        } else if (option == 2) {
            System.out.print("Informe a raça do animal: ");
            String raca = MenuComum.scanner.nextLine();
            animal.setRaca(raca);
        } else if (option == 3) {
            Porte porte = MenuComum.menuEscolherPorte();
            animal.setPorte(porte);
        }
        System.out.println("Dado atualizado com sucesso!");
    }

    public static void menuRemoverAnimal(AdministradorAbrigo administradorAbrigo, ArrayList<Animal> animaisVisiveis) {
        Animal animal = MenuComum.selecionarAnimalPorId(animaisVisiveis);
        if (animal == null) return;


        int option = -1;
        do {
            System.out.println("==================== REMOVER ANIMAL ====================");
            System.out.println("| Essa ação não poderá ser desfeita, deseja continuar? |");
            System.out.println("| Selecione uma opção:                                 |");
            System.out.println("| 1 - SIM                                              |");
            System.out.println("| 2 - NÃO                                              |");
            System.out.println("========================================================");
            option = MenuComum.scanner.nextInt();
            MenuComum.scanner.nextLine();
        } while (option != 1 && option != 2);

        if (option == 1) {
            try {
                GestaoAnimais.removerAnimal(animal);
                System.out.println("Operação concluída com sucesso!");
            } catch (AnimalNaoPodeSerRemovidoException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Operação cancelada com sucesso!");
        }

    }

    public static void menuGerenciarUsuarios(AdministradorAbrigo administradorAbrigo) {
        int option = -1;
        do {
            System.out.println("==================== GERENCIAR USUÁRIOS ====================");
            System.out.println("| Selecione uma opção:                                    |");
            System.out.println("| 1 - Listar todos os usuários disponíveis                |");
            System.out.println("| 2 - Buscar um usuário pelo CPF                          |");
            System.out.println("| 3 - Remover um usuário do sistema                       |");
            System.out.println("| 0 - Voltar                                              |");
            System.out.println("===========================================================");
            System.out.print("| => ");
            option = MenuComum.scanner.nextInt();
            MenuComum.scanner.nextLine();
        } while (option < 0 || option > 3);

        ArrayList<Animal> animaisVisiveis = administradorAbrigo.getListaAnimaisVisiveis();

        switch (option) {
            case 1:
                GestaoUsuarios.imprimirTodosUsuarios();
                break;
            case 2:
                try {
                    String cpf = MenuComum.lerUmCpf();
                    GestaoUsuarios.imprimirUmUsuario(cpf);
                } catch (UsuarioNaoEncontradoException e) {
                    System.out.println(e.getMessage());
                }
                break;
            case 3:
                menuRemoverUsuario(administradorAbrigo.getCpf());
                break;
        }
    }

    public static void menuRemoverUsuario(String cpfAdministrador) {
        String cpf = MenuComum.lerUmCpf();

        Usuario usu = null;
        try {
            usu = GestaoUsuarios.imprimirUmUsuario(cpf);
        } catch (UsuarioNaoEncontradoException e) {
            System.out.println(e.getMessage());
            return;
        }

        int option = -1;
        do {
            System.out.println("==================== REMOVER USUÁRIO ====================");
            System.out.println("| Essa ação não poderá ser desfeita, deseja continuar?  |");
            System.out.println("| Selecione uma opção:                                  |");
            System.out.println("| 1 - SIM                                               |");
            System.out.println("| 2 - NÃO                                               |");
            System.out.println("=========================================================");
            option = MenuComum.scanner.nextInt();
            MenuComum.scanner.nextLine();
        } while (option != 1 && option != 2);

        if (option == 1) {
            try {
                GestaoUsuarios.removerUsuario(usu, cpfAdministrador);
                System.out.println("Operação concluída com sucesso!");
            } catch (UsuarioNaoPodeSerDeletadoException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Operação cancelada com sucesso!");
        }
    }

    public static void menuGerenciarAnimais(AdministradorAbrigo administradorAbrigo) {
        int option = -1;
        do {
            System.out.println("==================== GERENCIAR ANIMAIS ====================");
            System.out.println("| Selecione uma opção:                                    |");
            System.out.println("| 1 - Cadastrar animal resgatado                          |");
            System.out.println("| 2 - Visualizar todos os animais                         |");
            System.out.println("| 3 - Buscar animais                                      |");
            System.out.println("| 4 - Filtrar animais                                     |");
            System.out.println("| 5 - Editar animal                                       |");
            System.out.println("| 6 - Remover animal                                      |");
            System.out.println("| 0 - Voltar                                              |");
            System.out.println("===========================================================");
            System.out.print("| => ");
            option = MenuComum.scanner.nextInt();
            MenuComum.scanner.nextLine();
        } while (option < 0 || option > 6);

        ArrayList<Animal> animaisVisiveis = administradorAbrigo.getListaAnimaisVisiveis();

        switch (option) {
            case 1:
                menuCadastrarAnimal(administradorAbrigo);
                break;
            case 2:
                GestaoAnimais.imprimirAnimaisLista(animaisVisiveis);
                break;
            case 3:
                MenuComum.menuBuscarAnimais(animaisVisiveis);
                break;
            case 4:
                MenuComum.menuFiltrarAnimais(animaisVisiveis);
                break;
            case 5:
                menuEditarDadosAnimal(administradorAbrigo, animaisVisiveis);
                break;
            case 6:
                menuRemoverAnimal(administradorAbrigo, animaisVisiveis);
                break;
        }
    }

    public static void menuAvaliarSolicitacaoPorId(AdministradorAbrigo administradorAbrigo) {
        int option = -1;
        System.out.print("Informe o ID da solicitação: ");
        String id = MenuComum.scanner.nextLine();
        SolicitacaoAdocao solicitacaoAdocao = GestaoAdocoes.getSolicitacaoPorId(id, administradorAbrigo);
        System.out.println(solicitacaoAdocao.getResumo());
        do {
            System.out.println("==================== AVALIAR SOLICITAÇÃO =====================");
            System.out.println("| Selecione uma opção:                                       |");
            System.out.println("| 1 - APROVAR                                                |");
            System.out.println("| 2 - REJEITAR                                               |");
            System.out.println("==============================================================");
            System.out.print("| => ");
            option = MenuComum.scanner.nextInt();
            MenuComum.scanner.nextLine();

        } while (option != 1 && option != 2);

        if (option == 1) {
            GestaoAdocoes.avaliarSolicitacao(administradorAbrigo, id, true);
        } else {
            GestaoAdocoes.avaliarSolicitacao(administradorAbrigo, id, false);
        }
        System.out.println("Solicitação avaliada com sucesso!");
    }

    public static void menuRegistrarDevolucao(AdministradorAbrigo administradorAbrigo) {
        int option = -1;
        System.out.print("Informe o ID da solicitação: ");
        String id = MenuComum.scanner.nextLine();
        SolicitacaoAdocao solicitacaoAdocao = GestaoAdocoes.getSolicitacaoPorId(id, administradorAbrigo);
        System.out.println(solicitacaoAdocao.getResumo());
        System.out.print("Motivo da devolução: ");
        String observacao = MenuComum.scanner.nextLine();
        do {
            System.out.println("==================== REGISTRAR DEVOLUÇÃO =====================");
            System.out.println("| Selecione uma opção:                                       |");
            System.out.println("| 1 - SIM                                                    |");
            System.out.println("| 2 - NÃO                                                    |");
            System.out.println("==============================================================");
            System.out.print("| => ");
            option = MenuComum.scanner.nextInt();
            MenuComum.scanner.nextLine();

        } while (option != 1 && option != 2);

        if (option == 1) {
            GestaoAdocoes.registrarDevolucao(administradorAbrigo, solicitacaoAdocao, observacao);
            System.out.println("Devolução registrada com sucesso!");
        } else {
            System.out.println("Operação cancelada!");
        }
    }

    public static void menuAgendarAtividade(AdministradorAbrigo administradorAbrigo) {
        int option = -1;
        do {
            System.out.println("====================== AGENDAR ATIVIDADE ======================");
            System.out.println("| Informe o tipo da atividade:                                |");
            System.out.println("| Selecione uma opção:                                        |");
            System.out.println("| 1 - Mutirão de Limpeza                                      |");
            System.out.println("| 2 - Campanha de Vacinação                                   |");
            System.out.println("| 3 - Feira de Adoção                                         |");
            System.out.println("| 4 - Evento Beneficente                                      |");
            System.out.println("================================================================");
            option = MenuComum.scanner.nextInt();
            MenuComum.scanner.nextLine();
        } while (option < 1 || option > 4);

        try {

            System.out.print("Informe o nome do evento: ");
            String nome = MenuComum.scanner.nextLine();
            System.out.println("Informe a data do evento: ");
            Data dataEvento = MenuComum.lerData();
            TipoAtividade tipo;

            if (option == 1) tipo = TipoAtividade.MUTIRAO_LIMPEZA;
            else if (option == 2) tipo = TipoAtividade.CAMPANHA_VACINACAO;
            else if (option == 3) tipo = TipoAtividade.FEIRA_ADOCAO;
            else tipo = TipoAtividade.EVENTO_BENEFICENTE;

            GestaoAtividades.cadastrarAtividade(administradorAbrigo, nome, tipo, dataEvento);
            System.out.printf("Atividade agendada com sucesso para o dia %s.\n", dataEvento);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Ocorreu um erro desconhecido. ");
        }


    }

    public static void menuGerenciarAdocoes(AdministradorAbrigo administradorAbrigo) {
        int option = -1;
        do {

            do {
                System.out.println("==================== GERENCIAR ADOÇÕES ====================");
                System.out.println("| Selecione uma opção:                                    |");
                System.out.println("| 1 - Listar todo o histórico de solicitações de adoção   |");
                System.out.println("| 2 - Listar as solicitações de adoção pendentes          |");
                System.out.println("| 3 - Avaliar uma solicitação                             |");
                System.out.println("| 4 - Registrar a devolução de um animal                  |");
                System.out.println("| 0 - Voltar                                              |");
                System.out.println("===========================================================");
                System.out.print("| => ");
                option = MenuComum.scanner.nextInt();
                MenuComum.scanner.nextLine();
            } while (option < 0 || option > 4);

            try {
                switch (option) {
                    case 1:
                        GestaoAdocoes.imprimirSolicitacoes(administradorAbrigo);
                        break;
                    case 2:
                        ArrayList<SolicitacaoAdocao> pendentes = GestaoAdocoes.getSolicitacoesPendentes(administradorAbrigo);
                        for (SolicitacaoAdocao solicitacao : pendentes) {
                            System.out.println(solicitacao.getResumo());
                        }
                        break;
                    case 3:
                        menuAvaliarSolicitacaoPorId(administradorAbrigo);
                        break;
                    case 4:
                        menuRegistrarDevolucao(administradorAbrigo);
                        break;
                }
            } catch (UsuarioNaoPossuiAutorizacaoException e) {
                System.out.println(e.getMessage());
            } catch (SolicitacaoJaAvaliadaException e) {
                System.out.println(e.getMessage());
            } catch (SolicitacaoNaoEncontradaException e) {
                System.out.println(e.getMessage());
            } catch (NaoHaSolicitacoesPendentesException e) {
                System.out.println(e.getMessage());
            } catch (SolicitacaoNaoFoiAprovadaException e) {
                System.out.println(e.getMessage());
            } catch (AnimalIndisponivelException e) {
                System.out.println(e.getMessage());
            } catch (RuntimeException e) {
                System.out.println("Ocorreu um erro desconhecido.");
            }

        } while ((option != 0));
    }

    public static void menuEmitirRelatorios(AdministradorAbrigo administradorAbrigo) {
        int option = -1;
        do {

            do {
                System.out.println("==================== EMITIR RELATÓRIOS ====================");
                System.out.println("| Selecione uma opção:                                    |");
                System.out.println("| 1 - Quantidade de animais resgatados                    |");
                System.out.println("| 2 - Quantidade de adoções realizadas                    |");
                System.out.println("| 3 - Espécies mais resgatadas                            |");
                System.out.println("| 4 - Taxa de adoção mensal                               |");
                System.out.println("| 5 - Número de voluntários ativos                        |");
                System.out.println("| 6 - Relatório de animais em tratamento                  |");
                System.out.println("| 0 - Voltar                                              |");
                System.out.println("===========================================================");
                System.out.print("| => ");
                option = MenuComum.scanner.nextInt();
                MenuComum.scanner.nextLine();
            } while (option < 0 || option > 6);

            switch (option) {
                case 1:
                    System.out.println(GestaoAnimais.emitirRelatorioTotalAnimaisResgatados());
                    break;
                case 2:
                    System.out.println(GestaoAdocoes.emitirRelatorioQuantidadeAdocoes());
                    break;
                case 3:
                    System.out.println(GestaoAnimais.emitirRelatorioEspeciesResgatadas());
                    break;
                case 4:
                    System.out.println("Informe o mês: (1 - 12)");
                    int mes = MenuComum.scanner.nextInt();
                    System.out.println("Informe o ano: ");
                    int ano = MenuComum.scanner.nextInt();
                    MenuComum.scanner.nextLine();
                    if ((mes < 1 || mes > 12) || (ano < 1926 || ano > 2050)) {
                        System.out.println("Data inválida.");
                        break;
                    }
                    System.out.println(GestaoAdocoes.emitirRelatorioTaxaAdocaoMensal(mes, ano));
                    break;
                case 5:
                    System.out.println(GestaoUsuarios.emitirRelatorioVoluntariosAtivos());
                    break;
                case 6:
                    System.out.println(GestaoAnimais.emitirRelatorioSaudeAnimais());
                    break;
            }
        } while (option != 0);
    }

    public static void exibirMenuAdministradorAbrigo(AdministradorAbrigo administradorAbrigo) {
        int option = -1;
        do {
            do {
                System.out.println("==================== MENU PRINCIPAL ====================");
                System.out.println("| Selecione uma opção:                                 |");
                System.out.println("| 1 - Gerenciar animais                                |");
                System.out.println("| 2 - Gerenciar adoções                                |");
                System.out.println("| 3 - Gerenciar usuários                               |");
                System.out.println("| 4 - Agendar atividade                                |");
                System.out.println("| 5 - Emitir relatórios e estatísticas                 |");
                System.out.println("| 6 - Enviar aviso geral                               |");
                System.out.println("| 7 - Visualizar notificações                          |");
                System.out.println("| 0 - Logout                                           |");
                System.out.println("========================================================");
                System.out.print("| => ");
                option = MenuComum.scanner.nextInt();
                MenuComum.scanner.nextLine();
            } while (option < 0 || option > 7);

            ArrayList<Animal> animaisVisiveis = administradorAbrigo.getListaAnimaisVisiveis();

            switch (option) {
                case 1:
                    menuGerenciarAnimais(administradorAbrigo);
                    break;
                case 2:
                    menuGerenciarAdocoes(administradorAbrigo);
                    break;
                case 3:
                    menuGerenciarUsuarios(administradorAbrigo);
                    break;
                case 4:
                    menuAgendarAtividade(administradorAbrigo);
                    break;
                case 5:
                    menuEmitirRelatorios(administradorAbrigo);
                    break;
                case 6:
                    System.out.print("Cadastre um aviso geral: ");
                    String aviso = MenuComum.scanner.nextLine();
                    administradorAbrigo.emitiAvisoGeral(aviso);
                    break;
                case 7:
                    GestaoUsuarios.imprimirNotificacoesUsuario(administradorAbrigo);
                    break;
            }


        } while (option != 0);
    }
}
