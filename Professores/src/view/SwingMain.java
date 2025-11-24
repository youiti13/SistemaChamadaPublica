package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import controller.*;
import model.*;
import vitor.lista.encadeada.Lista;

import java.awt.*;

public class SwingMain extends JFrame {

    private CursoController cursoCtrl;
    private DisciplinaController discCtrl;
    private ProfessorController profCtrl;
    private InscricaoController inscCtrl;
    private ProcessoController procCtrl;

    public SwingMain(String pathCursos, String pathDisciplinas, String pathProf, String pathInscr) throws Exception {
        super("Sistema de Chamada Pública (Swing)");

        cursoCtrl = new CursoController(pathCursos);
        discCtrl = new DisciplinaController(pathDisciplinas);
        profCtrl = new ProfessorController(pathProf);
        inscCtrl = new InscricaoController(pathInscr);
        procCtrl = new ProcessoController(cursoCtrl, discCtrl, profCtrl, inscCtrl);

        initUI();
    }

    private void initUI() {

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        tabs.add("Cursos", panelCursos());
        tabs.add("Disciplinas", panelDisciplinas());
        tabs.add("Professores", panelProfessores());
        tabs.add("Inscrições", panelInscricoes());
        tabs.add("Consultas", panelConsultas());
        tabs.add("Ranking (Inscritos)", panelConsultaInscritos());
        tabs.add("Processos Abertos (Hash)", panelProcessosAbertos());

        add(tabs, BorderLayout.CENTER);
    }

