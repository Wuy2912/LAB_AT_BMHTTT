package week_05;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.security.cert.X509Certificate;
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

public class frm_SSL extends javax.swing.JFrame {

    private X509Certificate certificate; // chứng chỉ vừa tạo

    private JTextField txt_cn;
    private JTextField txt_o;
    private JTextField txt_ou;
    private JTextField txt_l;
    private JTextField txt_st;
    private JTextField txt_c;
    private JButton btn_generate;
    private JButton btn_save;
    private JTextArea txt_info;
    private JTextArea txt_certificate;
    private JLabel lbl_status;

    public frm_SSL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("X.509 Certificate");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(16, 20, 16, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 4, 5, 4);

        // Tiêu đề
        JLabel lblTitle = new JLabel("CHỨNG CHỈ X.509 TỰ KÝ (RSA 2048 + SHA256withRSA)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(640, 34));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.insets = new Insets(0, 4, 12, 4);
        root.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(5, 4, 5, 4);

        // Hàng 1: CN & O
        JLabel lblCn = new JLabel("CN (tên miền):");
        lblCn.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 1;
        root.add(lblCn, gbc);

        txt_cn = new JTextField("lab5.local");
        txt_cn.setPreferredSize(new Dimension(200, 28));
        gbc.gridx = 1;
        gbc.gridy = 1;
        root.add(txt_cn, gbc);

        JLabel lblO = new JLabel("O (tổ chức):");
        lblO.setPreferredSize(new Dimension(90, 22));
        gbc.gridx = 2;
        gbc.gridy = 1;
        gbc.insets = new Insets(5, 14, 5, 4);
        root.add(lblO, gbc);

        txt_o = new JTextField("Truong Dai hoc");
        txt_o.setPreferredSize(new Dimension(230, 28));
        gbc.gridx = 3;
        gbc.gridy = 1;
        gbc.insets = new Insets(5, 4, 5, 4);
        root.add(txt_o, gbc);

        // Hàng 2: OU & L
        JLabel lblOu = new JLabel("OU (đơn vị):");
        lblOu.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 2;
        root.add(lblOu, gbc);

        txt_ou = new JTextField("Khoa CNTT");
        txt_ou.setPreferredSize(new Dimension(200, 28));
        gbc.gridx = 1;
        gbc.gridy = 2;
        root.add(txt_ou, gbc);

        JLabel lblL = new JLabel("L (thành phố):");
        lblL.setPreferredSize(new Dimension(90, 22));
        gbc.gridx = 2;
        gbc.gridy = 2;
        gbc.insets = new Insets(5, 14, 5, 4);
        root.add(lblL, gbc);

        txt_l = new JTextField("Ho Chi Minh");
        txt_l.setPreferredSize(new Dimension(230, 28));
        gbc.gridx = 3;
        gbc.gridy = 2;
        gbc.insets = new Insets(5, 4, 5, 4);
        root.add(txt_l, gbc);

        // Hàng 3: ST & C
        JLabel lblSt = new JLabel("ST (tỉnh):");
        lblSt.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 3;
        root.add(lblSt, gbc);

        txt_st = new JTextField("Ho Chi Minh");
        txt_st.setPreferredSize(new Dimension(200, 28));
        gbc.gridx = 1;
        gbc.gridy = 3;
        root.add(txt_st, gbc);

        JLabel lblC = new JLabel("C (quốc gia):");
        lblC.setPreferredSize(new Dimension(90, 22));
        gbc.gridx = 2;
        gbc.gridy = 3;
        gbc.insets = new Insets(5, 14, 5, 4);
        root.add(lblC, gbc);

        txt_c = new JTextField("VN");
        txt_c.setPreferredSize(new Dimension(60, 28));
        gbc.gridx = 3;
        gbc.gridy = 3;
        gbc.insets = new Insets(5, 4, 5, 4);
        root.add(txt_c, gbc);

        // Hàng 4: Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btn_generate = new JButton("Generate Certificate");
        btn_generate.setPreferredSize(new Dimension(180, 30));
        btn_generate.addActionListener(this::btn_generateActionPerformed);

        btn_save = new JButton("Save Certificate");
        btn_save.setPreferredSize(new Dimension(160, 30));
        btn_save.addActionListener(this::btn_saveActionPerformed);

        btnPanel.add(btn_generate);
        btnPanel.add(Box.createHorizontalStrut(12));
        btnPanel.add(btn_save);

        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(8, 4, 8, 4);
        root.add(btnPanel, gbc);

        // Hàng 5: Thông tin
        gbc.gridwidth = 1;
        gbc.insets = new Insets(5, 4, 5, 4);
        JLabel lblInfo = new JLabel("Thông tin:");
        lblInfo.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        root.add(lblInfo, gbc);

        txt_info = new JTextArea(6, 48);
        txt_info.setLineWrap(true);
        txt_info.setEditable(false);
        txt_info.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollInfo = new JScrollPane(txt_info);
        scrollInfo.setPreferredSize(new Dimension(540, 110));
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        root.add(scrollInfo, gbc);

        // Hàng 6: PEM
        gbc.gridwidth = 1;
        JLabel lblPem = new JLabel("PEM:");
        lblPem.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        root.add(lblPem, gbc);

        txt_certificate = new JTextArea(8, 48);
        txt_certificate.setLineWrap(false);
        txt_certificate.setEditable(false);
        txt_certificate.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPem = new JScrollPane(txt_certificate);
        scrollPem.setPreferredSize(new Dimension(540, 150));
        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.WEST;
        root.add(scrollPem, gbc);

        // Hàng 7: Status
        lbl_status = new JLabel("Nhập thông tin rồi bấm Generate Certificate.");
        lbl_status.setPreferredSize(new Dimension(540, 36));
        gbc.gridx = 1;
        gbc.gridy = 7;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(8, 4, 0, 4);
        root.add(lbl_status, gbc);

        setContentPane(root);
        pack();
    }

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            certificate = SSLUtil.generate(txt_cn.getText(), txt_o.getText(), txt_ou.getText(),
                    txt_l.getText(), txt_st.getText(), txt_c.getText());
            txt_info.setText(SSLUtil.describe(certificate));
            txt_info.setCaretPosition(0);
            txt_certificate.setText(SSLUtil.toPem(certificate));
            txt_certificate.setCaretPosition(0);
            lbl_status.setText("<html>Đã tạo chứng chỉ. " + HistoryDao.tryInsertCertificate(certificate) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được chứng chỉ: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        if (certificate == null) {
            JOptionPane.showMessageDialog(this, "Hãy Generate Certificate trước.");
            return;
        }
        String path = FileTextIO.saveString(this, txt_certificate.getText(),
                "lab5_certificate.pem.txt");
        if (path != null) {
            lbl_status.setText("<html>Đã lưu chứng chỉ PEM: " + path + "</html>");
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
        EventQueue.invokeLater(() -> new frm_SSL().setVisible(true));
    }
}