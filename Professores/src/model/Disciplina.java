package model;

public class Disciplina {
    private String codigo;
    private String nome;
    private String diaSemana;
    private String horarioInicio;
    private int horasDiarias;
    private String codigoCurso;

    public Disciplina(String codigo, String nome, String diaSemana, String horarioInicio, int horasDiarias, String codigoCurso) {
        this.codigo = codigo;
        this.nome = nome;
        this.diaSemana = diaSemana;
        this.horarioInicio = horarioInicio;
        this.horasDiarias = horasDiarias;
        this.codigoCurso = codigoCurso;
    }

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public String getDiaSemana() { return diaSemana; }
    public String getHorarioInicio() { return horarioInicio; }
    public int getHorasDiarias() { return horasDiarias; }
    public String getCodigoCurso() { return codigoCurso; }

    @Override
    public String toString() {
        return codigo + ";" + nome + ";" + diaSemana + ";" + horarioInicio + ";" + horasDiarias + ";" + codigoCurso;
    }
}