    private void showError(Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE);
    }

    /* =======================================================================
     *                    🔹 PAINEL DE CURSOS
     * ======================================================================= */
    private JPanel panelCursos() {

        JPanel p = new JPanel(new BorderLayout());
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnRefresh = new JButton("Atualizar");
        JButton btnAdd = new JButton("Adicionar");
        JButton btnRemove = new JButton("Remover");

        top.add(btnRefresh);
        top.add(btnAdd);
        top.add(btnRemove);

        p.add(top, BorderLayout.NORTH);

        JTable table = new JTable();
        JScrollPane scroll = new JScrollPane(table);
        p.add(scroll, BorderLayout.CENTER);

        btnRefresh.addActionListener(e -> {
            try {
                Lista<Curso> lista = cursoCtrl.all();
                Object[][] rows = new Object[lista.size()][3];
                for (int i = 0; i < lista.size(); i++) {
                    Curso c = lista.get(i);
                    rows[i][0] = c.getCodigo();
                    rows[i][1] = c.getNome();
                    rows[i][2] = c.getArea();
                }
                table.setModel(new DefaultTableModel(
                        rows,
                        new String[]{"Código", "Nome", "Área"}
                ));
            } catch (Exception ex) { showError(ex); }
        });

        btnAdd.addActionListener(e -> {
            try {
                String c = JOptionPane.showInputDialog(this, "Código:");
                if (c == null) return;

                String n = JOptionPane.showInputDialog(this, "Nome:");
                if (n == null) return;

                String a = JOptionPane.showInputDialog(this, "Área:");
                if (a == null) return;

                cursoCtrl.insert(new Curso(c.trim(), n.trim(), a.trim()));
                btnRefresh.doClick();

            } catch (Exception ex) { showError(ex); }
        });

        btnRemove.addActionListener(e -> {
            try {
                String c = JOptionPane.showInputDialog(this, "Código:");
                if (c == null) return;

                cursoCtrl.removeByCodigo(c.trim());
                btnRefresh.doClick();

            } catch (Exception ex) { showError(ex); }
        });

        btnRefresh.doClick();
        return p;
    }

    /* =======================================================================
     *                    🔹 PAINEL DE DISCIPLINAS
     * ======================================================================= */
    private JPanel panelDisciplinas() {

        JPanel p = new JPanel(new BorderLayout());
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnRefresh = new JButton("Atualizar");
        JButton btnAdd = new JButton("Adicionar");
        JButton btnRemove = new JButton("Remover (cascata)");

        top.add(btnRefresh);
        top.add(btnAdd);
        top.add(btnRemove);

        p.add(top, BorderLayout.NORTH);

        JTable table = new JTable();
        p.add(new JScrollPane(table), BorderLayout.CENTER);

        btnRefresh.addActionListener(e -> {
            try {
                Lista<Disciplina> lista = discCtrl.all();
                Object[][] rows = new Object[lista.size()][6];
                for (int i = 0; i < lista.size(); i++) {
                    Disciplina d = lista.get(i);
                    rows[i][0] = d.getCodigo();
                    rows[i][1] = d.getNome();
                    rows[i][2] = d.getDiaSemana();
                    rows[i][3] = d.getHorarioInicio();
                    rows[i][4] = d.getHorasDiarias();
                    rows[i][5] = d.getCodigoCurso();
                }
                table.setModel(new DefaultTableModel(
                        rows,
                        new String[]{"Código", "Nome", "Dia", "Início", "Horas", "Curso"}
                ));
            } catch (Exception ex) { showError(ex); }
        });

        btnAdd.addActionListener(e -> {
            try {

                String cod = JOptionPane.showInputDialog(this, "Código:");
                if (cod == null) return;

                String nom = JOptionPane.showInputDialog(this, "Nome:");
                if (nom == null) return;

                String dia = JOptionPane.showInputDialog(this, "Dia da semana:");
                if (dia == null) return;

                String hor = JOptionPane.showInputDialog(this, "Horário de início:");
                if (hor == null) return;

                int horas = Integer.parseInt(JOptionPane.showInputDialog(this, "Horas diárias:"));
                String codCurso = JOptionPane.showInputDialog(this, "Código do curso:");
                if (codCurso == null) return;

                // chama insert com verificação de existência do curso
                discCtrl.insert(
                        new Disciplina(cod.trim(), nom.trim(), dia.trim(), hor.trim(), horas, codCurso.trim()),
                        cursoCtrl
                );

                btnRefresh.doClick();

            } catch (Exception ex) { showError(ex); }
        });


        btnRemove.addActionListener(e -> {
            try {
                String cod = JOptionPane.showInputDialog(this, "Código:");
                if (cod == null) return;

                procCtrl.removerDisciplinaComInscricoes(cod);
                btnRefresh.doClick();

            } catch (Exception ex) { showError(ex); }
        });

        btnRefresh.doClick();
        return p;
    }

    /* =======================================================================
     *                    🔹 PAINEL DE PROFESSORES
     * ======================================================================= */
    private JPanel panelProfessores() {

        JPanel p = new JPanel(new BorderLayout());
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnRefresh = new JButton("Atualizar");
        JButton btnAdd = new JButton("Adicionar");
        JButton btnRemove = new JButton("Remover");
        JButton btnPts = new JButton("Atualizar Pontuação");

        top.add(btnRefresh);
        top.add(btnAdd);
        top.add(btnRemove);
        top.add(btnPts);

        p.add(top, BorderLayout.NORTH);

        JTable table = new JTable();
        p.add(new JScrollPane(table), BorderLayout.CENTER);

        btnRefresh.addActionListener(e -> {
            try {
                Professor[] lista = profCtrl.getAllOrdenadosPorPontuacao();

                Object[][] rows = new Object[lista.length][4];

                for (int i = 0; i < lista.length; i++) {
                    Professor prof = lista[i];
                    rows[i][0] = prof.getCpf();
                    rows[i][1] = prof.getNome();
                    rows[i][2] = prof.getAreaInscricao();
                    rows[i][3] = prof.getPontuacao();
                }

                table.setModel(
                        new DefaultTableModel(
                                rows,
                                new String[]{"CPF", "Nome", "Área", "Pontuação"}
                        )
                );

            } catch (Exception e1) {
                showError(e1);
            }
        });

        btnAdd.addActionListener(e -> {
            try {
                String cpf = JOptionPane.showInputDialog(this, "CPF:");
                if (cpf == null) return;

                String nom = JOptionPane.showInputDialog(this, "Nome:");
                if (nom == null) return;

                String area = JOptionPane.showInputDialog(this, "Área:");
                if (area == null) return;

                int pts = Integer.parseInt(JOptionPane.showInputDialog(this, "Pontuação:"));

                profCtrl.insert(new Professor(cpf, nom, area, pts));
                btnRefresh.doClick();

            } catch (Exception ex) { showError(ex); }
        });

        btnRemove.addActionListener(e -> {
            try {
                String cpf = JOptionPane.showInputDialog(this, "CPF:");
                if (cpf == null) return;

                profCtrl.removeByCpf(cpf.trim());
                btnRefresh.doClick();
            } catch (Exception ex) { showError(ex); }
        });

        btnPts.addActionListener(e -> {
            try {
                String cpf = JOptionPane.showInputDialog(this, "CPF:");
                if (cpf == null) return;

                int pts = Integer.parseInt(JOptionPane.showInputDialog(this, "Nova pontuação:"));

                profCtrl.updatePontuacao(cpf.trim(), pts);
                btnRefresh.doClick();

            } catch (Exception ex) { showError(ex); }
        });

        btnRefresh.doClick();
        return p;
    }

    /* =======================================================================
     *                    🔹 PAINEL DE INSCRIÇÕES
     * ======================================================================= */
    private JPanel panelInscricoes() {

        JPanel p = new JPanel(new BorderLayout());
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnRefresh = new JButton("Atualizar");
        JButton btnAdd = new JButton("Inscrever");
        JButton btnRemove = new JButton("Remover");

        top.add(btnRefresh);
        top.add(btnAdd);
        top.add(btnRemove);

        p.add(top, BorderLayout.NORTH);

        JTable table = new JTable();
        p.add(new JScrollPane(table), BorderLayout.CENTER);

        btnRefresh.addActionListener(e -> {
            try {
                Lista<Inscricao> lista = inscCtrl.all();
                Object[][] rows = new Object[lista.size()][7];

                for (int i = 0; i < lista.size(); i++) {

                    Inscricao ins = lista.get(i);

                    // Dados do professor
                    Professor pr = profCtrl.findByCpf(ins.getCpfProfessor());

                    // Dados da disciplina
                    Disciplina ds = discCtrl.findByCodigo(ins.getCodigoDisciplina());

                    rows[i][0] = ins.getCpfProfessor();
                    rows[i][1] = (pr != null ? pr.getNome() : "N/D");
                    rows[i][2] = (pr != null ? pr.getAreaInscricao() : "N/D");
                    rows[i][3] = (pr != null ? pr.getPontuacao() : "N/D");

                    rows[i][4] = ins.getCodigoDisciplina();
                    rows[i][5] = (ds != null ? ds.getNome() : "N/D");

                    rows[i][6] = ins.getCodigoProcesso();
                }

                table.setModel(new DefaultTableModel(
                        rows,
                        new String[]{
                                "CPF", "Nome do Professor", "Área", "Pontuação",
                                "Disciplina", "Nome Disciplina", "Processo"
                        }
                ));

            } catch (Exception ex) {
                showError(ex);
            }
        });


        btnAdd.addActionListener(e -> {
            try {

                String cpf = JOptionPane.showInputDialog(this, "CPF:");
                if (cpf == null) return;

                String codD = JOptionPane.showInputDialog(this, "Codigo da Disciplina:");
                if (codD == null) return;

                String codP = JOptionPane.showInputDialog(this, "Processo:");
                if (codP == null) return;

                Professor pr = profCtrl.findByCpf(cpf);
                Disciplina ds = discCtrl.findByCodigo(codD);

                if (pr == null) {
                    JOptionPane.showMessageDialog(this, "Professor não existe.");
                    return;
                }
                if (ds == null) {
                    JOptionPane.showMessageDialog(this, "Disciplina não existe.");
                    return;
                }

                inscCtrl.insert(new Inscricao(cpf, codD, codP));
                btnRefresh.doClick();

            } catch (Exception ex) { showError(ex); }
        });

        btnRemove.addActionListener(e -> {
            try {

                String cpf = JOptionPane.showInputDialog(this, "CPF:");
                if (cpf == null) return;

                String codD = JOptionPane.showInputDialog(this, "Disciplina:");
                if (codD == null) return;

                String codP = JOptionPane.showInputDialog(this, "Processo:");
                if (codP == null) return;

                Lista<Inscricao> all = inscCtrl.all();

                for (int i = all.size() - 1; i >= 0; i--) {

                    Inscricao in = all.get(i);

                    if (in.getCpfProfessor().equals(cpf) &&
                        in.getCodigoDisciplina().equals(codD) &&
                        in.getCodigoProcesso().equals(codP)) {

                        all.remove(i);
                    }
                }

                inscCtrl.saveAll();
                btnRefresh.doClick();

            } catch (Exception ex) { showError(ex); }
        });

        btnRefresh.doClick();
        return p;
    }

    /* =======================================================================
     *                    🔹 ABA CONSULTAS (NOVA)
     * ======================================================================= */
    private JPanel panelConsultas() {

        JPanel p = new JPanel(new BorderLayout());
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));

        String[] tipos = {"Cursos", "Disciplinas", "Professores", "Inscrições"};

        JComboBox<String> combo = new JComboBox<>(tipos);
        JButton btn = new JButton("Mostrar");

        top.add(new JLabel("Tipo:"));
        top.add(combo);
        top.add(btn);

        p.add(top, BorderLayout.NORTH);

        JTable table = new JTable();
        p.add(new JScrollPane(table), BorderLayout.CENTER);

        btn.addActionListener(e -> {

            try {
                String t = combo.getSelectedItem().toString();

                switch (t) {

                    case "Cursos": {
                        Lista<Curso> lista = cursoCtrl.all();
                        Object[][] rows = new Object[lista.size()][3];
                        for (int i = 0; i < lista.size(); i++) {
                            Curso c = lista.get(i);
                            rows[i][0] = c.getCodigo();
                            rows[i][1] = c.getNome();
                            rows[i][2] = c.getArea();
                        }
                        table.setModel(new DefaultTableModel(rows, new String[]{"Código", "Nome", "Área"}));
                        break;
                    }

                    case "Disciplinas": {
                        Lista<Disciplina> lista = discCtrl.all();
                        Object[][] rows = new Object[lista.size()][6];
                        for (int i = 0; i < lista.size(); i++) {
                            Disciplina d = lista.get(i);
                            rows[i][0] = d.getCodigo();
                            rows[i][1] = d.getNome();
                            rows[i][2] = d.getDiaSemana();
                            rows[i][3] = d.getHorarioInicio();
                            rows[i][4] = d.getHorasDiarias();
                            rows[i][5] = d.getCodigoCurso();
                        }
                        table.setModel(new DefaultTableModel(rows,
                                new String[]{"Código", "Nome", "Dia", "Início", "Horas", "Curso"}));
                        break;
                    }

                    case "Professores": {
                        Lista<Professor> lista = profCtrl.all();
                        Object[][] rows = new Object[lista.size()][4];
                        for (int i = 0; i < lista.size(); i++) {
                            Professor pr = lista.get(i);
                            rows[i][0] = pr.getCpf();
                            rows[i][1] = pr.getNome();
                            rows[i][2] = pr.getAreaInscricao();
                            rows[i][3] = pr.getPontuacao();
                        }
                        table.setModel(new DefaultTableModel(rows,
                                new String[]{"CPF", "Nome", "Área", "Pontuação"}));
                        break;
                    }

                    case "Inscrições": {
                        Lista<Inscricao> lista = inscCtrl.all();
                        Object[][] rows = new Object[lista.size()][7];

                        for (int i = 0; i < lista.size(); i++) {
                            Inscricao ins = lista.get(i);
                            Professor pr = profCtrl.findByCpf(ins.getCpfProfessor());
                            Disciplina ds = discCtrl.findByCodigo(ins.getCodigoDisciplina());

                            rows[i][0] = ins.getCpfProfessor();
                            rows[i][1] = (pr != null ? pr.getNome() : "N/D");
                            rows[i][2] = (pr != null ? pr.getAreaInscricao() : "N/D");
                            rows[i][3] = (pr != null ? pr.getPontuacao() : "N/D");

                            rows[i][4] = ins.getCodigoDisciplina();
                            rows[i][5] = (ds != null ? ds.getNome() : "N/D");

                            rows[i][6] = ins.getCodigoProcesso();
                        }

                        table.setModel(new DefaultTableModel(
                                rows,
                                new String[]{
                                        "CPF", "Nome do Professor", "Área", "Pontuação",
                                        "Disciplina", "Nome Disciplina", "Processo"
                                }
                        ));
                        break;
                    }

                }

            } catch (Exception ex) { showError(ex); }
        });

        return p;
    }

    /* =======================================================================
     *                    🔹 TELA: RANKING DE INSCRITOS (POR DISCIPLINA)
     * ======================================================================= */
    private JPanel panelConsultaInscritos() {
        JPanel p = new JPanel(new BorderLayout());
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnByDisc = new JButton("Selecionar Disciplina");
        JButton btnRefresh = new JButton("Mostrar Ranking");

        top.add(btnByDisc);
        top.add(btnRefresh);

        p.add(top, BorderLayout.NORTH);

        JTable table = new JTable();
        p.add(new JScrollPane(table), BorderLayout.CENTER);

        // guarda a última disciplina selecionada
        final String[] selectedDisc = { null };

        btnByDisc.addActionListener(e -> {
            try {
                String cod = JOptionPane.showInputDialog(this, "Código da disciplina:");
                if (cod == null) return;
                selectedDisc[0] = cod.trim();
                JOptionPane.showMessageDialog(this, "Disciplina selecionada: " + selectedDisc[0]);
            } catch (Exception ex) { showError(ex); }
        });

        btnRefresh.addActionListener(e -> {
            try {
                if (selectedDisc[0] == null) {
                    JOptionPane.showMessageDialog(this, "Selecione primeiro a disciplina (botão 'Selecionar Disciplina').");
                    return;
                }

                // verifica se disciplina existe
                Disciplina dd = discCtrl.findByCodigo(selectedDisc[0]);
                if (dd == null) {
                    JOptionPane.showMessageDialog(this, "Disciplina não encontrada: " + selectedDisc[0]);
                    return;
                }

                // usa ProcessoController para obter o ranking (já ordenado por pontuação)
                Professor[] profs = procCtrl.inscritosOrdenadosPorPontuacao(selectedDisc[0]);

                Object[][] rows = new Object[profs.length][4];
                for (int i = 0; i < profs.length; i++) {
                    Professor pr = profs[i];
                    rows[i][0] = pr.getCpf();
                    rows[i][1] = pr.getNome();
                    rows[i][2] = pr.getAreaInscricao();
                    rows[i][3] = pr.getPontuacao();
                }

                table.setModel(new DefaultTableModel(
                        rows,
                        new String[]{"CPF", "Nome", "Área", "Pontuação"}
                ));

            } catch (Exception ex) { showError(ex); }
        });

        return p;
    }

    /* =======================================================================
     *                    🔹 TELA: PROCESSOS ABERTOS (HASH)
     * ======================================================================= */

    // Hash simples para Disciplina com sondagem linear
    private static class HashDisciplinas {
        private Disciplina[] tabela;
        private int capacidade;
        public HashDisciplinas(int capacidade) {
            this.capacidade = Math.max(3, capacidade);
            this.tabela = new Disciplina[this.capacidade];
        }

        private int hash(String key) {
            int h = 0;
            for (int i = 0; i < key.length(); i++) {
                h = (h * 31 + key.charAt(i)) & 0x7fffffff;
            }
            return h % capacidade;
        }

        public void inserir(Disciplina d) {
            if (d == null || d.getCodigo() == null) return;
            int pos = hash(d.getCodigo());
            int start = pos;
            while (tabela[pos] != null) {
                // evita duplicatas: se mesmo código, substitui
                if (tabela[pos].getCodigo().equals(d.getCodigo())) {
                    tabela[pos] = d;
                    return;
                }
                pos = (pos + 1) % capacidade;
                if (pos == start) return; // tabela cheia
            }
            tabela[pos] = d;
        }

        public Disciplina[] getAll() {
            return tabela;
        }
    }

    private JPanel panelProcessosAbertos() {
        JPanel p = new JPanel(new BorderLayout());
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnRefresh = new JButton("Atualizar Hash");
        JButton btnShow = new JButton("Mostrar Tabela");

        top.add(btnRefresh);
        top.add(btnShow);

        p.add(top, BorderLayout.NORTH);

        JTable table = new JTable();
        p.add(new JScrollPane(table), BorderLayout.CENTER);

        // instância inicial da hash (tamanho padrão)
        final HashDisciplinas[] hashRef = { new HashDisciplinas(17) };

        btnRefresh.addActionListener(e -> {
            try {
                Disciplina[] arr = procCtrl.disciplinasComProcessosAbertos();
                // cria tabela com tamanho próximo ao dobro do arr para reduzir colisões
                int size = Math.max(7, arr.length * 2);
                HashDisciplinas h = new HashDisciplinas(size);

                for (Disciplina d : arr) {
                    if (d != null) h.inserir(d);
                }

                hashRef[0] = h;
                JOptionPane.showMessageDialog(this, "Hash atualizada com " + arr.length + " disciplinas (capacidade " + size + ").");
            } catch (Exception ex) { showError(ex); }
        });

        btnShow.addActionListener(e -> {
            try {
                Disciplina[] tableArr = hashRef[0].getAll();
                int n = tableArr.length;
                Object[][] rows = new Object[n][6]; // índice + dados da disciplina

                for (int i = 0; i < n; i++) {
                    Disciplina d = tableArr[i];
                    rows[i][0] = i; // índice da tabela de espalhamento
                    if (d != null) {
                        rows[i][1] = d.getCodigo();
                        rows[i][2] = d.getNome();
                        rows[i][3] = d.getCodigoCurso();
                        rows[i][4] = d.getDiaSemana();
                        rows[i][5] = d.getHorarioInicio() + " (" + d.getHorasDiarias() + "h)";
                    } else {
                        rows[i][1] = "";
                        rows[i][2] = "";
                        rows[i][3] = "";
                        rows[i][4] = "";
                        rows[i][5] = "";
                    }
                }

                table.setModel(new DefaultTableModel(
                        rows,
                        new String[]{"Índice", "Código", "Nome", "Curso", "Dia", "Horário (Horas)"}
                ));

            } catch (Exception ex) { showError(ex); }
        });

        // inicializa hash com dados atuais (se houver)
        btnRefresh.doClick();
        btnShow.doClick();

        return p;
    }

    /* =======================================================================
     *                                MAIN
     * ======================================================================= */
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            try {

                LoginDialog login = new LoginDialog(null);
                login.setVisible(true);

                if (!login.isAuthenticated()) {
                    JOptionPane.showMessageDialog(null, "Não autorizado.");
                    System.exit(0);
                }

                SwingMain frame = new SwingMain(
                        "cursos.csv",
                        "disciplinas.csv",
                        "professor.csv",
                        "inscricoes.csv"
                );

                frame.setVisible(true);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }
}
