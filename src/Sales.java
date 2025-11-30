
//import java.awt.BorderLayout;
import java.awt.Color;
//import java.awt.Component;
import java.awt.Font;
//import javax.swing.JScrollPane;
//import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
//import java.awt.PopupMenu;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author moham
 */
public class Sales extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Sales.class.getName());
    /**
     * Creates new form Sales
     */
    public Sales() {
        initComponents();
        setupSalesUI();
    }
private void setupSalesUI() {
    // الخلفية والألوان
    jPanel1.setBackground(new java.awt.Color(245, 222, 179));
   /* jPanel2.setBackground(new java.awt.Color(255, 255, 255, 220));
    jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(101, 67, 33), 1));
    // تنسيق مكان  lable 2
    jPanel2.setBounds(0, 5, 120, 30);
 //   jPanel2.setLayout(null); // لازم تحط ده عشان setBounds يشتغل

    // تنسيق العناوين - حجم خط أصغر
    jLabel1.setForeground(new java.awt.Color(101, 67, 33));
    jLabel1.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 20));
    
    jLabel2.setForeground(new java.awt.Color(101, 67, 33));
    jLabel2.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 14));
    
    // تنسيق التسميات الصغيرة
    
    java.awt.Color labelColor = new java.awt.Color(101, 67, 33);
  
    jLabel3.setForeground(labelColor);
    jLabel3.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 12));
    jLabel8.setForeground(labelColor);
    jLabel8.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 12));
    jLabel9.setForeground(labelColor);
    jLabel9.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 12));
    
    // تنسيق الـ ComboBoxes
    jComboBox1.setBackground(Color.WHITE);
    jComboBox1.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 12));
    jComboBox2.setBackground(Color.WHITE);
    jComboBox2.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 12));
    jComboBox3.setBackground(Color.WHITE);
    jComboBox3.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 12));
    
    
    // تنسيق زر  Show DetaiLs
    jButton2.setBackground(new java.awt.Color(101, 67, 33));
    jButton2.setForeground(Color.WHITE);
    jButton2.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 12));
    
    //jLabel5.setFocusPainted(false);
    // تنسيق زر Search
    jButton1.setBackground(new java.awt.Color(101, 67, 33));
    jButton1.setForeground(Color.WHITE);
    jButton1.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 12));
    jButton1.setFocusPainted(false);*/
    
    // إصلاح jLabel7 وجعله عنوان للجدول
    jLabel7.setText("RECEIPTS");
    jLabel7.setForeground(new java.awt.Color(101, 67, 33));
    jLabel7.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 14));
    
   /* // إخفاء الـ Labels الغير مستخدمة
    jLabel4.setVisible(false);
    jLabel5.setVisible(false);
    jLabel6.setVisible(false);*/
    
    // تأكد من اختيار قيمة افتراضية
   
    // إعداد الجدول وتفاصيل الإيصال
    setupSalesTable();
    setupReceiptDetails();
    
    // تأثير hover لزر Search
 
   
}

private void setupSalesTable() {
    // بيانات الجدول
    String[] columns = {"item", "price", "Quantity", " Phone","Date"};
    Object[][] data = {
        {"cake", "150 EGP", "2", "01087654321","2024-01-01"},
         {"caffe", "100 EGP", "1", "01087654321","2024-01-01"},
                 {"orange juice", "70 EGP", "1", "01087654321","2024-01-01"},

    };
    
    // استخدام الـ jTable1 الموجود عندك
    javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(data, columns) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    
    jTable1.setModel(model);
    
    // تنسيق الجدول - حجم خط أصغر
    jTable1.setBackground(Color.WHITE);
    jTable1.setForeground(new java.awt.Color(101, 67, 33));
    jTable1.setGridColor(new java.awt.Color(200, 200, 200));
    jTable1.setSelectionBackground(new java.awt.Color(255, 243, 224));
    jTable1.setSelectionForeground(new java.awt.Color(101, 67, 33));
    jTable1.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 11));
    jTable1.setRowHeight(25);
    
    jTable1.getTableHeader().setBackground(new java.awt.Color(101, 67, 33));
    jTable1.getTableHeader().setForeground(Color.BLACK);
    jTable1.getTableHeader().setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 12));
    
    // استخدام الـ jScrollPane1 الموجود
    jScrollPane1.setViewportView(jTable1);
    jScrollPane1.setBounds(400, 150, 500, 200);
}

private void setupReceiptDetails() {
    jLabel5.setText("RECEIPT DETAILS");
    jLabel5.setFont(new java.awt.Font("Arial", Font.BOLD, 14));
    jLabel5.setForeground(new java.awt.Color(101, 67, 33));

    // تنسيق textbox
    jTextField1.setEditable(false);
    jTextField1.setBackground(Color.WHITE);
    jTextField1.setForeground(new java.awt.Color(101, 67, 33));
    jTextField1.setFont(new java.awt.Font("Arial", Font.PLAIN, 11));

    // تجهيز موديل لجدول تفاصيل الإيصال (jTable2)
    DefaultTableModel detailsModel = new DefaultTableModel(
            new Object[]{"ID", "Phone", "Date" ,"Total price"},
            0
    );

    jTable2.setModel(detailsModel);
    jTable2.setRowHeight(22);
    jTable2.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 11));

    // امثلة بيانات (هتتغير لما المستخدم يختار Receipt)
    detailsModel.addRow(new Object[]{"001", "01012345678", "2024-01-01", "150.00 EGP"});
    detailsModel.addRow(new Object[]{"002", "01012545678", "2024-5-5", "100.00 EGP"});
    jScrollPane2.setViewportView(jTable2);

}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jTextField1 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel3.setBackground(new java.awt.Color(165, 117, 68));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setText("RECEIPTS");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Phone", "Date", "Total price"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(201, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel7))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(505, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(165, 117, 68));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setText("RECEIPTS DETAILS");

        jButton2.setBackground(new java.awt.Color(213, 183, 123));
        jButton2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton2.setText("Show DetaiLs");
        jButton2.setToolTipText("");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("ID:");

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Item", "Price", "Quantity", "Phone", "Date"
            }
        ));
        jScrollPane1.setViewportView(jTable2);

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(176, 176, 176)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGap(15, 15, 15)
                                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                .addContainerGap(35, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 443, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(49, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(64, 64, 64))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
 


    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed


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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Sales().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}