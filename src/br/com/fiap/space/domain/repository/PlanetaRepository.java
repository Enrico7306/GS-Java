package br.com.fiap.space.domain.repository;
import br.com.fiap.space.domain.model.Missao;
import br.com.fiap.space.domain.model.Planeta;
import br.com.fiap.space.domain.model.Material;
import java.util.List;
public interface PlanetaRepository {
    void salvar(Planeta planeta);
    void salvar(Material material);
    List<Planeta> listar();
    Planeta buscarPlaneta(String nome);
    Planeta exibirPlaneta(String nome);
}
