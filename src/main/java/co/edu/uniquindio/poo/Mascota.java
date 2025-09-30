package co.edu.uniquindio.poo;

public class Mascota {
    // ------------- Atributos -------------------
    private String nombre;
    private String tipoAnimal;
    private String raza;
    private int edad;
    private String idAnimal;
    private Propietario propietario;

    // ------------- Constructor -------------------
    public Mascota(String nombre, String tipoAnimal, String raza, int edad,
                    String idAnimal, Propietario propietario) {

        this.nombre = nombre;
        this.tipoAnimal = tipoAnimal;
        this.raza = raza;
        this.edad = edad;
        this.idAnimal = idAnimal;
        this.propietario = propietario;
    }

    @Override
    public String toString() {
        return "Mascota {" +
                "\n Nombre: " + nombre +
                "\n Especie: " + tipoAnimal +
                "\n raza: " + raza +
                "\n Edad: " + edad +
                "\n Numero de identificacion: " + idAnimal +
                "\n Propietario: " + propietario +
                "\n}";
    }

    // ------------- Getters And Setters -------------------

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoAnimal() {
        return tipoAnimal;
    }

    public String getRaza() {
        return raza;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getIdAnimal() {
        return idAnimal;
    }
    public Propietario getPropietario() {
        return propietario; }
}
