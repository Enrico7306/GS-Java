package br.com.fiap.space.infrastructure;
import br.com.fiap.space.domain.model.Missao;
import br.com.fiap.space.domain.model.Planeta;
import br.com.fiap.space.domain.repository.PlanetaRepository;
import java.util.List;
import java.util.ArrayList;
public class PlanetaRepositoryMemory implements PlanetaRepository {
    private List<Planeta> lista = new ArrayList<>();
    @Override
    public void salvar(Planeta planeta) {
        lista.add(planeta);
    }

    @Override
    public List<Planeta> listar() {
        return lista;
    }
    @Override
    public Planeta buscarPlaneta(String nome) {

        for(Planeta m : lista) {

            if(m.getNome().equalsIgnoreCase(nome)) {
                return m;
            }

        }

        return null;
    }
    @Override
    public Planeta exibirPlaneta(String nome) {

        for(Planeta m : lista) {

            if(m.getNome().equalsIgnoreCase(nome)) {
                return m;
            }

        }

        return null;
    }

}
