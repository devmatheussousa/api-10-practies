package dev.matheus.api10practices;

import jakarta.validation.constraints.NotBlank;

//Agora se for uma solicitacao POST, eu quero que o cliente me envie um objeto do tipo UserRequest
public record UserRequest(
        @NotBlank String name,
        @NotBlank String email,
        @NotBlank String password
) {
}
