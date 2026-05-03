package sistemadecontrolescolarpedri;


import java.sql.*;
import java.util.ArrayList;

public class EstudianteDAO {

    public void guardar(Estudiante e){

        try{

            Connection con =
                    ConexionBD.conectar();

            String sql =
                    "INSERT INTO estudiantes(nombre, matricula, carrera) VALUES (?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    e.getNombre()
            );

            ps.setString(
                    2,
                    e.getMatricula()
            );

            ps.setString(
                    3,
                    e.getCarrera()
            );

            ps.executeUpdate();

        }catch(Exception ex){

            System.out.println(
                    ex.getMessage()
            );
        }
    }

    public ArrayList<Estudiante> obtenerLista(){

        ArrayList<Estudiante> lista =
                new ArrayList<>();

        try{

            Connection con =
                    ConexionBD.conectar();

            String sql =
                    "SELECT * FROM estudiantes";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()){

                Estudiante e =
                        new Estudiante();

                e.setId(
                        rs.getInt("id")
                );

                e.setNombre(
                        rs.getString("nombre")
                );

                e.setMatricula(
                        rs.getString("matricula")
                );

                e.setCarrera(
                        rs.getString("carrera")
                );

                lista.add(e);
            }

        }catch(Exception ex){

            System.out.println(
                    ex.getMessage()
            );
        }

        return lista;
    }

    public void eliminar(int id){

        try{

            Connection con =
                    ConexionBD.conectar();

            String sql =
                    "DELETE FROM estudiantes WHERE id = ?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,id);

            ps.executeUpdate();

        }catch(Exception ex){

            System.out.println(
                    ex.getMessage()
            );
        }
    }
}
