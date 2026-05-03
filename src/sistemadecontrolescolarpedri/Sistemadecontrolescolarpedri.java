package sistemadecontrolescolarpedri;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Sistemadecontrolescolarpedri extends JFrame {

    JPanel panelIzquierdo;
    JPanel panelSuperior;

    JLabel titulo;

    JLabel lblNombre;
    JLabel lblMatricula;
    JLabel lblCarrera;

    JTextField txtNombre;
    JTextField txtMatricula;
    JTextField txtCarrera;

    JButton btnGuardar;
    JButton btnEliminar;
    JButton btnLimpiar;

    JTable tabla;

    JScrollPane scroll;

    DefaultTableModel modelo;

    EstudianteDAO dao = new EstudianteDAO();

    public Sistemadecontrolescolarpedri(){

        setTitle("Sistema Escolar Pedri");

        setSize(1000,650);

        setLayout(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        getContentPane().setBackground(
                new Color(230,230,230)
        );

        // PANEL SUPERIOR

        panelSuperior = new JPanel();

        panelSuperior.setLayout(null);

        panelSuperior.setBackground(
                new Color(45,45,45)
        );

        panelSuperior.setBounds(0,0,1000,80);

        add(panelSuperior);

        titulo = new JLabel(
                "SISTEMA CONTROL ESCOLAR"
        );

        titulo.setForeground(Color.WHITE);

        titulo.setFont(
                new Font("Segoe UI", Font.BOLD, 28)
        );

        titulo.setBounds(280,20,500,40);

        panelSuperior.add(titulo);

        // PANEL IZQUIERDO

        panelIzquierdo = new JPanel();

        panelIzquierdo.setLayout(null);

        panelIzquierdo.setBackground(
                Color.WHITE
        );

        panelIzquierdo.setBounds(40,120,320,450);

        add(panelIzquierdo);

        // LABEL NOMBRE

        lblNombre = new JLabel("Nombre");

        lblNombre.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );

        lblNombre.setBounds(25,30,100,30);

        panelIzquierdo.add(lblNombre);

        // TXT NOMBRE

        txtNombre = new JTextField();

        txtNombre.setBounds(25,60,250,35);

        panelIzquierdo.add(txtNombre);

        // LABEL MATRICULA

        lblMatricula = new JLabel("Matrícula");

        lblMatricula.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );

        lblMatricula.setBounds(25,120,100,30);

        panelIzquierdo.add(lblMatricula);

        // TXT MATRICULA

        txtMatricula = new JTextField();

        txtMatricula.setBounds(25,150,250,35);

        panelIzquierdo.add(txtMatricula);

        // LABEL CARRERA

        lblCarrera = new JLabel("Carrera");

        lblCarrera.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );

        lblCarrera.setBounds(25,210,100,30);

        panelIzquierdo.add(lblCarrera);

        // TXT CARRERA

        txtCarrera = new JTextField();

        txtCarrera.setBounds(25,240,250,35);

        panelIzquierdo.add(txtCarrera);

        // BOTON GUARDAR

        btnGuardar = new JButton("Guardar");

        btnGuardar.setBounds(80,320,150,40);

        btnGuardar.setBackground(
                new Color(0,120,215)
        );

        btnGuardar.setForeground(Color.WHITE);

        btnGuardar.setFont(
                new Font("Segoe UI", Font.BOLD, 15)
        );

        panelIzquierdo.add(btnGuardar);

        // BOTON ELIMINAR

        btnEliminar = new JButton("Eliminar");

        btnEliminar.setBounds(80,380,150,40);

        btnEliminar.setBackground(
                new Color(220,53,69)
        );

        btnEliminar.setForeground(Color.WHITE);

        btnEliminar.setFont(
                new Font("Segoe UI", Font.BOLD, 15)
        );

        panelIzquierdo.add(btnEliminar);

        // TABLA

        modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Matrícula");
        modelo.addColumn("Carrera");

        tabla = new JTable(modelo);

        tabla.setRowHeight(28);

        tabla.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        tabla.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        scroll = new JScrollPane(tabla);

        scroll.setBounds(400,120,540,450);

        add(scroll);

        // EVENTOS

        btnGuardar.addActionListener(e -> {

            guardar();
        });

        btnEliminar.addActionListener(e -> {

            eliminar();
        });

        cargarTabla();

        setLocationRelativeTo(null);
    }

    public void guardar(){

        Estudiante e = new Estudiante();

        e.setNombre(
                txtNombre.getText()
        );

        e.setMatricula(
                txtMatricula.getText()
        );

        e.setCarrera(
                txtCarrera.getText()
        );

        dao.guardar(e);

        cargarTabla();

        limpiar();

        JOptionPane.showMessageDialog(
                null,
                "Guardado correctamente 😎"
        );
    }

    public void cargarTabla(){

        modelo.setRowCount(0);

        for(Estudiante e : dao.obtenerLista()){

            Object fila[] = {

                    e.getId(),
                    e.getNombre(),
                    e.getMatricula(),
                    e.getCarrera()
            };

            modelo.addRow(fila);
        }
    }

    public void eliminar(){

        int fila = tabla.getSelectedRow();

        if(fila >= 0){

            int id =
                    Integer.parseInt(
                    modelo.getValueAt(
                            fila,
                            0
                    ).toString()
            );

            dao.eliminar(id);

            cargarTabla();

            JOptionPane.showMessageDialog(
                    null,
                    "Registro eliminado"
            );

        }else{

            JOptionPane.showMessageDialog(
                    null,
                    "Selecciona una fila"
            );
        }
    }

    public void limpiar(){

        txtNombre.setText("");

        txtMatricula.setText("");

        txtCarrera.setText("");
    }

    public static void main(String[] args) {

        Sistemadecontrolescolarpedri v =
                new Sistemadecontrolescolarpedri();

        v.setVisible(true);
    }
}
