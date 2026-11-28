package menus;

import entidades.Animal;
import entidades.Data;
import entidades.RegistroMedico;
import entidades.Veterinario;
import enums.EstadoSaude;
import excecoes.VacinaDuplicadaException;
import gestao.GestaoAnimais;
import gestao.GestaoRegistrosMedicos;
import gestao.GestaoUsuarios;

import java.util.ArrayList;

public class MenuVeterinario {
    public static void consultarHistoricoMedicoAnimal(ArrayList<Animal> animaisVisiveis) {
        Animal animal = MenuComum.selecionarAnimalPorId(animaisVisiveis);
        if (animal == null) return;
        ArrayList<RegistroMedico> copiaHistorico = animal.getHistoricoRegistrosMedicos();
        GestaoRegistrosMedicos.imprimirRegistrosLista(copiaHistorico);
    }

    public static void menuAtualizarSaudeAnimal(ArrayList<Animal> animaisVisiveis, Veterinario veterinario) {

        Animal animal = MenuComum.selecionarAnimalPorId(animaisVisiveis);
        if (animal == null) return;

        int option = -1;
        do {
            System.out.println("=============== ATUALIZAR ESTADO DE SAÚDE ===============");
            System.out.println("| Selecione uma opção:                                  |");
            System.out.println("| 1 - Atualizar para 'SAUDÁVEL'                         |");
            System.out.println("| 2 - Atualizar para 'EM TRATAMENTO'                    |");
            System.out.println("| 3 - Atualizar para 'EM TRATAMENTO CRÍTICO'            |");
            System.out.println("=========================================================");
            System.out.print("| => ");
            option = MenuComum.scanner.nextInt();
            MenuComum.scanner.nextLine();
        } while (option < 1 || option > 3);

        switch (option) {
            case 1:
                GestaoRegistrosMedicos.atualizarEstadoSaudeAnimal(animal, EstadoSaude.SAUDAVEL, veterinario);
                break;
            case 2:
                GestaoRegistrosMedicos.atualizarEstadoSaudeAnimal(animal, EstadoSaude.EM_TRATAMENTO, veterinario);
                break;
            case 3:
                GestaoRegistrosMedicos.atualizarEstadoSaudeAnimal(animal, EstadoSaude.EM_TRATAMENTO_CRITICO, veterinario);
                break;
        }
    }

