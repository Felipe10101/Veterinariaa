package co.edu.uniquindio.poo;

public class Propietario {
    private String nombre;
    private String numeroContacto;
    private String idPropietario;
    private String direccion;

    public Propietario(String nombre, String numeroContacto, String idPropietario, String direccion) {
        this.nombre = nombre;
        this.numeroContacto = numeroContacto;
        this.idPropietario = idPropietario;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getNumeroContacto() {
        return numeroContacto;
    }
    public void setNumeroContacto(String numeroContacto){
        this.numeroContacto = numeroContacto;
    }

    public String getIdPropietario(){
        return idPropietario;
    }

    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion){
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Propietario {" +
                "\n Nombre: " + nombre +
                "\n Contacto: " + numeroContacto +
                "\n Id: " + idPropietario +
                "\n Dirección: " + direccion +
                "\n}";
    }
    @Test
    public void TestnumeroIgual(){

    }
}