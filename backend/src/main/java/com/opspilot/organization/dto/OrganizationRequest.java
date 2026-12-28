package com.opspilot.organization.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class OrganizationRequest {

    @NotBlank(message = "Le nom de l'organisation est obligatoire")
    @Size(max = 150)
    private String name;

    @NotBlank(message = "L'adresse email est obligatoire")
    @Email(message = "L'adresse email est invalide")
    @Size(max =150)
    private String email;

    @NotBlank(message = "Le slug est obligatoire")
    @Size(max = 100)
    private String slug;
}
