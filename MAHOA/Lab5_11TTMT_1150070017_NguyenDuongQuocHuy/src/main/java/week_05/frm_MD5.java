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
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

public class frm_MD5 extends javax.swing.JFrame {

    private JTextArea txt_plaintext;
    private JButton btn_md5;
    private JTextField txt_hash;
    private JLabel lbl_status;

    public frm_MD5() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("MD5 Hash");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(16, 20, 16, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(6, 4, 6, 4);

        // Tiêu đề
        JLabel lblTitle = new JLabel("HÀM BĂM MD5");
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

        txt_plaintext = new JTextArea(3, 40);
        txt_plaintext.setLineWrap(true);
        JScrollPane scrollPlaintext = new JScrollPane(txt_plaintext);
        scrollPlaintext.setPreferredSize(new Dimension(520, 70));
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        root.add(scrollPlaintext, gbc);

        // Nút MD5 Hash + ghi chú
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btn_md5 = new JButton("MD5 Hash");
        btn_md5.setPreferredSize(new Dimension(130, 30));
        btn_md5.addActionListener(this::btn_md5ActionPerformed);

        JLabel lblNote = new JLabel("(kết quả: 128 bit = 32 ký tự HEX)");
        lblNote.setPreferredSize(new Dimension(380, 22));

        actionPanel.add(btn_md5);
        actionPanel.add(Box.createHorizontalStrut(12));
        actionPanel.add(lblNote);

        gbc.gridx = 1;
        gbc.gridy = 2;
        root.add(actionPanel, gbc);

        // MD5 output
        JLabel lblMd5 = new JLabel("MD5:");
        lblMd5.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 3;
        root.add(lblMd5, gbc);

        txt_hash = new JTextField();
        txt_hash.setEditable(false);
        txt_hash.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txt_hash.setPreferredSize(new Dimension(520, 28));
        gbc.gridx = 1;
        gbc.gridy = 3;
        root.add(txt_hash, gbc);

        // Status
        lbl_status = new JLabel("Nhập văn bản rồi bấm MD5 Hash.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.insets = new Insets(10, 4, 0, 4);
        root.add(lbl_status, gbc);

        setContentPane(root);
        pack();
    }

    private void btn_md5ActionPerformed(java.awt.event.ActionEvent evt) {
        String text = txt_plaintext.getText();
        try {
            String hash = MD5Util.md5(text);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Độ dài " + hash.length() + " ký tự HEX. "
                    + HistoryDao.tryInsertDigest("MD5", "TEXT", null, hash) + "</html>");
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
        EventQueue.invokeLater(() -> new frm_MD5().setVisible(true));
    }
}