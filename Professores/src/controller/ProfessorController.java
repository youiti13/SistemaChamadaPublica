package controller;


import model.Professor;
import vitor.lista.encadeada.*;

import java.io.IOException;

public class ProfessorController extends AbstractCSVController {
    private Lista<Professor> lista = new Lista<>();

    public ProfessorController(String path) throws IOException {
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
            if (p.length < 4) continue;
            int pontos;
            try {
                pontos = Integer.parseInt(p[3].trim());
            } catch (NumberFormatException nfe) {
                continue;
            }
            Professor prof = new Professor(p[0].trim(), p[1].trim(), p[2].trim(), pontos);
            try { lista.addLast(prof); } catch (Exception ex) { /* ignore */ }
        }
    }


    public Lista<Professor> all() { return lista; }

    public void saveAll() throws IOException {
        int n = lista.size();
        String[] out = new String[n];
        try {
            for (int i = 0; i < n; i++) out[i] = lista.get(i).toString();
            writeAll(out);
        } catch (Exception e) { throw new IOException(e); }
    }

    public void insert(Professor p) throws IOException {
        try {
            // Verifica duplicidade de CPF
            if (findByCpf(p.getCpf()) != null) {
                throw new IOException("Já existe um professor cadastrado com este CPF: " + p.getCpf());
            }

            lista.addLast(p);
            saveAll();

        } catch (Exception e) {
            throw new IOException(e);
        }
    }


    public void removeByCpf(String cpf) throws Exception {
        for (int i = lista.size() - 1; i >= 0; i--) {
            Professor p = lista.get(i);
            if (p.getCpf().equals(cpf)) lista.remove(i);
        }
        saveAll();
    }

    public Professor findByCpf(String cpf) throws Exception {
        for (int i = 0; i < lista.size(); i++) {
            Professor p = lista.get(i);
            if (p.getCpf().equals(cpf)) return p;
        }
        return null;
    }

    public void updatePontuacao(String cpf, int novaPont) throws Exception {
        for (int i = 0; i < lista.size(); i++) {
            Professor p = lista.get(i);
            if (p.getCpf().equals(cpf)) p.setPontuacao(novaPont);
        }
        saveAll();
    }
    
 // no ProfessorController
    public Professor[] getAllOrdenadosPorPontuacao() throws Exception {
        int n = lista.size();
        Professor[] arr = new Professor[n];
        for (int i = 0; i < n; i++) arr[i] = lista.get(i);

        
        controller.BubbleSort bs = new controller.BubbleSort();
        arr = bs.bubbleSort(arr); // retorna em ordem DECRESCENTE por pontuação

        return arr;
    }



    
    
    
    
}
