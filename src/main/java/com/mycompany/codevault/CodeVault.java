package com.mycompany.codevault;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


import com.mycompany.codevault.ui.MainFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 *
 * @author Apex
 */
public class CodeVault {

    public static void main(String[] args) {
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Falls back to default Java (Metal) L&F — not a fatal error
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }
        
        
        SwingUtilities.invokeLater(MainFrame::new);
        
    }
}
