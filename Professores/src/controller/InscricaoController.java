package controller;

import model.Inscricao;
import vitor.lista.encadeada.*;

import java.io.IOException;

/**
 * Controller responsável por carregar, salvar e manipular
 * as inscrições armazenadas no arquivo CSV.
 *
 * Formato do CSV (cada linha):
 *   cpfProfessor;codigoDisciplina;codigoProcesso
 */

public class InscricaoController extends AbstractCSVController {

    private Lista<Inscricao> lista = new Lista<>();

    public InscricaoController(String path) throws IOException {
        this.path = path;
        load();   // apenas carrega — NÃO cria nada
    }

    /**
     * Carrega todas as inscrições do arquivo CSV.
     * Linhas vazias são ignoradas.
     */
    private void load() throws IOException {
        lista = new Lista<>();

        String[] lines = readAllLines();
        for (String line : lines) {
            if (line == null) continue;

            line = line.trim();
            if (line.isEmpty()) continue;

            String[] p = line.split(";");
            if (p.length < 3) continue; // linha inválida

            Inscricao ins = new Inscricao(p[0], p[1], p[2]);

            try {
                lista.addLast(ins);
            } catch (Exception ignored) {}
        }
    }

    /**
     * Retorna a lista completa de inscrições carregadas.
     */
    public Lista<Inscricao> all() {
        return lista;
    }

    /**
     * Salva todas as inscrições novamente no CSV.
     */
    public void saveAll() throws IOException {
        String[] out = new String[lista.size()];

        try {
            for (int i = 0; i < lista.size(); i++) {
                out[i] = lista.get(i).toString();  // já no formato CSV
            }
            writeAll(out);
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    /**
     * Adiciona uma nova inscrição e salva no arquivo.
     */
    public void insert(Inscricao ins) throws IOException {
        try {
            lista.addLast(ins);
            saveAll();
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    /**
     * Remove todas as inscrições associadas ao código da disciplina.
     * Itera de trás para frente para evitar problemas em remoções.
     */
    public void removeInscricoesByDisciplina(String codigoDisciplina) throws Exception {
        for (int i = lista.size() - 1; i >= 0; i--) {
            Inscricao ins = lista.get(i);
            if (ins.getCodigoDisciplina().equals(codigoDisciplina)) {
                lista.remove(i);
            }
        }
        saveAll();
    }

    /**
     * Retorna uma nova lista contendo apenas as inscrições
     * relacionadas à disciplina informada.
     */
    public Lista<Inscricao> findByDisciplina(String codigoDisciplina) throws Exception {
        Lista<Inscricao> out = new Lista<>();

        for (int i = 0; i < lista.size(); i++) {
            Inscricao ins = lista.get(i);

            if (ins.getCodigoDisciplina().equals(codigoDisciplina)) {
                try {
                    out.addLast(ins);
                } catch (Exception ignored) {}
            }
        }

        return out;
    }
}
