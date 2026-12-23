package com.historiasclinicas.model;



import jakarta.persistence.*;
import jakarta.validation.constraints.*;
// Clase que representa la información de un paciente.
@Entity
@Table(name = "pacientes")
public class Paciente {

    // Identificador único generado automáticamente.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Datos personales y de contacto del paciente.
    @NotBlank(message = "El documento es obligatorio")
@Pattern(regexp = "[0-9]+", message = "El documento debe contener solamente numeros")
private String documento;
    @NotBlank(message = "Los nombres son obligatorios")
@Pattern(regexp = "[\\p{L}\\p{M} '\\-]+", message = "Los nombres no deben contener numeros ni simbolos no permitidos")
private String nombres;
    @NotBlank(message = "Los apellidos son obligatorios")
@Pattern(regexp = "[\\p{L}\\p{M} '\\-]+", message = "Los apellidos no deben contener numeros ni simbolos no permitidos")
private String apellidos;
    @NotBlank(message = "El telefono es obligatorio")
@Pattern(regexp = "[0-9]{10}", message = "El telefono debe contener exactamente 10 digitos")
private String telefono;
    @NotBlank(message = "El correo electronico es obligatorio")
@Email(message = "Ingrese un correo electronico valido")
private String correo;

    // Constructor vacío requerido por JPA.
    public Paciente() {
    }

    // Métodos para consultar y modificar los atributos.
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}
 
    
