package menus;

import entidades.Animal;
import entidades.Voluntario;
import excecoes.*;
import gestao.GestaoAnimais;
import gestao.GestaoAtividades;
import gestao.GestaoUsuarios;

import java.util.ArrayList;

public class MenuVoluntario {
    public static void menuAcompanharAnimal(Voluntario voluntario) {
        int option = -1;
        do {
            System.out.println("============== ACOMPANHAMENTO DE ANIMAIS ==============");
            System.out.println("| 1 - Assumir acompanhamento de um animal             |");
            System.out.println("| 2 - Visualizar animais sob minha responsabilidade   |");
            System.out.println("| 0 - Voltar                                          |");
            System.out.println("=======================================================");
            System.out.print("| => ");
            option = MenuComum.scanner.nextInt();
            MenuComum.scanner.nextLine();
        } while (option < 0 || option > 2);

        if (option == 1) {
            ArrayList<Animal> desacompanhados = GestaoAnimais.getAnimaisDesacompanhados();
            if (MenuComum.listaEstaVazia(desacompanhados)) {
                System.out.println("Não há animais disponíveis sem acompanhamento no momento.");
                return;
            }
            GestaoAnimais.imprimirAnimaisLista(desacompanhados);
            Animal animal = MenuComum.selecionarAnimalPorId(desacompanhados);
            if (animal == null) return;

            try {
                voluntario.acompanharAnimal(animal);
                System.out.println("Animal vinculado ao seu acompanhamento com sucesso!");
            } catch (AnimalIndisponivelException e) {
                System.out.println(e.getMessage());
            }
        } else if (option == 2) {
            ArrayList<Animal> animaisSobMinhaResponsabilidade = voluntario.getAnimaisAcompanhados();
            if (MenuComum.listaEstaVazia(animaisSobMinhaResponsabilidade)) {
                System.out.println("Você ainda não está acompanhando nenhum animal.");
            } else {
                GestaoAnimais.imprimirAnimaisLista(animaisSobMinhaResponsabilidade);
            }
        }
    }

    public static void menuInscreverAtividade(Voluntario voluntario) {
        try {
            GestaoAtividades.imprimirTodasAtividades();
            System.out.print("Informe o ID da atividade: ");
            String idAtividade = MenuComum.scanner.nextLine();
            GestaoAtividades.inscreverVoluntarioAtividade(voluntario, idAtividade);
            System.out.println("Inscrição realizada com sucesso!");
        } catch (NenhumaAtividadeCadastradaException e) {
            System.out.println(e.getMessage());
        } catch (VoluntarioJaInscritoException e) {
            System.out.println(e.getMessage());
        } catch (AtividadeNaoEncontradaException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void exibirMenuVoluntario(Voluntario voluntario) {
        int option = -1;
        do {

            do {
                System.out.println("==================== MENU PRINCIPAL ====================");
                System.out.println("| Selecione uma opção:                                 |");
                System.out.println("| 1 - Visualizar animais disponíveis para adoção       |");
                System.out.println("| 2 - Buscar animais disponíveis                       |");
                System.out.println("| 3 - Filtrar animais disponíveis                      |");
                System.out.println("| 4 - Candidatar-se para atividades de apoio           |");
                System.out.println("| 5 - Consultar histórico de participações na ONG      |");
                System.out.println("| 6 - Acompanhar animais sob sua responsabilidade      |");
                System.out.println("| 7 - Visualizar notificações                          |");
                System.out.println("| 0 - Logout                                           |");
                System.out.println("========================================================");
                System.out.print("| => ");
                option = MenuComum.scanner.nextInt();
                MenuComum.scanner.nextLine();
            } while (option < 0 || option > 7);

            ArrayList<Animal> animaisVisiveis = voluntario.getListaAnimaisVisiveis();
            switch (option) {
                case 1:
                    GestaoAnimais.imprimirAnimaisLista(animaisVisiveis);
                    break;
                case 2:
                    MenuComum.menuBuscarAnimais(animaisVisiveis);
                    break;
                case 3:
                    MenuComum.menuFiltrarAnimais(animaisVisiveis);
                    break;
                case 4:
                    menuInscreverAtividade(voluntario);
                    break;
                case 5:
                    try {
                        voluntario.historicoVazio();
                        System.out.println("Histórico de participações: ");
                        ArrayList<String> historico = voluntario.getHistoricoParticipacoes();
                        for (String participacao : historico) {
                            System.out.println(participacao);
                        }
                    } catch (HistoricoParticipacoesVazioException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 6:
                    menuAcompanharAnimal(voluntario);
                    break;
                case 7:
                    GestaoUsuarios.imprimirNotificacoesUsuario(voluntario);
                    break;
            }

        } while (option != 0);
    }
}
