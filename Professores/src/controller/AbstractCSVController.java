package controller;

import java.io.*;
import vitor.lista.encadeada.Lista;

public abstract class AbstractCSVController {

    protected String path;
    protected String SEP = ";";

    protected void ensureFileExists() throws IOException {
        File f = new File(path);
        if (!f.exists()) {
            File parent = f.getParentFile();
            if (parent != null && !parent.exists()) parent.mkdirs();
            f.createNewFile();
        }
    }

    // SALVA TUDO 
    protected void writeAll(String[] lines) throws IOException {

        ensureFileExists();

        File tmp = new File(path + ".tmp");
        File orig = new File(path);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tmp, false))) {
            for (int i = 0; i < lines.length; i++) {
                String l = (lines[i] == null ? "" : lines[i]);
                bw.write(l);
                if (i < lines.length - 1) {
                    bw.newLine();
                }
            }
        }

        if (orig.exists()) orig.delete();
        tmp.renameTo(orig);
    }

    // LÊ TODAS AS LINHAS 
    protected String[] readAllLines() throws IOException {

        ensureFileExists();
        Lista<String> lista = new Lista<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    try { lista.addLast(line); } catch (Exception ignore) {}
                }
            }
        }

        // converter Lista<String> → String[]
        int n = lista.size();
        String[] out = new String[n];
        try {
            for (int i = 0; i < n; i++) {
                out[i] = lista.get(i);
            }
        } catch (Exception ignore) {}

        return out;
    }
}
