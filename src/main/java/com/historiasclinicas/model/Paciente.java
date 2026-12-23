package com.historiasclinicas.model;



import jakarta.persistence.*;

// Clase que representa la información de un paciente.
@Entity
@Table(name = "pacientes")
public class Paciente {

    // Identificador único generado automáticamente.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Datos personales y de contacto del paciente.
    private String documento;
    private String nombres;
    private String apellidos;
    private String telefono;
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
 
    
