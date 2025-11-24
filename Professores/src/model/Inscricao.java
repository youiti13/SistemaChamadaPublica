package model;

public class Inscricao {
    private String cpfProfessor;
    private String codigoDisciplina;
    private String codigoProcesso;

    public Inscricao(String cpfProfessor, String codigoDisciplina, String codigoProcesso) {
        this.cpfProfessor = cpfProfessor;
        this.codigoDisciplina = codigoDisciplina;
        this.codigoProcesso = codigoProcesso;
    }

    public String getCpfProfessor() { return cpfProfessor; }
    public String getCodigoDisciplina() { return codigoDisciplina; }
    public String getCodigoProcesso() { return codigoProcesso; }

    @Override
    public String toString() {
        return cpfProfessor + ";" + codigoDisciplina + ";" + codigoProcesso;
    }
}
