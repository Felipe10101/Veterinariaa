package co.edu.uniquindio.poo;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Veterinaria nuevaVeterinaria = new Veterinaria("Vida Animal", "12343734");

        Propietario propietario1 = new Propietario("Juan Perez", "3001234567", "Calle 123");

        boolean respuestaCreacion = nuevaVeterinaria.agregarMascota("Pedro", "Perro",
                "Cocker", 12, "1223456", propietario1);

        if (respuestaCreacion) {
            JOptionPane.showMessageDialog(null, "Mascota agregada correctamente");
        }else{
            JOptionPane.showMessageDialog(null, "Mascota no agregada");
        }

        // Mostrar la lista de mascotas
        StringBuilder sb = new StringBuilder("Lista de Mascotas:\n");
        for (Mascota m : nuevaVeterinaria.obtenerListaMascotas()) {
            if (m != null) {
                sb.append(m.toString()).append("\n");
            }
        }
        JOptionPane.showMessageDialog(null, sb.toString());

        // Calcular costo consulta
        double costo = nuevaVeterinaria.calcularCostoConsulta("1223456");
        JOptionPane.showMessageDialog(null, "El costo de la consulta es: $" + costo);
    }
}