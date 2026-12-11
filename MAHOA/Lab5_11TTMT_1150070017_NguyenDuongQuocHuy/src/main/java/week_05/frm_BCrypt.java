package week_05;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

public class frm_BCrypt extends javax.swing.JFrame {

    private JTextField txt_user;
    private JPasswordField txt_password;
    private JButton btn_hash;
    private JButton btn_verify;
    private JTextArea txt_hash;
    private JButton btn_register;
    private JButton btn_login;
    private JLabel lbl_result;
    private JLabel lbl_status;

    public frm_BCrypt() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("BCrypt Password");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(16, 20, 16, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(6, 4, 6, 4);

        // Tiêu đề
        JLabel lblTitle = new JLabel("BĂM MẬT KHẨU BẰNG BCRYPT");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(620, 34));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 4, 12, 4);
        root.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(6, 4, 6, 4);

        // Username
        JLabel lblUser = new JLabel("Username:");
        lblUser.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 1;
        root.add(lblUser, gbc);

        txt_user = new JTextField("sinhvien01");
        txt_user.setPreferredSize(new Dimension(250, 28));
        gbc.gridx = 1;
        gbc.gridy = 1;
        root.add(txt_user, gbc);

        // Password + ghi chú
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 2;
        root.add(lblPassword, gbc);

        JPanel passPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        txt_password = new JPasswordField();
        txt_password.setPreferredSize(new Dimension(250, 28));

        JLabel lblHint = new JLabel("(ít nhất 8 ký tự)");
        lblHint.setPreferredSize(new Dimension(250, 22));

        passPanel.add(txt_password);
        passPanel.add(Box.createHorizontalStrut(12));
        passPanel.add(lblHint);

        gbc.gridx = 1;
        gbc.gridy = 2;
        root.add(passPanel, gbc);

        // Nút Hash / Verify
        JPanel hashBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btn_hash = new JButton("Hash Password");
        btn_hash.setPreferredSize(new Dimension(140, 30));
        btn_hash.addActionListener(this::btn_hashActionPerformed);

        btn_verify = new JButton("Verify Password");
        btn_verify.setPreferredSize(new Dimension(150, 30));
        btn_verify.addActionListener(this::btn_verifyActionPerformed);

        hashBtnPanel.add(btn_hash);
        hashBtnPanel.add(Box.createHorizontalStrut(12));
        hashBtnPanel.add(btn_verify);

        gbc.gridx = 1;
        gbc.gridy = 3;
        root.add(hashBtnPanel, gbc);

        // BCrypt hash
        JLabel lblHash = new JLabel("BCrypt hash:");
        lblHash.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        root.add(lblHash, gbc);

        txt_hash = new JTextArea(2, 42);
        txt_hash.setLineWrap(true);
        txt_hash.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollHash = new JScrollPane(txt_hash);
        scrollHash.setPreferredSize(new Dimension(520, 46));
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.WEST;
        root.add(scrollHash, gbc);

        // Nút Register SQL / Login SQL
        JPanel sqlBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btn_register = new JButton("Register SQL");
        btn_register.setPreferredSize(new Dimension(140, 30));
        btn_register.addActionListener(this::btn_registerActionPerformed);

        btn_login = new JButton("Login SQL");
        btn_login.setPreferredSize(new Dimension(150, 30));
        btn_login.addActionListener(this::btn_loginActionPerformed);

        sqlBtnPanel.add(btn_register);
        sqlBtnPanel.add(Box.createHorizontalStrut(12));
        sqlBtnPanel.add(btn_login);

        gbc.gridx = 1;
        gbc.gridy = 5;
        root.add(sqlBtnPanel, gbc);

        // Kết quả
        JLabel lblKetQua = new JLabel("Kết quả:");
        lblKetQua.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 6;
        root.add(lblKetQua, gbc);

        lbl_result = new JLabel("");
        lbl_result.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lbl_result.setPreferredSize(new Dimension(380, 38));
        gbc.gridx = 1;
        gbc.gridy = 6;
        root.add(lbl_result, gbc);

        // Status
        lbl_status = new JLabel("Nhập mật khẩu rồi bấm Hash Password.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        gbc.gridx = 1;
        gbc.gridy = 7;
        gbc.insets = new Insets(8, 4, 0, 4);
        root.add(lbl_status, gbc);

        setContentPane(root);
        pack();
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            long start = System.currentTimeMillis();
            String hash = BCryptUtil.hash(password);
            txt_hash.setText(hash);
            lbl_result.setText("");
            lbl_status.setText("Băm mất " + (System.currentTimeMillis() - start)
                    + " ms. Bấm lại: chuỗi khác (salt mới).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Mật khẩu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = BCryptUtil.verify(password, txt_hash.getText().trim());
            lbl_result.setText(ok ? "ĐÚNG mật khẩu" : "SAI mật khẩu");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_registerActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            UserDao.register(txt_user.getText(), password);
            lbl_result.setText("");
            lbl_status.setText("Đăng ký thành công (SQL Server chỉ lưu chuỗi BCrypt).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = UserDao.login(txt_user.getText(), password);
            lbl_result.setText(ok ? "ĐĂNG NHẬP THÀNH CÔNG" : "SAI USERNAME/MẬT KHẨU");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
        }
        EventQueue.invokeLater(() -> new frm_BCrypt().setVisible(true));
    }
}