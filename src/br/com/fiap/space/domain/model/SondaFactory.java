package br.com.fiap.space.domain.model;

public class SondaFactory {

    public static Sonda criarSonda(
            String tipo,
            String id,
            Double energia,
            Coordenada coordenada) {

        if (tipo.equalsIgnoreCase("MINERADORA")) {

            return new SondaMineradora(
                    id,
                    energia,
                    coordenada
            );
        }

        return new SondaExploradora(
                id,
                energia,
                coordenada
        );
    }
}
