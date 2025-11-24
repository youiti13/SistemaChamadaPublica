package controller;

import vitor.lista.encadeada.*;
import model.*;
/** regras de alto nível do processo seletivo */
public class ProcessoController {
    private CursoController cursoCtrl;
    private DisciplinaController discCtrl;
    private ProfessorController profCtrl;
    private InscricaoController inscCtrl;

    public ProcessoController(CursoController cc, DisciplinaController dc, ProfessorController pc, InscricaoController ic) {
        this.cursoCtrl = cc; this.discCtrl = dc; this.profCtrl = pc; this.inscCtrl = ic;
    }

    // remoção em cascata: remove disciplina e todas as inscrições associadas
    public void removerDisciplinaComInscricoes(String codigoDisciplina) throws Exception {
        discCtrl.removeByCodigo(codigoDisciplina);
        inscCtrl.removeInscricoesByDisciplina(codigoDisciplina);
    }

    // retorna  Professores inscritos em uma disciplina, ordenado por pontuacao desc 
    public Professor[] inscritosOrdenadosPorPontuacao(String codigoDisciplina) throws Exception {
        Lista<Inscricao> inscricoes = inscCtrl.findByDisciplina(codigoDisciplina);
        int m = inscricoes.size();
        if (m == 0) return new Professor[0];

        Professor[] arrTemp = new Professor[m];
        int idx = 0;
        for (int i = 0; i < m; i++) {
            Inscricao ins = inscricoes.get(i);
            Professor p = profCtrl.findByCpf(ins.getCpfProfessor());
            if (p != null) arrTemp[idx++] = p;
        }
        if (idx != m) {
            Professor[] tmp = new Professor[idx];
            for (int i = 0; i < idx; i++) tmp[i] = arrTemp[i];
            arrTemp = tmp;
        }

     // BUBBLE SORT decrescente por pontuação
        for (int i = 0; i < arrTemp.length - 1; i++) {
            for (int j = 0; j < arrTemp.length - 1 - i; j++) {
                if (arrTemp[j].getPontuacao() < arrTemp[j + 1].getPontuacao()) {
                    Professor aux = arrTemp[j];
                    arrTemp[j] = arrTemp[j + 1];
                    arrTemp[j + 1] = aux;
                }
            }
        }
        return arrTemp;

    }

    // retorna  disciplinas que possuem pelo menos uma inscrição (processo aberto)
    public Disciplina[] disciplinasComProcessosAbertos() throws Exception {
        Lista<Inscricao> todas = inscCtrl.all();
        int nIns = todas.size();
        // extrair códigos únicos
        String[] codTemp = new String[nIns];
        int codCount = 0;
        for (int i = 0; i < nIns; i++) {
            Inscricao ins = todas.get(i);
            String cod = ins.getCodigoDisciplina();
            boolean found = false;
            for (int j = 0; j < codCount; j++) if (codTemp[j].equals(cod)) { found = true; break; }
            if (!found) codTemp[codCount++] = cod;
        }

        Disciplina[] disciplinas = new Disciplina[codCount];
        int dIdx = 0;
        for (int i = 0; i < codCount; i++) {
            Disciplina d = discCtrl.findByCodigo(codTemp[i]);
            if (d != null) disciplinas[dIdx++] = d;
        }
        if (dIdx != codCount) {
            Disciplina[] tmp = new Disciplina[dIdx];
            for (int i = 0; i < dIdx; i++) tmp[i] = disciplinas[i];
            disciplinas = tmp;
        }
        return disciplinas;
    }
}
