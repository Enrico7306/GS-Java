package br.com.fiap.space.domain.model;
import java.time.LocalDateTime;
public class Missao {
    private String nome;
    private String dados;
    private String destino;
    private LocalDateTime horario;
    private LocalDateTime encerramento;
    public Missao (String nome,String dados, String destino, LocalDateTime horario, LocalDateTime encerramento){
        this.nome = nome;
        this.dados = dados;
        this.destino = destino;
        this.horario = horario;
        this.encerramento = encerramento;
    }

    public String getNome() {
        return nome;
    }

    public String getDados() {
        return dados;
    }

    public String getDestino() {
        return destino;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEncerramento(LocalDateTime encerramento) {
        this.encerramento = encerramento;
    }

}
