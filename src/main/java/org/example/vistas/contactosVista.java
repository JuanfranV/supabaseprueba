package org.example.vistas;

import org.example.DAO.ContactosDAO;
import org.example.DAO.ContactosDAOJDBC;
import org.example.models.Contactos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class contactosVista extends JDialog{
    private JButton buttonActLis;
    private JButton buttonAgrConMen;
    private JButton buttonEdiConMen;
    private JButton buttonEliConMen;
    private JPanel paAgregarContacto;
    private JTextField tefiNombreAgrCon;
    private JTextField teFiEmailAgrCon;
    private JButton buttonAgregarContacto;
    private JPanel paEdtarContacto;
    private JTextField teFiApellidoActCon;
    private JButton buttonActualizarContacto;
    private JTextField teFiIdActCon;
    private JPanel paEliminarContacto;
    private JTextField teFiIdElmCon;
    private JButton buttonEliminarContacto;
    private JButton volverButton;
    private JTextField teFiApellidoAgrCon;
    private JTextField teFiNumTelefonoAgreCont;
    private JTextField teFiNombreActCon;
    private JTextField teFiTelefonoActCon;
    private JTextField teFiEmailActCon;
    private JButton buttonCategoriasActCon;
    private JPanel panel1;
    private JTable tableContactos;


    public contactosVista(){
        setContentPane(panel1);
        setSize(600, 400);
        setLocationRelativeTo(null);
        paAgregarContacto.setVisible(false);
        paEdtarContacto.setVisible(false);
        paEliminarContacto.setVisible(false);


        cargarContactosEnLaTabla();

        buttonActLis.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarContactosEnLaTabla();
            }
        });


        buttonAgrConMen.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                paAgregarContacto.setVisible(true);
                paEdtarContacto.setVisible(false);
                paEliminarContacto.setVisible(false);
            }
        });


        buttonEdiConMen.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                paAgregarContacto.setVisible(false);
                paEdtarContacto.setVisible(true);
                paEliminarContacto.setVisible(false);
            }
        });

        buttonEliConMen.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                paAgregarContacto.setVisible(false);
                paEdtarContacto.setVisible(false);
                paEliminarContacto.setVisible(true);
            }
        });




        buttonAgregarContacto.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = tefiNombreAgrCon.getText();
                String apellido = teFiApellidoAgrCon.getText();
                String numTelefono = teFiNumTelefonoAgreCont.getText();
                String email = teFiEmailAgrCon.getText();

                ContactosDAO dao = new ContactosDAOJDBC();

                Contactos nuevo = new Contactos();
                nuevo.setNombre(nombre);
                nuevo.setApellido(apellido);
                nuevo.setCorreo(email);
                nuevo.setNumTelefono(numTelefono);

                dao.crear(nuevo);

            }
        });
    }

    private void cargarContactosEnLaTabla() {
        ContactosDAO dao = new ContactosDAOJDBC();
        List<Contactos> contactos = dao.listarTodos();

        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID", "Nombre", "Apellido", "Número de teléfono", "E-mail"}, 0);

        for (Contactos c : contactos) {
            model.addRow(new Object[]{c.getId(), c.getNombre(), c.getApellido(), c.getNumTelefono(), c.getCorreo()});
        }

        tableContactos.setModel(model);
    }

    public static void main(String [] args){
        contactosVista dialog = new contactosVista();
        dialog.setVisible(true);
    }
    }
