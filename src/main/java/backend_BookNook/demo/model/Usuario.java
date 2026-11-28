package backend_BookNook.demo.model;

import backend_BookNook.demo.enums.Rol;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "usuarios")
public class Usuario {

    @Id
    private String id;

    private String nombre;
    private String apellido;
    private String correo;
    private String telefono;
    private String direccion;
    private String password;
    private Rol rol;
}