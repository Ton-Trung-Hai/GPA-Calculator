/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author ADMIN
 */
public class Register extends javax.swing.JFrame {

    /**
     * Creates new form Register
     */
    public Register() {
        initComponents();
        designLogin();
    }

    private void designLogin() {
        setTitle("HUTECH | Remote GPA Calculator");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(1040, 660);
        setMinimumSize(new java.awt.Dimension(900, 580));
        setLocationRelativeTo(null);

        javax.swing.JPanel root = new javax.swing.JPanel(new java.awt.GridLayout(1, 2));
        root.setBackground(java.awt.Color.WHITE);
        setContentPane(root);

        javax.swing.JPanel hero = new CampusHero();
        hero.setLayout(new java.awt.BorderLayout());
        hero.setBorder(javax.swing.BorderFactory.createEmptyBorder(34, 38, 34, 38));
        javax.swing.JPanel heroContent = new javax.swing.JPanel();
        heroContent.setOpaque(false);
        heroContent.setLayout(new javax.swing.BoxLayout(heroContent, javax.swing.BoxLayout.Y_AXIS));
        javax.swing.JLabel logo = imageLabel("/assets/hutech-logo.png", 116, 134);
        logo.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        heroContent.add(logo);
        heroContent.add(javax.swing.Box.createVerticalStrut(25));
        javax.swing.JLabel portal = heroLabel("HUTECH  •  REMOTE GPA CALCULATOR", 13, true, new java.awt.Color(255, 218, 92));
        heroContent.add(portal);
        heroContent.add(javax.swing.Box.createVerticalStrut(12));
        heroContent.add(heroLabel("Chủ động mục tiêu,\nvững bước tương lai.", 31, true, java.awt.Color.WHITE));
        heroContent.add(javax.swing.Box.createVerticalStrut(16));
        heroContent.add(heroLabel("Theo dõi lộ trình GPA của bạn với công cụ\nhọc tập dành cho sinh viên HUTECH.", 15, false, new java.awt.Color(225, 238, 255)));
        heroContent.add(javax.swing.Box.createVerticalGlue());
        heroContent.add(heroLabel("REMOTE GPA CALCULATOR   /   HỌC TẬP THÔNG MINH", 10, true, new java.awt.Color(215, 231, 250)));
        hero.add(heroContent, java.awt.BorderLayout.CENTER);
        root.add(hero);

        javax.swing.JPanel form = new javax.swing.JPanel();
        form.setBackground(new java.awt.Color(250, 252, 255));
        form.setBorder(javax.swing.BorderFactory.createEmptyBorder(48, 58, 44, 58));
        form.setLayout(new javax.swing.BoxLayout(form, javax.swing.BoxLayout.Y_AXIS));
        javax.swing.JLabel eyebrow = loginLabel("CỔNG THÔNG TIN SINH VIÊN", 11, true, new java.awt.Color(31, 96, 187));
        form.add(eyebrow);
        form.add(javax.swing.Box.createVerticalStrut(15));
        form.add(loginLabel("Chào mừng bạn", 30, true, new java.awt.Color(18, 42, 86)));
        form.add(javax.swing.Box.createVerticalStrut(9));
        form.add(loginLabel("Đăng nhập bằng mã số sinh viên để tiếp tục.", 14, false, new java.awt.Color(111, 125, 146)));
        form.add(javax.swing.Box.createVerticalStrut(42));
        jLabel2.setText("MÃ SỐ SINH VIÊN");
        jLabel2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        jLabel2.setForeground(new java.awt.Color(58, 72, 96));
        jLabel2.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        form.add(jLabel2);
        form.add(javax.swing.Box.createVerticalStrut(9));
        jTextField1.setText("");
        jTextField1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 16));
        jTextField1.setForeground(new java.awt.Color(35, 48, 68));
        jTextField1.setToolTipText("Nhập mã số sinh viên HUTECH");
        jTextField1.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(207, 220, 237)),
                javax.swing.BorderFactory.createEmptyBorder(11, 13, 11, 13)));
        jTextField1.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 48));
        jTextField1.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        form.add(jTextField1);
        form.add(javax.swing.Box.createVerticalStrut(23));
        jButton1.setText("VÀO KHÔNG GIAN HỌC TẬP   →");
        jButton1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        jButton1.setForeground(java.awt.Color.WHITE);
        jButton1.setBackground(new java.awt.Color(24, 100, 190));
        jButton1.setOpaque(true);
        jButton1.setFocusPainted(false);
        jButton1.setBorderPainted(false);
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 50));
        jButton1.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        form.add(jButton1);
        form.add(javax.swing.Box.createVerticalGlue());
        javax.swing.JPanel divider = new javax.swing.JPanel(new java.awt.BorderLayout());
        divider.setOpaque(false);
        divider.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 0, 0, 0, new java.awt.Color(226, 232, 240)));
        divider.add(loginLabel("HUTECH UNIVERSITY  •  REMOTE GPA CALCULATOR", 10, true, new java.awt.Color(143, 153, 169)), java.awt.BorderLayout.WEST);
        form.add(divider);
        root.add(form);
    }

    private javax.swing.JLabel imageLabel(String path, int width, int height) {
        java.net.URL resource = getClass().getResource(path);
        javax.swing.JLabel label = new javax.swing.JLabel();
        if (resource != null) {
            javax.swing.ImageIcon original = new javax.swing.ImageIcon(resource);
            java.awt.Image scaled = original.getImage().getScaledInstance(width, height, java.awt.Image.SCALE_SMOOTH);
            label.setIcon(new javax.swing.ImageIcon(scaled));
        } else {
            label.setText("HUTECH");
            label.setForeground(java.awt.Color.WHITE);
            label.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 26));
        }
        label.setOpaque(true);
        label.setBackground(java.awt.Color.WHITE);
        label.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));
        return label;
    }

    private javax.swing.JLabel heroLabel(String text, int size, boolean bold, java.awt.Color color) {
        javax.swing.JLabel label = new javax.swing.JLabel("<html>" + text.replace("\n", "<br>") + "</html>");
        label.setFont(new java.awt.Font("Segoe UI", bold ? java.awt.Font.BOLD : java.awt.Font.PLAIN, size));
        label.setForeground(color);
        label.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        return label;
    }

    private javax.swing.JLabel loginLabel(String text, int size, boolean bold, java.awt.Color color) {
        javax.swing.JLabel label = new javax.swing.JLabel(text);
        label.setFont(new java.awt.Font("Segoe UI", bold ? java.awt.Font.BOLD : java.awt.Font.PLAIN, size));
        label.setForeground(color);
        label.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        return label;
    }

    private static class CampusHero extends javax.swing.JPanel {
        private final javax.swing.ImageIcon campus = loadCampus();
        private static javax.swing.ImageIcon loadCampus() {
            java.net.URL url = Register.class.getResource("/assets/hutech-campus.png");
            return url == null ? null : new javax.swing.ImageIcon(url);
        }
        @Override protected void paintComponent(java.awt.Graphics graphics) {
            super.paintComponent(graphics);
            java.awt.Graphics2D g = (java.awt.Graphics2D) graphics.create();
            g.setRenderingHint(java.awt.RenderingHints.KEY_INTERPOLATION, java.awt.RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            if (campus != null) g.drawImage(campus.getImage(), 0, 0, getWidth(), getHeight(), this);
            java.awt.GradientPaint overlay = new java.awt.GradientPaint(0, 0, new java.awt.Color(8, 39, 91, 238), getWidth(), getHeight(), new java.awt.Color(11, 103, 190, 208));
            g.setPaint(overlay);
            g.fillRect(0, 0, getWidth(), getHeight());
            g.setColor(new java.awt.Color(130, 205, 255, 48));
            for (int i = 0; i < 6; i++) {
                int x = getWidth() - 190 + i * 42;
                g.drawLine(x, 0, x - 150, getHeight());
            }
            g.dispose();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("HUTECH | Đăng nhập sinh viên");
        setBackground(new java.awt.Color(18, 42, 86));

        jLabel1.setText("HUTECH | ĐĂNG NHẬP");

        jLabel2.setText("MÃ SỐ SINH VIÊN");

        jButton1.setText("ĐĂNG NHẬP");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(123, 123, 123)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(264, 264, 264)
                        .addComponent(jButton1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(278, 278, 278)
                        .addComponent(jLabel1)))
                .addContainerGap(283, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(jLabel1)
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addComponent(jButton1)
                .addContainerGap(340, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Register.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Register().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}

