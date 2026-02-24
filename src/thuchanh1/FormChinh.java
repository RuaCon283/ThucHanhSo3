package thuchanh1;

import javax.swing.JOptionPane;

/**
 * Form chính của hệ thống tính toán cộng – trừ – nhân – chia
 * 
 * @author Tran Kim Sanh
 */
public class FormChinh extends javax.swing.JFrame {

    /**
     * Khởi tạo FormChinh
     */
    public FormChinh() {
        initComponents();
        initExitAction(); // gắn sự kiện cho menu Thoát
    }

    /**
     * Gắn ActionListener cho menu Thoát
     */
    private void initExitAction() {
        jMenuItem2.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Bạn có chắc chắn muốn thoát không?",
                    "Xác nhận",
                    JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu3 = new javax.swing.JMenu();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenu11 = new javax.swing.JMenu();
        jMenuItem5 = new javax.swing.JMenuItem();
        jMenuItem6 = new javax.swing.JMenuItem();
        jMenuItem7 = new javax.swing.JMenuItem();
        jMenuItem8 = new javax.swing.JMenuItem();
        jMenu12 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        // ===== Menu Hệ thống =====
        jMenu3.setText("Hệ thống");

        jMenuItem2.setText("Thoát");
        jMenu3.add(jMenuItem2);
        jMenuBar1.add(jMenu3);

        // ===== Menu Chức năng =====
        jMenu11.setText("Chức năng");

        jMenuItem5.setText("Phép cộng");
        jMenuItem5.addActionListener(evt -> jMenuItem5ActionPerformed(evt));
        jMenu11.add(jMenuItem5);

        jMenuItem6.setText("Phép trừ");
        jMenuItem6.addActionListener(evt -> jMenuItem6ActionPerformed(evt));
        jMenu11.add(jMenuItem6);

        jMenuItem7.setText("Phép nhân");
        jMenuItem7.addActionListener(evt -> jMenuItem7ActionPerformed(evt));
        jMenu11.add(jMenuItem7);

        jMenuItem8.setText("Phép chia");
        jMenuItem8.addActionListener(evt -> jMenuItem8ActionPerformed(evt));
        jMenu11.add(jMenuItem8);

        jMenuBar1.add(jMenu11);

        // ===== Menu Trợ giúp =====
        jMenu12.setText("Trợ giúp");
        jMenuBar1.add(jMenu12);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 400, Short.MAX_VALUE));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 278, Short.MAX_VALUE));

        pack();
    }

    /**
     * Mở form Phép Cộng
     */
    private void jMenuItem5ActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            FormCong frm = new FormCong();
            frm.setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không thể mở form Phép Cộng");
        }
    }

    /**
     * Mở form Phép Trừ
     */
    private void jMenuItem6ActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            FormTru frm = new FormTru();
            frm.setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không thể mở form Phép Trừ");
        }
    }

    /**
     * Mở form Phép Nhân
     */
    private void jMenuItem7ActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            FormNhan frm = new FormNhan();
            frm.setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không thể mở form Phép Nhân");
        }
    }

    /**
     * Mở form Phép Chia
     */
    private void jMenuItem8ActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            FormChia frm = new FormChia();
            frm.setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không thể mở form Phép Chia");
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FormChinh().setVisible(true));
    }

    // Variables declaration
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu11;
    private javax.swing.JMenu jMenu12;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem5;
    private javax.swing.JMenuItem jMenuItem6;
    private javax.swing.JMenuItem jMenuItem7;
    private javax.swing.JMenuItem jMenuItem8;
}
