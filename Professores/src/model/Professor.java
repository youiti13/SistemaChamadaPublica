package model;

public class Professor {
    private String cpf;
    private String nome;
    private String areaInscricao;
    private int pontuacao;

    public Professor(String cpf, String nome, String areaInscricao, int pontuacao) {
        this.cpf = cpf;
        this.nome = nome;
        this.areaInscricao = areaInscricao;
        this.pontuacao = pontuacao;
    }

    public String getCpf() { return cpf; }
    public String getNome() { return nome; }
    public String getAreaInscricao() { return areaInscricao; }
    public int getPontuacao() { return pontuacao; }
    public void setPontuacao(int p) { this.pontuacao = p; }

    @Override
    public String toString() {
        return cpf + ";" + nome + ";" + areaInscricao + ";" + pontuacao;
    }
}