    public static void menuRegistrarAtendimentoMedico(Veterinario veterinario) {
        int option = -1;
        do {
            System.out.println("=============== ATENDIMENTO MÉDICO ===============");
            System.out.println("| Selecione uma opção:                           |");
            System.out.println("| 1 - Registrar uma VACINA                       |");
            System.out.println("| 2 - Registrar uma CONSULTA MÉDICA              |");
            System.out.println("| 3 - Registrar uma MEDICAÇÃO                    |");
            System.out.println("| 4 - Registrar uma CIRURGIA                     |");
            System.out.println("==================================================");
            System.out.print("| => ");
            option = MenuComum.scanner.nextInt();
            MenuComum.scanner.nextLine();
        } while (option < 1 || option > 4);

        Animal animal = MenuComum.selecionarAnimalPorId(veterinario.getListaAnimaisVisiveis());
        if (animal == null) return;

        switch (option) {
            case 1:
                try {
                    System.out.println("Data de Aplicação: ");
                    Data dataRealizacao = MenuComum.lerData();
                    System.out.println("Data de Vencimento: ");
                    Data dataVencimento = MenuComum.lerData();
                    System.out.print("Descrição da vacina: ");
                    String descricao = MenuComum.scanner.nextLine();
                    GestaoRegistrosMedicos.registrarVacina(animal, veterinario, dataRealizacao, veterinario, descricao, dataVencimento);
                    System.out.println("Registrado com sucesso!");
                } catch (VacinaDuplicadaException e) {
                    System.out.println(e.getMessage());
                } catch (Exception e) {
                    System.out.println("Ocorreu um erro. Não foi possível concluir a operação.");
                }
                break;
            case 2:
                try {
                    System.out.println("Data da Consulta: ");
                    Data dataConsulta = MenuComum.lerData();
                    System.out.print("Descrição: ");
                    String descricao = MenuComum.scanner.nextLine();
                    System.out.print("Diagnóstico: ");
                    String diagnostico = MenuComum.scanner.nextLine();
                    GestaoRegistrosMedicos.registrarConsulta(animal, veterinario, dataConsulta, veterinario, descricao, diagnostico);
                    System.out.println("Registrado com sucesso!");
                } catch (Exception e) {
                    System.out.println("Ocorreu um erro. Não foi possível concluir a operação.");
                }
                break;
            case 3:
                try {
                    System.out.println("Data da Medicação: ");
                    Data dataMedicacao = MenuComum.lerData();
                    System.out.print("Descrição: ");
                    String descricao = MenuComum.scanner.nextLine();
                    System.out.print("Dosagem: ");
                    String dosagem = MenuComum.scanner.nextLine();
                    System.out.print("Duração do tratamento (em dias): ");
                    int duracao = MenuComum.scanner.nextInt();
                    MenuComum.scanner.nextLine();
                    GestaoRegistrosMedicos.registrarMedicamento(animal, veterinario, dataMedicacao, veterinario, descricao, dosagem, duracao);
                    System.out.println("Registrado com sucesso!");
                } catch (Exception e) {
                    System.out.println("Ocorreu um erro. Não foi possível concluir a operação.");
                }
                break;

            case 4:
                try {
                    System.out.println("Data da Cirurgia: ");
                    Data dataCirurgia = MenuComum.lerData();
                    System.out.print("Descrição: ");
                    String descricao = MenuComum.scanner.nextLine();
                    System.out.print("Cuidados no pós-operatório: ");
                    String cuidados = MenuComum.scanner.nextLine();
                    GestaoRegistrosMedicos.registrarCirurgia(animal, veterinario, dataCirurgia, veterinario, descricao, cuidados);
                    System.out.println("Registrado com sucesso!");
                } catch (Exception e) {
                    System.out.println("Ocorreu um erro. Não foi possível concluir a operação.");
                }
                break;
        }
    }

    public static void exibirMenuVeterinario(Veterinario veterinario) {
        int option = -1;
        do {
            do {
                System.out.println("==================== MENU PRINCIPAL ====================");
                System.out.println("| Selecione uma opção:                                 |");
                System.out.println("| 1 - Visualizar animais                               |");
                System.out.println("| 2 - Buscar animais                                   |");
                System.out.println("| 3 - Filtrar animais                                  |");
                System.out.println("| 4 - Registrar atendimento médico                     |");
                System.out.println("| 5 - Atualizar estado de saúde do animal              |");
                System.out.println("| 6 - Consultar histórico medico de um animal          |");
                System.out.println("| 7 - Emitir relatório de saúde                        |");
                System.out.println("| 8 - Visualizar notificações                          |");
                System.out.println("| 0 - Logout                                           |");
                System.out.println("========================================================");
                System.out.print("| => ");
                option = MenuComum.scanner.nextInt();
                MenuComum.scanner.nextLine();
            } while (option < 0 || option > 8);

            ArrayList<Animal> animaisVisiveis = veterinario.getListaAnimaisVisiveis();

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
                    menuRegistrarAtendimentoMedico(veterinario);
                    break;
                case 5:
                    menuAtualizarSaudeAnimal(animaisVisiveis, veterinario);
                    break;
                case 6:
                    consultarHistoricoMedicoAnimal(animaisVisiveis);
                    break;
                case 7:
                    System.out.println(GestaoAnimais.emitirRelatorioSaudeAnimais());
                    break;
                case 8:
                    GestaoRegistrosMedicos.verificarVacinasVencendo(MenuComum.DATA_ATUAL);
                    GestaoUsuarios.imprimirNotificacoesUsuario(veterinario);
                    break;

            }
        } while (option != 0);


    }
}
