package week_05;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

public class frm_KetNoiSQL extends javax.swing.JFrame {

    private JTextField txt_server;
    private JTextField txt_port;
    private JTextField txt_database;
    private JTextField txt_user;
    private JPasswordField txt_password;
    private JButton btn_test;
    private JButton btn_history;
    private JLabel lbl_status;

    public frm_KetNoiSQL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Kết nối Microsoft SQL Server");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(16, 20, 16, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(6, 4, 6, 4);

        JLabel lblTitle = new JLabel("KẾT NỐI MICROSOFT SQL SERVER");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(450, 34));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 4, 14, 4);
        root.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(6, 4, 6, 4);

        // Server
        JLabel lblServer = new JLabel("Server:");
        lblServer.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 1;
        root.add(lblServer, gbc);

        txt_server = new JTextField("127.0.0.1");
        txt_server.setPreferredSize(new Dimension(320, 28));
        gbc.gridx = 1;
        gbc.gridy = 1;
        root.add(txt_server, gbc);

        // Port
        JLabel lblPort = new JLabel("Port:");
        lblPort.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 2;
        root.add(lblPort, gbc);

        txt_port = new JTextField("14333");
        txt_port.setPreferredSize(new Dimension(120, 28));
        gbc.gridx = 1;
        gbc.gridy = 2;
        root.add(txt_port, gbc);

        // Database
        JLabel lblDatabase = new JLabel("Database:");
        lblDatabase.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 3;
        root.add(lblDatabase, gbc);

        txt_database = new JTextField("LAB5_HamBam");
        txt_database.setPreferredSize(new Dimension(320, 28));
        gbc.gridx = 1;
        gbc.gridy = 3;
        root.add(txt_database, gbc);

        // User
        JLabel lblUser = new JLabel("User:");
        lblUser.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 4;
        root.add(lblUser, gbc);

        txt_user = new JTextField("lab5_user");
        txt_user.setPreferredSize(new Dimension(320, 28));
        gbc.gridx = 1;
        gbc.gridy = 4;
        root.add(txt_user, gbc);

        // Password
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 5;
        root.add(lblPassword, gbc);

        txt_password = new JPasswordField();
        txt_password.setPreferredSize(new Dimension(320, 28));
        gbc.gridx = 1;
        gbc.gridy = 5;
        root.add(txt_password, gbc);

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btn_test = new JButton("Test Connection");
        btn_test.setPreferredSize(new Dimension(150, 30));
        btn_test.addActionListener(this::btn_testActionPerformed);

        btn_history = new JButton("Xem lịch sử");
        btn_history.setPreferredSize(new Dimension(130, 30));
        btn_history.addActionListener(this::btn_historyActionPerformed);

        btnPanel.add(btn_test);
        btnPanel.add(javax.swing.Box.createHorizontalStrut(12));
        btnPanel.add(btn_history);

        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.insets = new Insets(10, 4, 10, 4);
        root.add(btnPanel, gbc);

        // Status
        lbl_status = new JLabel("Chưa kết nối.");
        lbl_status.setPreferredSize(new Dimension(450, 40));
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(8, 4, 0, 4);
        root.add(lbl_status, gbc);

        setContentPane(root);
        pack();
    }

    private void btn_testActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            DbConfig.set(txt_server.getText().trim(), port, txt_database.getText().trim(),
                    txt_user.getText().trim(), txt_password.getPassword());
            lbl_status.setText("<html>" + DbConfig.test() + "</html>");
        } catch (Exception ex) {
            DbConfig.clear();
            lbl_status.setText("<html>Kết nối thất bại: " + ex.getMessage() + "</html>");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Không kết nối được SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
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
        EventQueue.invokeLater(() -> new frm_KetNoiSQL().setVisible(true));
    }
}