package br.com.fiap.space.domain.model;
import br.com.fiap.space.domain.model.Material;
import java.util.concurrent.ThreadLocalRandom;
import br.com.fiap.space.domain.model.CentroDeComando;
import java.util.List;
    public class SondaExploradora extends Sonda {
private Planeta planetaAtual;

private List<Material> materiaisEncontrados;
        public SondaExploradora(
                String id,
                Double energia,
                Coordenada coordenadaAtual) {

            super(id, energia);

        }

        public void setPlanetaAtual(Planeta planetaAtual) {
            this.planetaAtual = planetaAtual;
        }

        public Planeta getPlanetaAtual() {
            return planetaAtual;
        }

        public List<Material> getMateriaisEncontrados() {
            return materiaisEncontrados;
        }


        @Override
        public void realizarAcaoLocal() {

            materiaisEncontrados = planetaAtual.getMateriais();

            for (Material material : materiaisEncontrados) {

                if (material.getQuantidade() == 0) {

                    material.setQuantidade(
                            ThreadLocalRandom.current()
                                    .nextDouble(100, 1000)
                    );

                }
            }

            consumEnergia(30.0);

            StringBuilder materiais = new StringBuilder();

            for (Material material : materiaisEncontrados) {

                materiais.append(
                        material.getNome()
                                + " (" + material.getQuantidade() + ") "
                );

            }

            CentroDeComando.getInstancia().adicionarRelatorio(
                    "Sonda " + getId()
                            + " explorou o planeta "
                            + planetaAtual.getNome()
                            + " e encontrou: "
                            + materiais
                            + ". Energia atual: "
                            + getEnergia()
            );
        }



        public String getTipo() {
            return "EXPLORADORA";
        }
    }

