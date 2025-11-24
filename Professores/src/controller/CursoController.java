package controller;

import model.Curso;
import vitor.lista.encadeada.*;
import vitor.fila.Fila;


import java.io.IOException;

public class CursoController extends AbstractCSVController {
    private Lista<Curso> lista = new Lista<>();

    public CursoController(String path) throws IOException {
        this.path = path;
        load();
    }

    private void load() throws IOException {
        lista = new Lista<>();
        String[] lines = readAllLines();
        for (int i = 0; i < lines.length; i++) {
            String l = lines[i].trim();
            if (l.isEmpty()) continue;
            String[] p = l.split(";");
            if (p.length < 3) continue;
            Curso c = new Curso(p[0], p[1], p[2]);
            try { lista.addLast(c); } catch (Exception ex) { /* ignore */ }
        }
    }

    public Lista<Curso> all() { return lista; }

    public void saveAll() throws IOException {
        int n = lista.size();
        String[] out = new String[n];
        try {
            for (int i = 0; i < n; i++) out[i] = lista.get(i).toString();
            writeAll(out);
        } catch (Exception e) { throw new IOException(e); }
    }

    public void insert(Curso c) throws IOException {
        try {
            // Verifica se já existe um curso com o mesmo código
            if (findByCodigo(c.getCodigo()) != null) {
                throw new IOException("Já existe um curso com este código: " + c.getCodigo());
            }

            lista.addLast(c);
            saveAll();

        } catch (Exception e) {
            throw new IOException(e);
        }
    }


    // remove todas as ocorrencias com codigo = codigo (usa remove(pos) da lista)
    public void removeByCodigo(String codigo) throws Exception {
        // percorrer de trás para frente para manter índices válidos
        for (int i = lista.size() - 1; i >= 0; i--) {
            Curso cur = lista.get(i);
            if (cur.getCodigo().equals(codigo)) {
                lista.remove(i);
            }
        }
        saveAll();
    }

    public Curso findByCodigo(String codigo) throws Exception {
        for (int i = 0; i < lista.size(); i++) {
            Curso c = lista.get(i);
            if (c.getCodigo().equals(codigo)) return c;
        }
        return null;
    }
    


    // converte a lista encadeada em uma fila (populando a partir do CSV, requisito)
    public Fila<Curso> buildFila() throws Exception {
        Fila<Curso> fila = new Fila<>();
        for (int i = 0; i < lista.size(); i++) {
            fila.insert(lista.get(i));
        }
        return fila;
    }

}
