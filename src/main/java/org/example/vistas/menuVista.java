package org.example.vistas;

import org.example.DAO.ContactosDAO;
import org.example.DAO.ContactosDAOJDBC;
import org.example.models.Contactos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class menuVista extends JDialog{
    private JButton buttonContactos;
    private JButton buttonCategorias;
    private JPanel panel1;
    private JTable table1;
    private JPanel panel2;

    public menuVista(){
        setContentPane(panel1);
        setSize(600, 300);
        setLocationRelativeTo(null);

        cargarContactosEnTabla();


        buttonContactos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                contactosVista contactosVista = new contactosVista();
                contactosVista.setVisible(true);
            }
        });

    }

    private void cargarContactosEnTabla() {
        ContactosDAO dao = new ContactosDAOJDBC();
        List<Contactos> contactos = dao.listarTodos();

        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID", "Nombre", "Apellido", "Número de teléfono", "E-mail"}, 0);

        for (Contactos c : contactos) {
            model.addRow(new Object[]{c.getId(), c.getNombre(), c.getApellido(), c.getNumTelefono(), c.getCorreo()});
        }

        table1.setModel(model);
    }

    public static void main(String [] args){
        menuVista dialog = new menuVista();
        dialog.setVisible(true);
    }
}
