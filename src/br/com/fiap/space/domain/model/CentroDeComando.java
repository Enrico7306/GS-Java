package br.com.fiap.space.domain.model;
import java.util.ArrayList;
import java.util.List;
public class CentroDeComando {
    private static CentroDeComando instancia;
    private List<String>relatorios = new ArrayList<>();
    private CentroDeComando(){}

    public static CentroDeComando getInstancia() {
        if (instancia == null) {
            instancia = new CentroDeComando();
        }
        return instancia;
    }
        public void adicionarRelatorio(String relatorio){
        relatorios.add(relatorio);
        }

    public List<String> getRelatorios() {
        return relatorios;
    }
}
