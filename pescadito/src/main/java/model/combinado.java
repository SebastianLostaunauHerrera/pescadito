package model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

public class combinado {
    public Combinado(String nombre, String descripcion, Double precio, Boolean disponible, String categoria) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.disponible = disponible;
        this.categoria = categoria;
    }

}
