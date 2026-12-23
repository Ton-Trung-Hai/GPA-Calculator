/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author ADMIN
 */
public class GPA extends javax.swing.JFrame {

    /**
     * Creates new form GPA
     */
    public GPA() {
        initComponents();
        buildDashboard();
    }
    private javax.swing.JTextField gpaField;
    private javax.swing.JTextField completedCreditsField;
    private javax.swing.JTextField remainingCreditsField;

    private javax.swing.JComboBox<String> targetCombo;
    private javax.swing.JComboBox<String> programCombo;
    private javax.swing.JLabel gpaResultLabel;
    private javax.swing.JLabel semestersResultLabel;
    private javax.swing.JLabel evaluationResultLabel;
    private javax.swing.JTextArea recommendationArea;
    private static final java.awt.Color NAVY = new java.awt.Color(18, 42, 86);
    private static final java.awt.Color BLUE = new java.awt.Color(31, 96, 187);
    private static final java.awt.Color ORANGE = new java.awt.Color(239, 128, 48);
    private static final java.awt.Color BG = new java.awt.Color(245, 247, 251);
    private static final java.awt.Color MUTED = new java.awt.Color(111, 125, 146);

    private void buildDashboard() {
        setTitle("HUTECH | Remote GPA Calculator");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(1120, 760);
        setMinimumSize(new java.awt.Dimension(980, 680));
        setLocationRelativeTo(null);
        getContentPane().removeAll();
        TechBackdrop backdrop = new TechBackdrop();
        backdrop.setLayout(new java.awt.BorderLayout());
        setContentPane(backdrop);

        javax.swing.JPanel page = new javax.swing.JPanel(new java.awt.BorderLayout(0, 22));
        page.setOpaque(false);
        page.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 34, 28, 34));
        backdrop.add(page, java.awt.BorderLayout.CENTER);

        javax.swing.JPanel header = new javax.swing.JPanel(new java.awt.BorderLayout());
        header.setOpaque(false);
        javax.swing.JPanel brand = new javax.swing.JPanel(new java.awt.BorderLayout(16, 0));
        brand.setOpaque(false);
        javax.swing.JLabel logo = imageLabel("/assets/hutech-logo.png", 46, 54);
        brand.add(logo, java.awt.BorderLayout.WEST);
        javax.swing.JPanel brandCopy = new javax.swing.JPanel(new java.awt.GridLayout(2, 1, 0, 3));
        brandCopy.setOpaque(false);
        javax.swing.JLabel brandName = label("HUTECH  •  REMOTE GPA CALCULATOR", 13, true, ORANGE);
        javax.swing.JLabel pageTitle = label("Tính GPA mục tiêu", 27, true, NAVY);
        brandCopy.add(brandName);
        brandCopy.add(pageTitle);
        brand.add(brandCopy, java.awt.BorderLayout.CENTER);
        header.add(brand, java.awt.BorderLayout.WEST);
        javax.swing.JPanel profile = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 7));
        profile.setOpaque(false);
        javax.swing.JLabel avatar = label("SV", 13, true, java.awt.Color.WHITE);
        avatar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        avatar.setOpaque(true);
        avatar.setBackground(BLUE);
        avatar.setPreferredSize(new java.awt.Dimension(38, 38));
        javax.swing.JLabel profileText = label("Sinh viên HUTECH", 13, true, NAVY);
        profile.add(avatar);
        profile.add(profileText);
        header.add(profile, java.awt.BorderLayout.EAST);
        page.add(header, java.awt.BorderLayout.NORTH);

        javax.swing.JPanel columns = new javax.swing.JPanel(new java.awt.GridLayout(1, 2, 22, 0));
        columns.setOpaque(false);
        page.add(columns, java.awt.BorderLayout.CENTER);

        javax.swing.JPanel inputCard = card();
        inputCard.setLayout(new javax.swing.BoxLayout(inputCard, javax.swing.BoxLayout.Y_AXIS));
        inputCard.add(label("THÔNG TIN HỌC TẬP", 12, true, MUTED));
        inputCard.add(javax.swing.Box.createVerticalStrut(10));
        inputCard.add(label("Thiết lập mục tiêu của bạn", 20, true, NAVY));
        inputCard.add(javax.swing.Box.createVerticalStrut(22));
        gpaField = new javax.swing.JTextField();
        setNumericInput(gpaField, true);
        inputCard.add(fieldBlock(
                "GPA hiện tại (thang 4.0)",
                "Ví dụ: 3.00",
                gpaField
        ));
        inputCard.add(javax.swing.Box.createVerticalStrut(15));
        completedCreditsField = new javax.swing.JTextField();
        setNumericInput(completedCreditsField, false);
        inputCard.add(fieldBlock(
                "Tín chỉ đã hoàn thành", "Ví dụ: 50", completedCreditsField
        ));
        inputCard.add(javax.swing.Box.createVerticalStrut(15));
        remainingCreditsField = new javax.swing.JTextField();
        setNumericInput(remainingCreditsField, false);
        inputCard.add(fieldBlock(
                "Tín chỉ còn lại", "Ví dụ: 70", remainingCreditsField
        ));
        inputCard.add(javax.swing.Box.createVerticalStrut(15));
        inputCard.add(label("XẾP LOẠI MONG MUỐN", 11, true, MUTED));
        inputCard.add(javax.swing.Box.createVerticalStrut(7));
        targetCombo = new javax.swing.JComboBox<>(
                new String[]{"Xuất sắc", "Giỏi", "Khá", "Trung bình"}
        );
        styleCombo(targetCombo);
        inputCard.add(targetCombo);
        inputCard.add(javax.swing.Box.createVerticalStrut(14));
        inputCard.add(label("CHƯƠNG TRÌNH ĐÀO TẠO", 11, true, MUTED));
        inputCard.add(javax.swing.Box.createVerticalStrut(7));
        programCombo = new javax.swing.JComboBox<>(
                new String[]{"Kỹ sư", "Cử nhân", "Đặc thù"}
        );
        styleCombo(programCombo);
        inputCard.add(programCombo);
        inputCard.add(javax.swing.Box.createVerticalStrut(22));
        javax.swing.JButton calculate
                = new javax.swing.JButton("TÍNH GPA CẦN ĐẠT   →");
        styleButton(calculate);
        calculate.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);

        calculate.addActionListener(evt -> {
            try {
                double currentGpa
                        = Double.parseDouble(gpaField.getText().trim());
                int completedCredits
                        = Integer.parseInt(completedCreditsField.getText().trim());
                int remainingCredits
                        = Integer.parseInt(remainingCreditsField.getText().trim());

                int totalCredits = completedCredits + remainingCredits;

                String program = programCombo.getSelectedItem().toString();

                String response = TCPClient.tinhGpa(
                        currentGpa,
                        completedCredits,
                        totalCredits,
                        targetCombo.getSelectedItem().toString(),
                        program
                );

                if (currentGpa < 0 || currentGpa > 4.0) {
                    showValidationError("GPA phải nằm trong khoảng từ 0 đến 4.0.");
                    gpaField.requestFocusInWindow();
                    return;
                }

                if (completedCredits < 0 || remainingCredits <= 0) {
                    showValidationError(
                            "Tín chỉ đã hoàn thành phải từ 0 trở lên và tín chỉ còn lại phải lớn hơn 0."
                    );
                    return;
                }

                int programCreditLimit;
                switch (program) {
                    case "Kỹ sư":
                        programCreditLimit = 150;
                        break;
                    case "Cử nhân":
                        programCreditLimit = 125;
                        break;
                    case "Đặc thù":
                        programCreditLimit = 160;
                        break;
                    default:
                        showValidationError("Chương trình đào tạo không hợp lệ.");
                        return;
                }

                if (totalCredits != programCreditLimit) {
                    showValidationError(
                            "Tổng số tín chỉ đã hoàn thành và còn lại phải bằng "
                            + programCreditLimit
                            + " tín chỉ đối với chương trình "
                            + program
                            + ". Hiện tại bạn nhập tổng là "
                            + totalCredits
                            + " tín chỉ."
                    );
                    return;
                }

                hienThiKetQua(response);
            } catch (NumberFormatException e) {
                showValidationError("Vui lòng nhập GPA và số tín chỉ bằng số hợp lệ.");
            } catch (java.io.IOException e) {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "Không kết nối được server: " + e.getMessage(),
                        "Lỗi kết nối",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                );
            }
        });

        inputCard.add(calculate);
        inputCard.add(javax.swing.Box.createVerticalGlue());
        javax.swing.JLabel hint = label("Nhập dữ liệu học tập để xem mục tiêu cần đạt.", 12, false, MUTED);
        hint.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 0, 0, 0));
        inputCard.add(hint);

        javax.swing.JPanel resultCard = card();
        resultCard.setLayout(new javax.swing.BoxLayout(resultCard, javax.swing.BoxLayout.Y_AXIS));
        resultCard.add(label("KẾT QUẢ DỰ KIẾN", 12, true, MUTED));
        resultCard.add(javax.swing.Box.createVerticalStrut(10));
        resultCard.add(label("Lộ trình GPA của bạn", 20, true, NAVY));
        resultCard.add(javax.swing.Box.createVerticalStrut(18));

        javax.swing.JPanel score = new javax.swing.JPanel(new java.awt.BorderLayout(10, 0));
        score.setBackground(new java.awt.Color(239, 245, 255));
        score.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 18, 18, 18));
        javax.swing.JPanel scoreText = new javax.swing.JPanel(new java.awt.GridLayout(2, 1, 0, 6));
        scoreText.setOpaque(false);
        scoreText.add(label("GPA CẦN ĐẠT Ở PHẦN CÒN LẠI", 11, true, MUTED));
        gpaResultLabel = label("—  /  4.00", 25, true, BLUE);
        scoreText.add(gpaResultLabel);
        score.add(scoreText, java.awt.BorderLayout.CENTER);
        javax.swing.JLabel medal = label("★", 27, true, ORANGE);
        score.add(medal, java.awt.BorderLayout.EAST);
        score.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 90));
        resultCard.add(score);
        resultCard.add(javax.swing.Box.createVerticalStrut(16));
        resultCard.add(metric(
                "SỐ KỲ ƯỚC TÍNH", "— kỳ", true
        ));
        resultCard.add(javax.swing.Box.createVerticalStrut(10));
        resultCard.add(metric(
                "ĐÁNH GIÁ", "Chưa có dữ liệu", false
        ));
        resultCard.add(javax.swing.Box.createVerticalStrut(18));
        resultCard.add(label("KHUYẾN NGHỊ", 11, true, MUTED));
        resultCard.add(javax.swing.Box.createVerticalStrut(8));
        recommendationArea = new javax.swing.JTextArea(
                "Kết quả khuyến nghị sẽ hiển thị tại đây sau khi có dữ liệu tính toán."
        );
        recommendationArea.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        recommendationArea.setForeground(new java.awt.Color(68, 82, 105));
        recommendationArea.setLineWrap(true);
        recommendationArea.setWrapStyleWord(true);
        recommendationArea.setEditable(false);
        recommendationArea.setOpaque(false);
        recommendationArea.setRows(4);
        recommendationArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 0, 4, 0));
        resultCard.add(recommendationArea);
        resultCard.add(javax.swing.Box.createVerticalGlue());
        columns.add(inputCard);
        columns.add(resultCard);

        javax.swing.JLabel footer = label("REMOTE GPA CALCULATOR   •   HUTECH", 11, false, new java.awt.Color(143, 153, 169));
        footer.setBorder(javax.swing.BorderFactory.createEmptyBorder(2, 2, 0, 0));
        page.add(footer, java.awt.BorderLayout.SOUTH);
        revalidate();
        repaint();
    }

    private javax.swing.JLabel imageLabel(String path, int width, int height) {
        javax.swing.JLabel label = new javax.swing.JLabel();
        java.net.URL resource = getClass().getResource(path);
        if (resource != null) {
            javax.swing.ImageIcon original = new javax.swing.ImageIcon(resource);
            label.setIcon(new javax.swing.ImageIcon(original.getImage().getScaledInstance(width, height, java.awt.Image.SCALE_SMOOTH)));
        } else {
            label.setText("HUTECH");
            label.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
            label.setForeground(NAVY);
        }
        label.setOpaque(true);
        label.setBackground(java.awt.Color.WHITE);
        label.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 4, 4, 4));
        return label;
    }

    private static class TechBackdrop extends javax.swing.JPanel {

        private final javax.swing.ImageIcon campus = loadCampus();

        private static javax.swing.ImageIcon loadCampus() {
            java.net.URL url = GPA.class.getResource("/assets/hutech-campus.png");
            return url == null ? null : new javax.swing.ImageIcon(url);
        }

        @Override
        protected void paintComponent(java.awt.Graphics graphics) {
            super.paintComponent(graphics);
            java.awt.Graphics2D g = (java.awt.Graphics2D) graphics.create();
            g.setRenderingHint(java.awt.RenderingHints.KEY_INTERPOLATION, java.awt.RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            java.awt.GradientPaint base = new java.awt.GradientPaint(0, 0, new java.awt.Color(246, 250, 255), getWidth(), getHeight(), new java.awt.Color(225, 239, 253));
            g.setPaint(base);
            g.fillRect(0, 0, getWidth(), getHeight());
            if (campus != null) {
                g.setComposite(java.awt.AlphaComposite.getInstance(java.awt.AlphaComposite.SRC_OVER, 0.09f));
                g.drawImage(campus.getImage(), getWidth() - 430, 0, 430, 265, this);
                g.setComposite(java.awt.AlphaComposite.SrcOver);
            }
            g.setColor(new java.awt.Color(31, 96, 187, 22));
            for (int x = getWidth() - 360; x < getWidth() + 80; x += 34) {
                g.drawLine(x, 0, x - 180, getHeight());
            }
            g.setColor(new java.awt.Color(31, 96, 187, 20));
            for (int y = 24; y < getHeight(); y += 34) {
                g.drawLine(getWidth() - 350, y, getWidth(), y);
            }
            g.dispose();
        }
    }

    private javax.swing.JPanel card() {
        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setBackground(java.awt.Color.WHITE);
        panel.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)),
                javax.swing.BorderFactory.createEmptyBorder(24, 24, 24, 24)));
        return panel;
    }

    private javax.swing.JLabel label(String text, int size, boolean bold, java.awt.Color color) {
        javax.swing.JLabel label = new javax.swing.JLabel(text);
        label.setFont(new java.awt.Font("Segoe UI", bold ? java.awt.Font.BOLD : java.awt.Font.PLAIN, size));
        label.setForeground(color);
        label.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        return label;
    }

    private javax.swing.JPanel fieldBlock(String title, String placeholder, javax.swing.JTextField field) {
        javax.swing.JPanel block = new javax.swing.JPanel();
        block.setOpaque(false);
        block.setLayout(new javax.swing.BoxLayout(
                block, javax.swing.BoxLayout.Y_AXIS
        ));
        block.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);

        block.add(label(title, 12, true, new java.awt.Color(58, 72, 96)));
        block.add(javax.swing.Box.createVerticalStrut(7));

        field.setToolTipText(placeholder);
        field.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 14
        ));
        field.setForeground(new java.awt.Color(35, 48, 68));
        field.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(
                        new java.awt.Color(210, 220, 233)
                ),
                javax.swing.BorderFactory.createEmptyBorder(9, 12, 9, 12)
        ));
        field.setMaximumSize(new java.awt.Dimension(
                Integer.MAX_VALUE, 42
        ));
        field.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);

        block.add(field);
        return block;
    }

    private javax.swing.JPanel metric(String title,
            String value,
            boolean isSemesters) {
        javax.swing.JPanel panel
                = new javax.swing.JPanel(new java.awt.BorderLayout(8, 0));
        panel.setBackground(new java.awt.Color(248, 250, 253));
        panel.setBorder(javax.swing.BorderFactory.createEmptyBorder(
                13, 14, 13, 14
        ));

        panel.add(label(title, 11, true, MUTED),
                java.awt.BorderLayout.WEST);

        javax.swing.JLabel result = label(value, 13, true, NAVY);
        result.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        panel.add(result, java.awt.BorderLayout.EAST);

        if (isSemesters) {
            semestersResultLabel = result;
        } else {
            evaluationResultLabel = result;
        }

        panel.setMaximumSize(new java.awt.Dimension(
                Integer.MAX_VALUE, 48
        ));
        return panel;
    }

    private void styleCombo(javax.swing.JComboBox<String> combo) {
        combo.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        combo.setBackground(java.awt.Color.WHITE);
        combo.setForeground(new java.awt.Color(35, 48, 68));
        combo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(210, 220, 233)));
        combo.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 38));
        combo.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
    }

    private void styleButton(javax.swing.JButton button) {
        button.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        button.setForeground(java.awt.Color.WHITE);
        button.setBackground(BLUE);
        button.setOpaque(true);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        button.setPreferredSize(new java.awt.Dimension(280, 46));
        button.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 46));
    }

    private void hienThiKetQua(String response) {
        String[] fields = response.split("\\|", -1);

        if (fields.length > 0 && "ERR".equals(fields[0])) {
            recommendationArea.setText(
                    fields.length >= 3 ? fields[2] : "Dữ liệu gửi lên không hợp lệ."
            );
            return;
        }

        if (fields.length != 6 || !"OK".equals(fields[0])) {
            recommendationArea.setText("Phản hồi từ server không đúng định dạng.");
            return;
        }

        gpaResultLabel.setText(fields[1] + "  /  4.00");
        semestersResultLabel.setText(fields[3] + " kỳ");
        evaluationResultLabel.setText(fields[4]);
        recommendationArea.setText(fields[5]);
    }

    private void showValidationError(String message) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                message,
                "Dữ liệu không hợp lệ",
                javax.swing.JOptionPane.WARNING_MESSAGE
        );
    }

    private void setNumericInput(
            javax.swing.JTextField field,
            boolean allowDecimal
    ) {
        javax.swing.text.AbstractDocument document
                = (javax.swing.text.AbstractDocument) field.getDocument();

        document.setDocumentFilter(new javax.swing.text.DocumentFilter() {
            private boolean isValid(String value) {
                if (allowDecimal) {
                    return value.matches("\\d*(\\.\\d*)?");
                }
                return value.matches("\\d*");
            }

            private void showInvalidInputDialog() {
                javax.swing.SwingUtilities.invokeLater(()
                        -> showValidationError(
                                allowDecimal
                                        ? "Ô GPA chỉ được nhập số và tối đa một dấu chấm thập phân."
                                        : "Ô tín chỉ chỉ được nhập số nguyên."
                        )
                );
            }

            @Override
            public void insertString(
                    FilterBypass fb,
                    int offset,
                    String text,
                    javax.swing.text.AttributeSet attr
            ) throws javax.swing.text.BadLocationException {
                replace(fb, offset, 0, text, attr);
            }

            @Override
            public void replace(
                    FilterBypass fb,
                    int offset,
                    int length,
                    String text,
                    javax.swing.text.AttributeSet attrs
            ) throws javax.swing.text.BadLocationException {
                String current = fb.getDocument().getText(
                        0, fb.getDocument().getLength()
                );

                String inserted = text == null ? "" : text;
                String candidate = current.substring(0, offset)
                        + inserted
                        + current.substring(offset + length);

                if (isValid(candidate)) {
                    fb.replace(offset, length, inserted, attrs);
                } else {
                    showInvalidInputDialog();
                }
            }
        });
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 476, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
            java.util.logging.Logger.getLogger(GPA.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GPA.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GPA.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GPA.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GPA().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
