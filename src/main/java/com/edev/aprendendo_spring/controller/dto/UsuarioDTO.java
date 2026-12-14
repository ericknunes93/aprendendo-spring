package com.edev.aprendendo_spring.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import  lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class UsuarioDTO {

    private String email;
    private String senha;
}
