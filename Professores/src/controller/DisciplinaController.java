package controller;

import model.Disciplina;
import vitor.lista.encadeada.*;

import java.io.IOException;

public class DisciplinaController extends AbstractCSVController {
    private Lista<Disciplina> lista = new Lista<>();

    public DisciplinaController(String path) throws IOException {
        this.path = path;
        load();
    }

    private void load() throws IOException {
        lista = new Lista<>();
        String[] lines = readAllLines();
        for (int i = 0; i < lines.length; i++) {
            String l = lines[i].trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(SEP);
            if (p.length < 6) continue;
            int horas;
            try {
                horas = Integer.parseInt(p[4].trim());
            } catch (NumberFormatException nfe) {
                // linha inválida, pular — evita falha ao iniciar
                continue;
            }
            Disciplina d = new Disciplina(p[0].trim(), p[1].trim(), p[2].trim(), p[3].trim(), horas, p[5].trim());
            try { lista.addLast(d); } catch (Exception ex) { /* ignore */ }
        }
    }


    public Lista<Disciplina> all() { return lista; }

    public void saveAll() throws IOException {
        int n = lista.size();
        String[] out = new String[n];
        try {
            for (int i = 0; i < n; i++) out[i] = lista.get(i).toString();
            writeAll(out);
        } catch (Exception e) { throw new IOException(e); }
    }

    public void insert(Disciplina d, CursoController cursoController) throws IOException {
        try {
            // Verifica duplicidade de código da disciplina
            if (findByCodigo(d.getCodigo()) != null) {
                throw new IOException("Já existe uma disciplina com este código: " + d.getCodigo());
            }

            // Verifica se o curso informado existe
            if (cursoController.findByCodigo(d.getCodigoCurso()) == null) {
                throw new IOException(
                    "O curso informado (" + d.getCodigoCurso() + ") não existe. "
                    + "Cadastre primeiro o curso para então criar a disciplina."
                );
            }

            // Inserção válida
            lista.addLast(d);
            saveAll();

        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    public void removeByCodigo(String codigo) throws Exception {
        for (int i = lista.size() - 1; i >= 0; i--) {
            Disciplina d = lista.get(i);
            if (d.getCodigo().equals(codigo)) lista.remove(i);
        }
        saveAll();
    }

    public Disciplina findByCodigo(String codigo) throws Exception {
        for (int i = 0; i < lista.size(); i++) {
            Disciplina d = lista.get(i);
            if (d.getCodigo().equals(codigo)) return d;
        }
        return null;
    }
}
