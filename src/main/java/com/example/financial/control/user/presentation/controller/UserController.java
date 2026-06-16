package com.example.financial.control.user.presentation.controller;

import com.example.financial.control.user.application.dto.AuthUserRequest;
import com.example.financial.control.user.application.dto.CreateUserRequest;
import com.example.financial.control.user.application.dto.GetUserInformation;
import com.example.financial.control.user.application.dto.UpdateUserRequest;
import com.example.financial.control.user.application.usecase.CreateUserUseCase;
import com.example.financial.control.user.application.usecase.LoginUseCase;
import com.example.financial.control.user.application.usecase.UpdateUserUseCase;
import com.example.financial.control.user.domain.entity.UserEntity;
import com.example.financial.control.user.presentation.response.LoginResponse;
import com.example.financial.control.user.presentation.response.UserResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/user")
@Tag(name = "Usuários", description = "Operações relacionadas aos usuários")
public class UserController {
    private final CreateUserUseCase createUserUseCase;
    private final LoginUseCase loginUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final GetUserInformation getUserInformation;
    public UserController(CreateUserUseCase createUserUseCase, LoginUseCase loginUseCase, UpdateUserUseCase updateUserUseCase, GetUserInformation getUserInformation) {
        this.createUserUseCase = createUserUseCase;
        this.loginUseCase = loginUseCase;
        this.updateUserUseCase = updateUserUseCase;
        this. getUserInformation = getUserInformation;
    }

    @PostMapping
    @Operation(
            summary = "Criar usuário",
            description = "Cria um novo usuário no sistema"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Usuário criado"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    public ResponseEntity<Void> create(
            @RequestBody CreateUserRequest request) {

            createUserUseCase.execute(request);
            return ResponseEntity.status(HttpStatus.CREATED).build();

    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> auth(@RequestBody AuthUserRequest request){

           String token = loginUseCase.execute(request.login(),request.password());

            return ResponseEntity.status(HttpStatus.OK).body(new LoginResponse(token));

    }

    @PatchMapping("/{id}/update")
    public ResponseEntity<Void> updateUser(@PathVariable UUID id, @RequestBody UpdateUserRequest body){

            final UserEntity updatedUser = new UserEntity();
            updatedUser.setEmail(body.email());
            updatedUser.setName(body.name());
           updateUserUseCase.execute(id,updatedUser);

            return ResponseEntity.status(HttpStatus.OK).build();

    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getUserInformation(){


        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        assert authentication != null;
        String id = authentication.getName();
        UserEntity user = getUserInformation.execute(UUID.fromString(id));
        return ResponseEntity.status(HttpStatus.OK)
                .body(new UserResponse(
                        user.getId(),
                        user.getEmail(),
                        user.getName()
                ));

    }
}
