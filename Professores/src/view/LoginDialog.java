package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import vitor.lista.encadeada.Lista;

public class LoginDialog extends JDialog {

    private boolean authenticated = false;

    public LoginDialog(Frame parent) {
        super(parent, "Login - Funcionário", true);
        initUI();
        setLocationRelativeTo(parent);
    }

    private void initUI() {

        JPanel panel = new JPanel(new BorderLayout(5,5));
        JPanel fields = new JPanel(new GridLayout(2,2,5,5));

        fields.add(new JLabel("Usuário:"));
        JTextField tfUser = new JTextField();
        fields.add(tfUser);

        fields.add(new JLabel("Senha:"));
        JPasswordField pf = new JPasswordField();
        fields.add(pf);

        panel.add(fields, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnLogin = new JButton("Entrar");
        JButton btnCancel = new JButton("Cancelar");

        buttons.add(btnLogin);
        buttons.add(btnCancel);

        panel.add(buttons, BorderLayout.SOUTH);

        getContentPane().add(panel);
        pack();

        // ---- CARREGAR CREDENCIAIS USANDO LISTA ----
        Lista<String[]> credList = new Lista<>();

        File f = new File("funcionarios.csv");
        if (f.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty()) continue;

                    String[] p = line.split(";");
                    if (p.length >= 2) {
                        try { credList.addLast(new String[]{p[0], p[1]}); } catch (Exception ignore) {}
                    }
                }
            } catch (Exception ignore) {}
        }

        // Fallback se o arquivo estiver vazio
        try {
            if (credList.size() == 0) {
                credList.addLast(new String[]{"funcionario", "senha123"});
            }
        } catch (Exception ignore) {}

        // ---- BOTÃO LOGIN ----
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String user = tfUser.getText();
                String pass = new String(pf.getPassword());
                boolean ok = false;

                try {
                    for (int i = 0; i < credList.size(); i++) {
                        String[] dados = credList.get(i);
                        if (dados[0].equals(user) && dados[1].equals(pass)) {
                            ok = true;
                            break;
                        }
                    }
                } catch (Exception ignore) {}

                if (ok) {
                    authenticated = true;
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(LoginDialog.this,
                        "Credenciais inválidas.",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnCancel.addActionListener(e -> {
            authenticated = false;
            dispose();
        });

        getRootPane().setDefaultButton(btnLogin);
    }

    public boolean isAuthenticated() {
        return authenticated;
    }
}
