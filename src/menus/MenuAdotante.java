package menus;

import entidades.Adotante;
import entidades.Animal;
import entidades.Data;
import excecoes.AnimalIndisponivelException;
import gestao.GestaoAdocoes;
import gestao.GestaoAnimais;
import gestao.GestaoUsuarios;

import java.util.ArrayList;

public class MenuAdotante {
    public static void menuSolicitarAdocao(ArrayList<Animal> animaisVisiveis, Adotante adotante) {
        int option = -1;
        Animal animal;
        do {
            animal = MenuComum.selecionarAnimalPorId(animaisVisiveis);
            if (animal == null) return;
            ArrayList<Animal> lista = new ArrayList<>();
            lista.add(animal);
            GestaoAnimais.imprimirAnimaisLista(lista);
            do {
                System.out.println("====================== CONFIRMAR ESCOLHA DE ANIMAL ======================");
                System.out.println("| Deseja prosseguir com a solicitação de adoção do animal encontrado?   |");
                System.out.println("| Selecione uma opção:                                                  |");
                System.out.println("| 1 - SIM                                                               |");
                System.out.println("| 2 - NÃO                                                               |");
                System.out.println("=========================================================================");
                option = MenuComum.scanner.nextInt();
                MenuComum.scanner.nextLine();
            } while (option != 1 && option != 2);

        } while (option != 1);


        try {
            System.out.println("Data da solicitação: ");
            Data dataSolicitacao = MenuComum.lerData();
            GestaoAdocoes.solicitarAdocao(adotante, animal, dataSolicitacao);
            System.out.println("Solicitação de adoção registrada com sucesso!");
        } catch (AnimalIndisponivelException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void exibirMenuAdotante(Adotante adotante) {
        int option = -1;
        do {
            do {
                System.out.println("==================== MENU PRINCIPAL ====================");
                System.out.println("| Selecione uma opção:                                 |");
                System.out.println("| 1 - Visualizar animais disponíveis                   |");
                System.out.println("| 2 - Buscar animais disponíveis                       |");
                System.out.println("| 3 - Filtrar animais disponíveis                      |");
                System.out.println("| 4 - Solicitar adoção                                 |");
                System.out.println("| 5 - Acompanhar minhas solicitações                   |");
                System.out.println("| 6 - Visualizar notificações                          |");
                System.out.println("| 0 - Logout                                           |");
                System.out.println("========================================================");
                System.out.print("| => ");
                option = MenuComum.scanner.nextInt();
                MenuComum.scanner.nextLine();
            } while (option < 0 || option > 6);

            ArrayList<Animal> animaisVisiveis = adotante.getListaAnimaisVisiveis();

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
                    menuSolicitarAdocao(animaisVisiveis, adotante);
                    break;
                case 5:
                    GestaoAdocoes.verificarAdocoesCpf(adotante);
                    break;
                case 6:
                    GestaoUsuarios.imprimirNotificacoesUsuario(adotante);
                    break;
            }

        } while (option != 0);

    }
}
