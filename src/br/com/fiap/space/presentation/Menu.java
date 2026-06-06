package br.com.fiap.space.presentation;
import java.time.LocalDateTime;
import java.util.Scanner;

import br.com.fiap.space.application.IntegrantesService;
import br.com.fiap.space.domain.model.Astronauta;
import br.com.fiap.space.domain.model.Missao;
import br.com.fiap.space.application.MissaoService;
import br.com.fiap.space.infrastructure.MissaoRepositoryMemory;
import br.com.fiap.space.domain.repository.MissaoRepository;
public class Menu {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        String nomeObjetivoMissao = input.nextLine();
        String dados = input.nextLine();
        String destino = input.nextLine();
        LocalDateTime horario= LocalDateTime.now();
        MissaoService missao = new MissaoService();
        missao.criarMissao(nomeObjetivoMissao ,dados ,destino,horario,null);
IntegrantesService integrates = new IntegrantesService();
        int quantidade = Integer.valueOf(input.nextLine());
        System.out.println("digite o nome da missao que a equipe vai estar");
       String nomeMissao = input.nextLine();
       Missao busca = missao.exibirMissao(nomeMissao);
if(nomeMissao != null){


        for(int tripulacao = 0;tripulacao <= quantidade;tripulacao++) {
            String nomeAstronauta = input.nextLine();
            String idAstronauta = input.nextLine();
            integrates.criarTripulacao(nomeAstronauta, idAstronauta,busca );
        }
        }

    }
}
