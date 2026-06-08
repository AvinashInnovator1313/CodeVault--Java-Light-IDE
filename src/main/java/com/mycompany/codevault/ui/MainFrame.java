package com.mycompany.codevault.ui;




import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.BufferedWriter;
import java.io.FileWriter;
public class MainFrame extends javax.swing.JFrame {
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainFrame.class.getName());
    private com.mycompany.codevault.Services.VersionService versionService;
    private javax.swing.DefaultListModel<String> versionListModel;

    
    public MainFrame() {
        
        initComponents();
        com.mycompany.codevault.database.DatabaseManager db = new com.mycompany.codevault.database.DatabaseManager();
        db.ensureDefaultProject(); // Ensure project ID 1 exists
        versionService = new com.mycompany.codevault.Services.VersionService(db);
        
        versionListModel = new javax.swing.DefaultListModel<>();
        VersionList.setModel(versionListModel);
        
        for (com.mycompany.codevault.models.Version v : versionService.getAllVersions()) {
            versionListModel.addElement(v.getMessage() + " (" + v.getTimestamp() + ")");
        }
        updateCommitCountLabel();
        setVisible(true);
    }

   
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        EditorPanel = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();
        HeaderPanel = new javax.swing.JPanel();
        MenuBarPanel = new javax.swing.JPanel();
        file = new javax.swing.JLabel();
        Edit = new javax.swing.JLabel();
        View = new javax.swing.JLabel();
        Run = new javax.swing.JLabel();
        help = new javax.swing.JLabel();
        ToolbarPanel = new javax.swing.JPanel();
        saveButton = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        RunButton = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JSeparator();
        CommitButton = new javax.swing.JButton();
        ConsolePanel = new javax.swing.JPanel();
        Header = new javax.swing.JPanel();
        ConsoleTab = new javax.swing.JLabel();
        Rightpanel = new javax.swing.JPanel();
        BtnClear = new javax.swing.JButton();
        Scroll = new javax.swing.JScrollPane();
        OutputArea = new javax.swing.JTextArea();
        VersionPanel = new javax.swing.JPanel();
        VersionHeader = new javax.swing.JPanel();
        LblVersion = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        VersionList = new javax.swing.JList<>();
        VersionFooter = new javax.swing.JPanel();
        LblCount = new javax.swing.JLabel();

        jLabel1.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CodeVault - Light JAVA IDE");
        setMinimumSize(new java.awt.Dimension(183, 100));

        EditorPanel.setBackground(new java.awt.Color(239, 231, 231));
        EditorPanel.setLayout(new java.awt.BorderLayout());

        jScrollPane1.setFont(new java.awt.Font("Calisto MT", 0, 14)); // NOI18N
        jScrollPane1.setPreferredSize(new java.awt.Dimension(8, 8));

        jTextArea2.setBackground(new java.awt.Color(239, 231, 231));
        jTextArea2.setColumns(20);
        jTextArea2.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        jTextArea2.setForeground(new java.awt.Color(35, 35, 35));
        jTextArea2.setRows(5);
        jTextArea2.setTabSize(4);
        jTextArea2.setText("  // Welcome to CodeVault\n          // Write your Java code here... \n         public class Main {\n              public static void main(String[] args) {\n                  System.out.println(\"Hello, CodeVault!\");\n             }\n          }");
        jTextArea2.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8));
        jTextArea2.setCaretColor(new java.awt.Color(23, 23, 23));
        jTextArea2.setSelectionColor(new java.awt.Color(38, 204, 221));
        jScrollPane1.setViewportView(jTextArea2);

        EditorPanel.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        getContentPane().add(EditorPanel, java.awt.BorderLayout.CENTER);

        HeaderPanel.setLayout(new java.awt.GridLayout(2, 1));

        MenuBarPanel.setBackground(new java.awt.Color(220, 220, 220));
        MenuBarPanel.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(196, 196, 196)));
        MenuBarPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 12, 4));

        file.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        file.setForeground(new java.awt.Color(60, 60, 60));
        file.setText("File");
        file.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        MenuBarPanel.add(file);

        Edit.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Edit.setForeground(new java.awt.Color(60, 60, 60));
        Edit.setText("Edit");
        Edit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        MenuBarPanel.add(Edit);

        View.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        View.setForeground(new java.awt.Color(60, 60, 60));
        View.setText("View");
        View.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        MenuBarPanel.add(View);

        Run.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Run.setForeground(new java.awt.Color(60, 60, 60));
        Run.setText("Run");
        Run.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        MenuBarPanel.add(Run);

        help.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        help.setForeground(new java.awt.Color(60, 60, 60));
        help.setText("Help");
        help.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        MenuBarPanel.add(help);

        HeaderPanel.add(MenuBarPanel);

        ToolbarPanel.setBackground(new java.awt.Color(221, 219, 219));
        ToolbarPanel.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(196, 196, 196)));
        ToolbarPanel.setAutoscrolls(true);
        ToolbarPanel.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        ToolbarPanel.setMinimumSize(new java.awt.Dimension(36, 4));
        ToolbarPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 6));

        saveButton.setBackground(new java.awt.Color(205, 204, 204));
        saveButton.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        saveButton.setForeground(new java.awt.Color(50, 49, 49));
        saveButton.setText("Save");
        saveButton.setBorderPainted(false);
        saveButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        saveButton.setFocusPainted(false);
        saveButton.setOpaque(true);
        ToolbarPanel.add(saveButton);

        jSeparator1.setForeground(new java.awt.Color(186, 185, 185));
        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator1.setPreferredSize(new java.awt.Dimension(1, 22));
        ToolbarPanel.add(jSeparator1);

        RunButton.setBackground(new java.awt.Color(205, 204, 204));
        RunButton.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        RunButton.setForeground(new java.awt.Color(50, 49, 49));
        RunButton.setText("Run");
        RunButton.setBorderPainted(false);
        RunButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        RunButton.setFocusPainted(false);
        RunButton.setOpaque(true);
        RunButton.addActionListener(this::RunButtonActionPerformed);
        ToolbarPanel.add(RunButton);

        jSeparator2.setForeground(new java.awt.Color(186, 185, 185));
        jSeparator2.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator2.setPreferredSize(new java.awt.Dimension(1, 22));
        ToolbarPanel.add(jSeparator2);

        CommitButton.setBackground(new java.awt.Color(205, 204, 204));
        CommitButton.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        CommitButton.setForeground(new java.awt.Color(50, 49, 49));
        CommitButton.setText("Commit");
        CommitButton.setBorderPainted(false);
        CommitButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        CommitButton.setFocusPainted(false);
        CommitButton.setOpaque(true);
        CommitButton.addActionListener(this::CommitButtonActionPerformed);
        ToolbarPanel.add(CommitButton);

        HeaderPanel.add(ToolbarPanel);

        getContentPane().add(HeaderPanel, java.awt.BorderLayout.NORTH);

        ConsolePanel.setBackground(new java.awt.Color(244, 244, 244));
        ConsolePanel.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 0, 0, 0, new java.awt.Color(196, 196, 196)));
        ConsolePanel.setLayout(new java.awt.BorderLayout());

        Header.setBackground(new java.awt.Color(220, 220, 220));
        Header.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(196, 196, 196)));
        Header.setPreferredSize(new java.awt.Dimension(0, 28));
        Header.setLayout(new java.awt.BorderLayout());

        ConsoleTab.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ConsoleTab.setForeground(new java.awt.Color(42, 42, 42));
        ConsoleTab.setText("Console");
        Header.add(ConsoleTab, java.awt.BorderLayout.WEST);

        Rightpanel.setBackground(new java.awt.Color(220, 220, 220));
        Rightpanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 6, 3));

        BtnClear.setBackground(new java.awt.Color(220, 220, 220));
        BtnClear.setForeground(new java.awt.Color(96, 96, 96));
        BtnClear.setText("x Clear");
        BtnClear.setBorderPainted(false);
        BtnClear.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnClear.setFocusPainted(false);
        BtnClear.setOpaque(true);
        BtnClear.addActionListener(this::BtnClearActionPerformed);
        Rightpanel.add(BtnClear);

        Header.add(Rightpanel, java.awt.BorderLayout.EAST);

        ConsolePanel.add(Header, java.awt.BorderLayout.NORTH);

        Scroll.setBackground(new java.awt.Color(244, 244, 244));
        Scroll.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 10, 4, 10));

        OutputArea.setEditable(false);
        OutputArea.setBackground(new java.awt.Color(244, 244, 244));
        OutputArea.setColumns(20);
        OutputArea.setFont(new java.awt.Font("Calibri", 0, 13)); // NOI18N
        OutputArea.setForeground(new java.awt.Color(42, 42, 42));
        OutputArea.setLineWrap(true);
        OutputArea.setRows(5);
        OutputArea.setText("> CodeVault console ready. Press Run to execute your code.\n");
        OutputArea.setWrapStyleWord(true);
        OutputArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 10, 4, 10));
        Scroll.setViewportView(OutputArea);

        ConsolePanel.add(Scroll, java.awt.BorderLayout.CENTER);

        getContentPane().add(ConsolePanel, java.awt.BorderLayout.PAGE_END);

        VersionPanel.setBackground(new java.awt.Color(235, 235, 235));
        VersionPanel.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 1, 0, 0, new java.awt.Color(196, 196, 196)));
        VersionPanel.setLayout(new java.awt.BorderLayout());

        VersionHeader.setBackground(new java.awt.Color(220, 220, 220));
        VersionHeader.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(196, 196, 196)));
        VersionHeader.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 6));

        LblVersion.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        LblVersion.setForeground(new java.awt.Color(90, 90, 90));
        LblVersion.setText("Version History");
        VersionHeader.add(LblVersion);

        VersionPanel.add(VersionHeader, java.awt.BorderLayout.NORTH);

        jScrollPane2.setBackground(new java.awt.Color(235, 235, 235));
        jScrollPane2.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        VersionList.setBackground(new java.awt.Color(235, 235, 235));
        VersionList.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 0, 4, 0));
        VersionList.setForeground(new java.awt.Color(42, 42, 42));
        VersionList.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        VersionList.setFixedCellHeight(54);
        VersionList.setSelectionBackground(new java.awt.Color(196, 216, 240));
        VersionList.setSelectionForeground(new java.awt.Color(255, 255, 255));
        jScrollPane2.setViewportView(VersionList);

        VersionPanel.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        VersionFooter.setBackground(new java.awt.Color(220, 220, 220));
        VersionFooter.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 0, 0, 0, new java.awt.Color(196, 196, 196)));
        VersionPanel.add(VersionFooter, java.awt.BorderLayout.PAGE_END);

        LblCount.setText("0 commit");
        VersionPanel.add(LblCount, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(VersionPanel, java.awt.BorderLayout.LINE_END);

        pack();
    }// </editor-fold>//GEN-END:initComponents
        private void updateCommitCountLabel() {
        int count = versionService.getCount();
        LblCount.setText(count + (count == 1 ? " commit" : " commits"));
    }
    private void CommitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CommitButtonActionPerformed
      // 1. Prompt the user for a commit message using a popup dialog
        String message = javax.swing.JOptionPane.showInputDialog(
            this,
            "Enter a commit message:",
            "Commit Changes",
            javax.swing.JOptionPane.PLAIN_MESSAGE
        );

        // 2. If the user cancels the dialog or types nothing, just abort
        if (message == null || message.trim().isEmpty()) {
            return;
        }

        // 3. Get the current code from your editor area
        String currentCode = jTextArea2.getText();

        // 4. Save the new version using your VersionService
        com.mycompany.codevault.models.Version newVersion = versionService.saveVersion(message.trim(), currentCode);

        // 5. Add the new version to the TOP of the UI list (index 0)
        String displayText = newVersion.getMessage() + " (" + newVersion.getTimestamp() + ")";
        versionListModel.add(0, displayText);

        // 6. Update the total commit count label
        updateCommitCountLabel();

        // 7. Optional: Print a confirmation to the console panel
        OutputArea.append("[INFO] Successfully committed: " + message.trim() + "\n");
    
    }//GEN-LAST:event_CommitButtonActionPerformed

    private void BtnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnClearActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnClearActionPerformed

    private void RunButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RunButtonActionPerformed
    String code = jTextArea2.getText();
    RunButton.setEnabled(false);
    com.mycompany.codevault.Services.CodeRunnerService runner = 
        new com.mycompany.codevault.Services.CodeRunnerService(OutputArea);
    runner.runCode(code, () -> {RunButton.setEnabled(true);});

    }//GEN-LAST:event_RunButtonActionPerformed
    

    
    
    
    
    
    
    public static void main(String args[]) {
        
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
        java.awt.EventQueue.invokeLater(() -> new MainFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnClear;
    private javax.swing.JButton CommitButton;
    private javax.swing.JPanel ConsolePanel;
    private javax.swing.JLabel ConsoleTab;
    private javax.swing.JLabel Edit;
    private javax.swing.JPanel EditorPanel;
    private javax.swing.JPanel Header;
    private javax.swing.JPanel HeaderPanel;
    private javax.swing.JLabel LblCount;
    private javax.swing.JLabel LblVersion;
    private javax.swing.JPanel MenuBarPanel;
    private javax.swing.JTextArea OutputArea;
    private javax.swing.JPanel Rightpanel;
    private javax.swing.JLabel Run;
    private javax.swing.JButton RunButton;
    private javax.swing.JScrollPane Scroll;
    private javax.swing.JPanel ToolbarPanel;
    private javax.swing.JPanel VersionFooter;
    private javax.swing.JPanel VersionHeader;
    private javax.swing.JList<String> VersionList;
    private javax.swing.JPanel VersionPanel;
    private javax.swing.JLabel View;
    private javax.swing.JLabel file;
    private javax.swing.JLabel help;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTextArea jTextArea2;
    private javax.swing.JButton saveButton;
    // End of variables declaration//GEN-END:variables
}




