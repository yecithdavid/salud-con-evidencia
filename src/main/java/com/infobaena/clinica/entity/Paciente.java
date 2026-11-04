package com.infobaena.clinica.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "paciente")
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String apellidos;
    private String nombre;
    private Integer edad;

    @Enumerated(EnumType.STRING)
    private Sexo sexo;

    private String direccion;
    private String email;
    private String telefono;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_paciente")
    private TipoPaciente tipoPaciente;

    public Paciente() {}

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }

    public Sexo getSexo() { return sexo; }
    public void setSexo(Sexo sexo) { this.sexo = sexo; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public TipoPaciente getTipoPaciente() { return tipoPaciente; }
    public void setTipoPaciente(TipoPaciente tipoPaciente) { this.tipoPaciente = tipoPaciente; }
}