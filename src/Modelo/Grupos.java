package Modelo;

public class Grupos {

    int id;
    String nombre;
    int id_horario;

    public Grupos() {
    }

    public Grupos(int id, String nombre, int id_horario) {
        this.id = id;
        this.nombre = nombre;
        this.id_horario = id_horario;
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

    public int getId_horario() {
        return id_horario;
    }

    public void setId_horario(int id_horario) {
        this.id_horario = id_horario;
    }

}
