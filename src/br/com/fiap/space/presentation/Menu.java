package br.com.fiap.space.presentation;

import br.com.fiap.space.application.*;
import br.com.fiap.space.domain.model.*;
import br.com.fiap.space.exception.BateriaRuntimeException;
import br.com.fiap.space.exception.CargaException;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Menu {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        MissaoService missaoService = new MissaoService();
        IntegrantesService integrantesService = new IntegrantesService();
        SondaService sondaService = new SondaService();
        PlanetaService planetaService = new PlanetaService();

        while (true) {
            System.out.println("\n=== SISTEMA ESPACIAL ===");
            System.out.println("1 - Criar missão com tripulantes");
            System.out.println("2 - Criar sonda");
            System.out.println("3 - Criar planeta");
            System.out.println("4 - Executar rotina de sonda");
            System.out.println("5 - Recarregar sonda");
            System.out.println("6 - Centro de comando");
            System.out.println("7 - Listar sondas");
            System.out.println("8 - Ver compartimento da sonda");
            System.out.println("0 - Sair");

            int escolha = Integer.parseInt(input.nextLine());

            switch (escolha) {

                case 1:
                    System.out.println("Nome da missão:");
                    String nomeMissao = input.nextLine();

                    System.out.println("Objetivo da missão:");
                    String dados = input.nextLine();

                    System.out.println("Destino:");
                    String destino = input.nextLine();

                    missaoService.criarMissao(nomeMissao, dados, destino, LocalDateTime.now());

                    Missao missao = missaoService.exibirMissao(nomeMissao);

                    System.out.println("Quantos tripulantes?");
                    int quantidade = Integer.parseInt(input.nextLine());

                    for (int i = 0; i < quantidade; i++) {
                        System.out.println("Nome do astronauta:");
                        String nomeAstronauta = input.nextLine();

                        System.out.println("ID do astronauta:");
                        String idAstronauta = input.nextLine();

                        integrantesService.criarTripulacao(nomeAstronauta, idAstronauta, missao);
                    }

                    System.out.println("Missão criada com tripulação.");
                    break;

                case 2:
                    System.out.println("Tipo da sonda:");
                    System.out.println("MINERADORA ou EXPLORADORA");
                    String tipo = input.nextLine();

                    System.out.println("ID da sonda:");
                    String id = input.nextLine();

                    Sonda sonda = SondaFactory.criarSonda(
                            tipo,
                            id,
                            100.0,
                            new Coordenada(0, 0)
                    );

                    sondaService.cadastrarSonda(sonda);

                    System.out.println("Sonda criada: " + sonda.getId() + " - " + sonda.getTipo());
                    break;

                case 3:
                    System.out.println("Nome do planeta:");
                    String nomePlaneta = input.nextLine();

                    planetaService.criarPlaneta(nomePlaneta);

                    System.out.println("Quantos materiais existem nesse planeta?");
                    int qtdMateriais = Integer.parseInt(input.nextLine());

                    for (int i = 0; i < qtdMateriais; i++) {
                        System.out.println("Nome do material:");
                        String nomeMaterial = input.nextLine();

                        planetaService.adicionarMaterialAoPlaneta(nomePlaneta, nomeMaterial);
                    }

                    System.out.println("Planeta criado.");
                    break;

                case 4:
                    System.out.println("ID da sonda:");
                    String idBusca = input.nextLine();

                    Sonda sondaBusca = sondaService.buscarPorId(idBusca);

                    if (sondaBusca == null) {
                        System.out.println("Sonda não encontrada.");
                        break;
                    }

                    if (sondaBusca.getTipo().equalsIgnoreCase("MINERADORA")) {
                        System.out.println("Nome do planeta:");
                        String planetaMineracao = input.nextLine();

                        Planeta planeta = planetaService.buscarPlaneta(planetaMineracao);

                        if (planeta == null) {
                            System.out.println("Planeta não encontrado.");
                            break;
                        }

                        System.out.println("Nome do material:");
                        String nomeMaterial = input.nextLine();

                        Material material = planeta.buscarMaterial(nomeMaterial);

                        if (material == null) {
                            System.out.println("Material não encontrado nesse planeta.");
                            break;
                        }

                        SondaMineradora mineradora = (SondaMineradora) sondaBusca;
                        mineradora.setMaterialAtual(material);
                    }

                    if (sondaBusca.getTipo().equalsIgnoreCase("EXPLORADORA")) {
                        System.out.println("Nome do planeta:");
                        String planetaExploracao = input.nextLine();

                        Planeta planeta = planetaService.buscarPlaneta(planetaExploracao);

                        if (planeta == null) {
                            System.out.println("Planeta não encontrado.");
                            break;
                        }

                        SondaExploradora exploradora = (SondaExploradora) sondaBusca;
                        exploradora.setPlanetaAtual(planeta);
                    }

                    System.out.println("Coordenada X:");
                    int x = Integer.parseInt(input.nextLine());

                    System.out.println("Coordenada Y:");
                    int y = Integer.parseInt(input.nextLine());

                    Coordenada coordenada = new Coordenada(x, y);

                    try {

                        sondaBusca.executarRotina(coordenada);

                        System.out.println("Rotina executada.");

                    }
                    catch (BateriaRuntimeException e) {

                        System.out.println(
                                "Bateria crítica: "
                                        + e.getMessage()
                        );

                    }
                    catch (CargaException e) {

                        System.out.println(
                                "Carga excedida: "
                                        + e.getMessage()
                        );

                    }
                    break;

                case 5:
                    System.out.println("ID da sonda:");
                    String idRecarga = input.nextLine();

                    Sonda sondaRecarga =
                            sondaService.buscarPorId(idRecarga);

                    if (sondaRecarga == null) {
                        System.out.println("Sonda não encontrada.");
                        break;
                    }

                    System.out.println("1 - Recarregar na base");
                    System.out.println("2 - Recarregar no planeta");
                    int opcao = Integer.parseInt(input.nextLine());

                    try {

                        System.out.print("Recarregando");

                        for (int i = 0; i < 5; i++) {

                            Thread.sleep(1000);

                            System.out.print(".");

                        }

                        System.out.println();

                    } catch (InterruptedException e) {

                        System.out.println("Erro no carregamento.");

                    }

                    if (opcao == 1) {

                        sondaRecarga.conectarBase();

                        System.out.println(
                                "Sonda retornou para a base."
                        );

                    }
                    else if (opcao == 2) {

                        sondaRecarga.recarregarNoPlaneta();

                        System.out.println(
                                "Sonda recarregada no planeta."
                        );

                    }
                    else {

                        System.out.println("Opção inválida.");

                    }

                    break;

                case 6:
                    System.out.println("\n=== CENTRO DE COMANDO ===");

                    for (String relatorio : CentroDeComando.getInstancia().getRelatorios()) {
                        System.out.println(relatorio);
                    }
                    break;
                case 7:
                    System.out.println("\n=== SONDAS CADASTRADAS ===");

                    for (Sonda s : sondaService.listarSondas()) {
                        System.out.println(
                                "ID: " + s.getId()
                                        + " | Tipo: " + s.getTipo()
                                        + " | Energia: " + s.getEnergia()
                                        + " | Coordenada: " + s.getCoordenadaAtual()
                        );
                    }
                    break;
                case 8:  System.out.println("ID da sonda:");
                    String idCompartimento = input.nextLine();
                    Sonda sondaCompartimento = sondaService.buscarPorId(idCompartimento);

                    if (sondaCompartimento == null) {
                        System.out.println("Sonda não encontrada.");
                        break;
                    }

                    System.out.println("\n=== COMPARTIMENTO DA SONDA ===");

                    for (Material m :
                            sondaCompartimento.getCompartimentoCarga().getMateriais()) {

                        System.out.println(
                                m.getNome() + " - " + m.getQuantidade()
                        );
                    }
                    break;

                case 0:
                    System.out.println("Encerrando sistema");
                    try {

                        for(int i = 0; i < 5; i++) {

                            Thread.sleep(500);

                            System.out.print(".");

                        }
                    } catch (InterruptedException e) {

                        System.out.println("Erro no encerramento");

                    }

                    input.close();
                    return;

                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}