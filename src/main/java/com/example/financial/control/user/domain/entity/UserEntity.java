package com.example.financial.control.user.domain.entity;

import com.example.financial.control.core.exception.CustomException;
import org.springframework.http.HttpStatus;

public class UserEntity {
    private String id;
    private String password;
    private String email;
    private String name;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if(!email.contains("@")){
            throw new CustomException("E-mail inválido", HttpStatus.NOT_ACCEPTABLE);
        }
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name.isBlank()){
            throw new CustomException("Nome inválido", HttpStatus.NOT_ACCEPTABLE);
        }
        this.name = name;
    }
}
