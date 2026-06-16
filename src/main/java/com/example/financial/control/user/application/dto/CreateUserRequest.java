package com.example.financial.control.user.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados para criação de usuário")
public record CreateUserRequest(
        @Schema(
                description = "Nome completo do usuário",
                example = "João Silva"
        )
        String name,

        @Schema(
                description = "Email do usuário",
                example = "joao@email.com"
        )
        String email,

        @Schema(
                description = "Senha do usuário",
                example = "123456"
        )
        String password
) {
}