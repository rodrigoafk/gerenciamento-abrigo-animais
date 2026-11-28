package menus;

import entidades.Animal;
import entidades.Data;
import enums.Especie;
import enums.EstadoSaude;
import enums.Porte;
import enums.StatusAdocao;
import excecoes.BuscaInvalidaException;
import excecoes.IdNaoLocalizadoException;
import excecoes.NomeNaoLocalizadoException;
import gestao.GestaoAnimais;

import java.util.ArrayList;
import java.util.Scanner;

public class MenuComum {
    public static Scanner scanner = new Scanner(System.in);
    public static Data DATA_ATUAL;
    private static ArrayList<Animal> listaFiltroAtual = new ArrayList<>();

    public static Data lerData() {
        System.out.print("Dia: ");
        int dia = scanner.nextInt();
        System.out.print("Mês: ");
        int mes = scanner.nextInt();
        System.out.print("Ano: ");
        int ano = scanner.nextInt();
        scanner.nextLine();
        Data data = new Data(dia, mes, ano);
        return data;
    }

    public static Animal selecionarAnimalPorId(ArrayList<Animal> listaVisivel) {
        System.out.print("\nInforme o ID do animal: ");
        String id = scanner.nextLine();

        try {
            Animal animal = GestaoAnimais.buscarAnimalId(id, listaVisivel);
            return animal;
        } catch (IdNaoLocalizadoException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public static boolean listaEstaVazia(ArrayList<Animal> lista) {
        if (lista == null || lista.isEmpty()) {
            return true;
        }
        return false;
    }

    public static boolean continuarFiltrando() {
        int option = -1;
        do {
            System.out.println("============ FILTROS ============");
            System.out.println("| Selecione uma opção:          |");
            System.out.println("| 1 - Inserir mais filtros      |");
            System.out.println("| 2 - Obter resultados          |");
            System.out.println("===============================");
            System.out.print("| => ");
            option = scanner.nextInt();
            scanner.nextLine();
        } while (option != 1 && option != 2);

        if (option == 1) {
            return true;
        } else {
            return false;
        }
    }

    public static ArrayList<Animal> menuPorte() {
        int porte = 0;
        do {
            System.out.println("=========== FILTRAR POR PORTE ===========");
            System.out.println("| Selecione uma opção:                  |");
            System.out.println("| 1 - PEQUENO                           |");
            System.out.println("| 2 - MÉDIO                             |");
            System.out.println("| 3 - GRANDE                            |");
            System.out.println("=========================================");
            System.out.print("| => ");
            porte = scanner.nextInt();
            scanner.nextLine();
        } while (porte < 1 || porte > 3);

        ArrayList<Animal> lista = new ArrayList<>();

        if (porte == 1) return GestaoAnimais.filtrarAnimaisPorPorte(Porte.PEQUENO, listaFiltroAtual);
        else if (porte == 2) return GestaoAnimais.filtrarAnimaisPorPorte(Porte.MEDIO, listaFiltroAtual);
        else return GestaoAnimais.filtrarAnimaisPorPorte(Porte.GRANDE, listaFiltroAtual);

    }

    public static ArrayList<Animal> menuEspecie() {
        int especie = 0;
        do {
            System.out.println("=========== FILTRAR POR ESPECIE ===========");
            System.out.println("| Selecione uma espécie:                  |");
            System.out.println("| 1 - Filtrar por CACHORRO                |");
            System.out.println("| 2 - Filtrar por GATO                    |");
            System.out.println("| 3 - Filtrar por ROEDOR                  |");
            System.out.println("| 4 - Filtrar por AVE                     |");
            System.out.println("===========================================");
            System.out.print("| => ");
            especie = scanner.nextInt();
            scanner.nextLine();
        } while (especie < 1 || especie > 4);

        if (especie == 1) {
            return GestaoAnimais.filtrarAnimaisPorEspecie(Especie.CACHORRO, listaFiltroAtual);
        } else if (especie == 2) {
            return GestaoAnimais.filtrarAnimaisPorEspecie(Especie.GATO, listaFiltroAtual);
        } else if (especie == 3) {
            return GestaoAnimais.filtrarAnimaisPorEspecie(Especie.ROEDOR, listaFiltroAtual);
        } else {
            return GestaoAnimais.filtrarAnimaisPorEspecie(Especie.AVE, listaFiltroAtual);
        }

    }

    public static ArrayList<Animal> menuRaca() {
        System.out.println("=========== FILTRAR POR RAÇA ===========");
        System.out.println("| Informe a raça a ser buscada:        |");
        System.out.println("========================================");
        System.out.print("| => ");
        String raca = scanner.nextLine();

        return GestaoAnimais.filtrarAnimaisPorRaca(raca, listaFiltroAtual);
    }

    public static ArrayList<Animal> menuIdade() {
        System.out.println("=========== FILTRAR POR FAIXA ETÁRIA ===========");
        System.out.println("| Informe a idade mínima (em anos):            |");
        System.out.print("| => ");
        int idadeMin = scanner.nextInt();
        System.out.println("| Informe a idade máxima (em anos):             ");
        System.out.print("| => ");
        int idadeMax = scanner.nextInt();
        scanner.nextLine();
        System.out.println("================================================");
        ArrayList<Animal> filtroFaixaEtaria = new ArrayList<>();
        try {
            filtroFaixaEtaria = GestaoAnimais.filtrarAnimaisPorIdade(idadeMin, idadeMax, listaFiltroAtual);
        } catch (BuscaInvalidaException e) {
            System.out.println(e.getMessage());
        }
        return filtroFaixaEtaria;
    }

    public static void menuBuscarAnimais(ArrayList<Animal> animaisVisiveis) {
        int option = -1;

        do {
            System.out.println("=========== BUSCA ==============");
            System.out.println("| Selecione uma opção:         |");
            System.out.println("| 1 - Buscar por ID            |");
            System.out.println("| 2 - Buscar por NOME          |");
            System.out.println("================================");
            System.out.print("| => ");
            option = scanner.nextInt();
            scanner.nextLine();
        } while (option != 1 && option != 2);

        if (option == 1) {
            System.out.println("================================");
            System.out.println("| Informe o ID:                |");
            System.out.print("| => ");
            String idBuscado = scanner.nextLine();

            try {
                ArrayList<Animal> listaAnimalId = new ArrayList<>();
                listaAnimalId.add(GestaoAnimais.buscarAnimalId(idBuscado, animaisVisiveis));
                GestaoAnimais.imprimirAnimaisLista(listaAnimalId);
            } catch (IdNaoLocalizadoException e) {
                System.out.println(e.getMessage());
                System.out.println("================================");
            }
        } else if (option == 2) {
            System.out.println("================================");
            System.out.println("| Informe o nome:              |");
            System.out.print("| => ");
            String nomeBuscado = scanner.nextLine();
            try {
                ArrayList<Animal> animaisNome = GestaoAnimais.buscarAnimaisNome(nomeBuscado, animaisVisiveis);
                GestaoAnimais.imprimirAnimaisLista(animaisNome);
            } catch (NomeNaoLocalizadoException e) {
                System.out.println(e.getMessage());
                System.out.println("================================");
            }
        }
    }

    public static Especie menuEscolherEspecie() {
        int option = -1;
        do {
            System.out.println("==================== ESPÉCIE ====================");
            System.out.println("| Selecione uma opção:                          |");
            System.out.println("| 1 - CACHORRO                                  |");
            System.out.println("| 2 - GATO                                      |");
            System.out.println("| 3 - ROEDOR                                    |");
            System.out.println("| 4 - AVE                                       |");
            System.out.println("=================================================");
            System.out.print("| => ");
            option = scanner.nextInt();
            scanner.nextLine();
        } while (option < 1 || option > 4);

        if (option == 1) return Especie.CACHORRO;
        else if (option == 2) return Especie.GATO;
        else if (option == 3) return Especie.ROEDOR;
        else return Especie.AVE;
    }

    public static int menuCadastrarIdade() {
        int option = -1;
        do {
            System.out.println("==================== IDADE ====================");
            System.out.println("| Selecione uma opção:                        |");
            System.out.println("| 1 - Informar em MESES                       |");
            System.out.println("| 2 - Informar em ANOS                        |");
            System.out.println("===============================================");
            System.out.print("| => ");
            option = scanner.nextInt();
            scanner.nextLine();
        } while (option != 1 && option != 2);

        System.out.println("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();

        if (option == 1) return idade;
        else return idade * Animal.MESES_DO_ANO;
    }

    public static String lerUmCpf() {
        System.out.println("Informe o CPF do usuário buscado: ");
        String cpf = scanner.nextLine();
        return cpf;
    }

    public static Porte menuEscolherPorte() {
        int option = -1;
        do {
            System.out.println("==================== PORTE ====================");
            System.out.println("| Selecione uma opção:                        |");
            System.out.println("| 1 - PEQUENO                                 |");
            System.out.println("| 2 - MÉDIO                                   |");
            System.out.println("| 3 - GRANDE                                  |");
            System.out.println("===============================================");
            System.out.print("| => ");
            option = scanner.nextInt();
            scanner.nextLine();
        } while (option < 1 || option > 3);

        if (option == 1) return Porte.PEQUENO;
        else if (option == 2) return Porte.MEDIO;
        else return Porte.GRANDE;
    }

    public static EstadoSaude menuEscolherEstadoSaude() {
        int option = -1;
        do {
            System.out.println("=============== ESTADO DE SAÚDE ===============");
            System.out.println("| Selecione uma opção:                        |");
            System.out.println("| 1 - SAUDÁVEL                                |");
            System.out.println("| 2 - EM TRATAMENTO                           |");
            System.out.println("| 3 - EM TRATAMENTO CRÍTICO                   |");
            System.out.println("===============================================");
            System.out.print("| => ");
            option = scanner.nextInt();
            scanner.nextLine();
        } while (option < 1 || option > 3);

        if (option == 1) return EstadoSaude.SAUDAVEL;
        else if (option == 2) return EstadoSaude.EM_TRATAMENTO;
        else return EstadoSaude.EM_TRATAMENTO_CRITICO;
    }

    public static StatusAdocao menuEscolherStatusAdocao() {
        int option = -1;
        do {
            System.out.println("================ STATUS DE ADOÇÃO ================");
            System.out.println("| Selecione uma opção:                           |");
            System.out.println("| 1 - DISPONÍVEL                                 |");
            System.out.println("| 2 - ADOTADO                                    |");
            System.out.println("==================================================");
            System.out.print("| => ");
            option = scanner.nextInt();
            scanner.nextLine();
        } while (option != 1 && option != 2);

        if (option == 1) return StatusAdocao.DISPONIVEL;
        else return StatusAdocao.ADOTADO;
    }

    public static void menuFiltrarAnimais(ArrayList<Animal> animaisVisiveis) {
        boolean continuar;
        listaFiltroAtual = animaisVisiveis;
        do {

            continuar = false;
            int option = -1;

            do {
                System.out.println("=========== FILTROS ===========");
                System.out.println("| Selecione uma opção:         |");
                System.out.println("| 1 - Filtrar por ESPÉCIE      |");
                System.out.println("| 2 - Filtrar por PORTE        |");
                System.out.println("| 3 - Filtrar por IDADE        |");
                System.out.println("| 4 - Filtrar por RAÇA         |");
                System.out.println("===============================");
                System.out.print("| => ");
                option = scanner.nextInt();
                scanner.nextLine();
            } while (option < 1 || option > 4);

            ArrayList<Animal> filtroAtual;
            if (option == 1) {
                listaFiltroAtual = menuEspecie();
            } else if (option == 2) {
                listaFiltroAtual = menuPorte();
            } else if (option == 3) {
                listaFiltroAtual = menuIdade();
            } else if (option == 4) {
                listaFiltroAtual = menuRaca();
            }

            if (listaEstaVazia(listaFiltroAtual)) {
                System.out.println("Nenhum animal encontrado com os filtros selecionados.");
            } else {
                continuar = continuarFiltrando();
            }

        } while (continuar);

        GestaoAnimais.imprimirAnimaisLista(listaFiltroAtual);

    }
}
