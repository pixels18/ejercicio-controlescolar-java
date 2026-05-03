package sistemadecontrolescolarpedri;


public class Estudiante {

    private int id;
    private String nombre;
    private String matricula;
    private String carrera;

    public Estudiante() {
    }

    public Estudiante(int id,
                       String nombre,
                       String matricula,
                       String carrera) {

        this.id = id;
        this.nombre = nombre;
        this.matricula = matricula;
        this.carrera = carrera;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
}
