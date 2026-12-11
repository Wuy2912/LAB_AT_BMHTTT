package week_05;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

public class frm_SHA extends javax.swing.JFrame {

    private JTextArea txt_plaintext;
    private JButton btn_sha;
    private JTextArea txt_sha1;
    private JTextArea txt_sha256;
    private JTextArea txt_sha512;
    private JLabel lbl_status;

    public frm_SHA() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("SHA Hash");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(16, 20, 16, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(6, 4, 6, 4);

        // Tiêu đề
        JLabel lblTitle = new JLabel("HỌ HÀM BĂM SHA (SHA-1, SHA-256, SHA-512)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(620, 34));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 4, 12, 4);
        root.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(6, 4, 6, 4);

        // Plaintext
        JLabel lblPlaintext = new JLabel("Plaintext:");
        lblPlaintext.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        root.add(lblPlaintext, gbc);

        txt_plaintext = new JTextArea(2, 40);
        txt_plaintext.setLineWrap(true);
        JScrollPane scrollPlaintext = new JScrollPane(txt_plaintext);
        scrollPlaintext.setPreferredSize(new Dimension(520, 60));
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        root.add(scrollPlaintext, gbc);

        // Nút SHA Hash
        btn_sha = new JButton("SHA Hash");
        btn_sha.setPreferredSize(new Dimension(130, 30));
        btn_sha.addActionListener(this::btn_shaActionPerformed);
        gbc.gridx = 1;
        gbc.gridy = 2;
        root.add(btn_sha, gbc);

        // SHA-1
        JLabel lblSha1 = new JLabel("SHA-1:");
        lblSha1.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        root.add(lblSha1, gbc);

        txt_sha1 = new JTextArea(1, 40);
        txt_sha1.setLineWrap(true);
        txt_sha1.setEditable(false);
        JScrollPane scrollSha1 = new JScrollPane(txt_sha1);
        scrollSha1.setPreferredSize(new Dimension(520, 40));
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.WEST;
        root.add(scrollSha1, gbc);

        // SHA-256
        JLabel lblSha256 = new JLabel("SHA-256:");
        lblSha256.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        root.add(lblSha256, gbc);

        txt_sha256 = new JTextArea(1, 40);
        txt_sha256.setLineWrap(true);
        txt_sha256.setEditable(false);
        JScrollPane scrollSha256 = new JScrollPane(txt_sha256);
        scrollSha256.setPreferredSize(new Dimension(520, 40));
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.WEST;
        root.add(scrollSha256, gbc);

        // SHA-512
        JLabel lblSha512 = new JLabel("SHA-512:");
        lblSha512.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        root.add(lblSha512, gbc);

        txt_sha512 = new JTextArea(2, 40);
        txt_sha512.setLineWrap(true);
        txt_sha512.setEditable(false);
        JScrollPane scrollSha512 = new JScrollPane(txt_sha512);
        scrollSha512.setPreferredSize(new Dimension(520, 60));
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.WEST;
        root.add(scrollSha512, gbc);

        // Status
        lbl_status = new JLabel("Nhập văn bản rồi bấm SHA Hash.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.insets = new Insets(10, 4, 0, 4);
        root.add(lbl_status, gbc);

        setContentPane(root);
        pack();
    }

    private void btn_shaActionPerformed(java.awt.event.ActionEvent evt) {
        String text = txt_plaintext.getText();
        try {
            txt_sha1.setText(SHAUtil.sha1(text));
            txt_sha256.setText(SHAUtil.sha256(text));
            txt_sha512.setText(SHAUtil.sha512(text));
            HistoryDao.tryInsertDigest("SHA-1", "TEXT", null, txt_sha1.getText());
            HistoryDao.tryInsertDigest("SHA-512", "TEXT", null, txt_sha512.getText());
            lbl_status.setText("<html>Độ dài: 40 / 64 / 128 ký tự HEX. "
                    + HistoryDao.tryInsertDigest("SHA-256", "TEXT", null, txt_sha256.getText()) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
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
        EventQueue.invokeLater(() -> new frm_SHA().setVisible(true));
    }
}