package com.registro.personal.model;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class Persona {

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(min = 3, max = 50, message = "Los nombres deben tener entre 3 y 50 caracteres")
    private String nombres;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(min = 3, max = 50, message = "Los apellidos deben tener entre 3 y 50 caracteres")
    private String apellidos;

    @NotBlank(message = "La cédula es obligatoria")
    @Size(min = 10, max = 10, message = "La cédula debe contener 10 dígitos")
    private String cedula;

    @NotNull(message = "La edad es obligatoria")
    @Min(value = 18, message = "La edad mínima es 18 años")
    @Max(value = 100, message = "La edad máxima es 100 años")
    private Integer edad;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "Ingrese un correo válido")
    private String correo;

    @NotBlank(message = "El teléfono es obligatorio")
    @Size(min = 10, max = 10, message = "El teléfono debe contener 10 dígitos")
    private String telefono;

    @NotBlank(message = "La dirección es obligatoria")
    private String direccion;

    @NotBlank(message = "La ciudad es obligatoria")
    private String ciudad;

    @NotBlank(message = "Seleccione un género")
    private String genero;

    @NotBlank(message = "Seleccione un estado civil")
    private String estadoCivil;

    @NotBlank(message = "Ingrese una ocupación")
    private String ocupacion;

    @NotBlank(message = "Seleccione un nivel de educación")
    private String nivelEducacion;
}