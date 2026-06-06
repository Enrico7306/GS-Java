package br.com.fiap.space.application;
import br.com.fiap.space.domain.model.Sonda;

public class SondaService {
    public void recarregarSonda(Sonda sonda) {

        System.out.println("Recarregando");

        try {

            for (int i = 0; i < 5; i++) {

                System.out.print(".");
                Thread.sleep(1000);

            }

            System.out.println();

            sonda.reabastecerEnergia(100.0);

            System.out.println("Energia restaurada!");

        } catch (InterruptedException e) {

            System.out.println("Erro na recarga.");

        }
    }
}
