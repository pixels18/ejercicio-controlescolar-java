package sistemadecontrolescolarpedri;


import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    static String url =
            "jdbc:mysql://localhost:3306/control_escolar_db";

    static String usuario =
            "root";

    static String password =
            "130306";

    public static Connection conectar(){

        Connection con = null;

        try{

            con = DriverManager.getConnection(
                    url,
                    usuario,
                    password
            );

            System.out.println(
                    "Conexión exitosa 😎"
            );

        }catch(Exception e){

            System.out.println(
                    e.getMessage()
            );
        }

        return con;
    }
}

