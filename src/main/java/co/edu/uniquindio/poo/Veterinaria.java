package co.edu.uniquindio.poo;

public class Veterinaria {
    private String nombre;
    private String nit;
    private Mascota[] listMascotas;
    private Propietario[] listPropietarios;

    // ------------- Constructor -------------------
    public Veterinaria(String nombre, String nit) {
        this.nombre = nombre;
        this.nit = nit;
        listMascotas = new Mascota[10];
        listPropietarios = new Propietario[10];
    }

    // ------------- CRUD -------------------

    public boolean agregarMascota(String nombre, String tipoAnimal, String raza, int edad, String idAnimal, Propietario propietario){
        Mascota nuevaMascota =
                new Mascota(nombre, tipoAnimal, raza, edad, idAnimal, propietario);

        for (int i = 0; i < listMascotas.length; i++) {
            if (listMascotas[i] != null && listMascotas[i].getIdAnimal().equals(idAnimal)) {
                return false;
            }
        }
        for (int i = 0; i < listMascotas.length; i++) {
            if(listMascotas[i] == null){
                listMascotas[i] = nuevaMascota;
                return true;
            }
        }
        return false;
    }

    public Mascota obtenerMascota(String idAnimal){
        int indexMascota = obtenerPosicionMascota(idAnimal);
        if(indexMascota == -1) return null;

        return listMascotas[indexMascota];
    }

    public Mascota[] obtenerListaMascotas(){
        return listMascotas;
    }


    public boolean actualizarMascota(String idAnimal, String nombre, int edad){

        int indexMascota = obtenerPosicionMascota(idAnimal);
        if(indexMascota == -1) return false;

        Mascota actualizarMascota = listMascotas[indexMascota];

        actualizarMascota.setNombre(nombre);
        actualizarMascota.setEdad(edad);
        return true;
    }


    public boolean eliminarMascota(String idAnimal){
        int indexMascota = obtenerPosicionMascota(idAnimal);

        if(indexMascota == -1) return false;

        listMascotas[indexMascota] = null;
        return true;
    }

    private int obtenerPosicionMascota(String idAnimal){
        for(int i = 0; i < listMascotas.length; i++){
            if(listMascotas[i] != null &&
                    listMascotas[i].getIdAnimal().equals(idAnimal)){
                return i;
            }
        }
        return -1;
    }


    public boolean agregarPropietario(String nombre, String numeroContacto, String idPropietario, String direccion){
        Propietario nuevoPropietario =
                new Propietario(nombre,numeroContacto, idPropietario, direccion);
        for (int i = 0; i < listPropietarios.length; i++){
            if (listPropietarios[i] != null && listPropietarios[i].getIdPropietario().equals(idPropietario)) {
                return false;
            }
        }
        for (int i= 0; i <listPropietarios.length; i++){
            if(listPropietarios[i] == null){
                listPropietarios[i] = nuevoPropietario;
                return true;

            }
        }
        return false;
    }

    public double calcularCostoConsulta(String idAnimal){
        Mascota mascota = obtenerMascota(idAnimal);
        if(mascota == null) return -1;

        double costo = 50000; // valor base

        if(mascota.getTipoAnimal().equalsIgnoreCase("perro") ||
                mascota.getTipoAnimal().equalsIgnoreCase("gato")){
            costo += 10000;
        }

        if(mascota.getEdad() > 10){
            costo += 15000;
        }

        return costo;
    }



    // ------------- Getters And Setters -------------------
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNit() {
        return nit;
    }
}

