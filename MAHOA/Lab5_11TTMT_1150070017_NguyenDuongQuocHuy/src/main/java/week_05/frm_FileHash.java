package week_05;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.nio.file.Path;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

public class frm_FileHash extends javax.swing.JFrame {

    private JTextField txt_path;
    private JButton btn_choose;
    private JButton btn_hash;
    private JButton btn_save;
    private JButton btn_verify;
    private JTextField txt_hash;
    private JLabel lbl_result;
    private JLabel lbl_status;

    public frm_FileHash() {
        initComponents();
        setLocationRelativeTo(null);
    }

    /** Tệp đang chọn; báo lỗi nếu ô đường dẫn trống. */
    private Path selectedFile() {
        if (txt_path.getText().isBlank()) {
            throw new IllegalStateException("Hãy bấm Choose File để chọn tệp.");
        }
        return Path.of(txt_path.getText().trim());
    }

    private void initComponents() {
        setTitle("File Hash - SHA-256");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(16, 20, 16, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(6, 4, 6, 4);

        // Tiêu đề
        JLabel lblTitle = new JLabel("KIỂM TRA TÍNH TOÀN VẸN TỆP (SHA-256)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(620, 34));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 4, 12, 4);
        root.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(6, 4, 6, 4);

        // Tệp + Choose File
        JLabel lblFile = new JLabel("Tệp:");
        lblFile.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 1;
        root.add(lblFile, gbc);

        JPanel filePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        txt_path = new JTextField();
        txt_path.setPreferredSize(new Dimension(400, 28));

        btn_choose = new JButton("Choose File");
        btn_choose.setPreferredSize(new Dimension(110, 30));
        btn_choose.addActionListener(this::btn_chooseActionPerformed);

        filePanel.add(txt_path);
        filePanel.add(Box.createHorizontalStrut(10));
        filePanel.add(btn_choose);

        gbc.gridx = 1;
        gbc.gridy = 1;
        root.add(filePanel, gbc);

        // 3 nút thao tác
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btn_hash = new JButton("File Hash");
        btn_hash.setPreferredSize(new Dimension(110, 30));
        btn_hash.addActionListener(this::btn_hashActionPerformed);

        btn_save = new JButton("Save Hash");
        btn_save.setPreferredSize(new Dimension(110, 30));
        btn_save.addActionListener(this::btn_saveActionPerformed);

        btn_verify = new JButton("Verify Hash");
        btn_verify.setPreferredSize(new Dimension(120, 30));
        btn_verify.addActionListener(this::btn_verifyActionPerformed);

        btnPanel.add(btn_hash);
        btnPanel.add(Box.createHorizontalStrut(10));
        btnPanel.add(btn_save);
        btnPanel.add(Box.createHorizontalStrut(10));
        btnPanel.add(btn_verify);

        gbc.gridx = 1;
        gbc.gridy = 2;
        root.add(btnPanel, gbc);

        // SHA-256
        JLabel lblHash = new JLabel("SHA-256:");
        lblHash.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 3;
        root.add(lblHash, gbc);

        txt_hash = new JTextField();
        txt_hash.setEditable(false);
        txt_hash.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txt_hash.setPreferredSize(new Dimension(520, 28));
        gbc.gridx = 1;
        gbc.gridy = 3;
        root.add(txt_hash, gbc);

        // Kết quả
        JLabel lblKetQua = new JLabel("Kết quả:");
        lblKetQua.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 4;
        root.add(lblKetQua, gbc);

        lbl_result = new JLabel("");
        lbl_result.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lbl_result.setPreferredSize(new Dimension(300, 41));
        gbc.gridx = 1;
        gbc.gridy = 4;
        root.add(lbl_result, gbc);

        // Status
        lbl_status = new JLabel("Bấm Choose File để chọn tệp.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.insets = new Insets(10, 4, 0, 4);
        root.add(lbl_status, gbc);

        setContentPane(root);
        pack();
    }

    private void btn_chooseActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            txt_path.setText(chooser.getSelectedFile().getAbsolutePath());
            txt_hash.setText("");
            lbl_result.setText("");
        }
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Path file = selectedFile();
            String hash = FileHashUtil.sha256(file);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Đã băm tệp " + file.getFileName() + ". "
                    + HistoryDao.tryInsertDigest("SHA-256", "FILE", file.getFileName().toString(), hash)
                    + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Path side = FileHashUtil.saveHash(selectedFile());
            lbl_status.setText("<html>Đã lưu " + side + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            boolean ok = FileHashUtil.verify(selectedFile());
            lbl_result.setText(ok ? "MATCH" : "MISMATCH");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
            lbl_status.setText(ok ? "Tệp KHÔNG bị thay đổi so với lúc Save Hash."
                    : "Tệp ĐÃ BỊ THAY ĐỔI so với lúc Save Hash!");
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
        EventQueue.invokeLater(() -> new frm_FileHash().setVisible(true));
    }
}