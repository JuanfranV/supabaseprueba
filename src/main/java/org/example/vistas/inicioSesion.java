package org.example.vistas;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class inicioSesion extends JDialog {
    private JTextField teFiUsernameIn;
    private JTextField teFiPasswordIn;
    private JButton buttonInSe;
    private JPanel panel1;

    public inicioSesion() {
        setContentPane(panel1);
        setSize(600, 450);
        setLocation(null);


        buttonInSe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String contra = teFiPasswordIn.getText();
                String username = teFiUsernameIn.getText();
                if(username.equals("username") && contra.equals("contra123")){
                    menuVista menuVista = new menuVista();
                    menuVista.setVisible(true);
                }
            }
            });
    }

    public static void main(String [] args){
        try{
            UIManager.setLookAndFeel(new FlatLightLaf());
        }catch (Exception e){
            e.printStackTrace();
        }

        inicioSesion dialog = new inicioSesion();
        dialog.setVisible(true);
    }
}


