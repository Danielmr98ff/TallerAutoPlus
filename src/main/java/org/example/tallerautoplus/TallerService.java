package org.example.tallerautoplus;

import java.time.LocalDate;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class TallerService {
    private static final ObservableList<Vehiculo> vehiculos = FXCollections.observableArrayList();

    static {
        Vehiculo v1 = new Vehiculo("1234ABC", "Turismo", LocalDate.of(2018, 6, 20), "Javier Ortega", "600555666");
        v1.getReparaciones().add(new Reparacion(LocalDate.of(2025, 2, 14), "Cambio de frenos", 180.50));
        v1.getReparaciones().add(new Reparacion(LocalDate.of(2025, 3, 2), "Revisión pre-ITV", 65.00));

        Vehiculo v2 = new Vehiculo("5678DEF", "Moto", LocalDate.of(2022, 3, 20), "Carlos Ruiz", "600333444");
        v2.getReparaciones().add(new Reparacion(LocalDate.of(2025, 4, 2), "Revisión frenos", 180.50));

        Vehiculo v3 = new Vehiculo("9012GHI", "Furgoneta", LocalDate.of(2019, 11, 1), "Marta Díaz", "600555666");

        vehiculos.addAll(v1, v2, v3);
    }

    public static ObservableList<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public static void agregarVehiculo(Vehiculo v) {
        vehiculos.add(v);
    }

    public static void eliminarVehiculo(Vehiculo v) {
        vehiculos.remove(v);
    }

    public static int contarPorTipo(String tipo) {
        int contador = 0;
        for (Vehiculo v : vehiculos) {
            if (v.getTipo().equalsIgnoreCase(tipo)) {
                contador++;
            }
        }
        return contador;
    }

    public static double getTotalFacturadoTaller() {
        double total = 0;
        for (Vehiculo v : vehiculos) {
            total += v.getTotalFacturado();
        }
        return total;
    }
}