package org.example.entity;


import lombok.Getter;
import lombok.Setter;
import org.example.enums.LoginStep;

@Getter
@Setter
public class LoginAccount {

    private String phoneNumber;
    private String password;

    private LoginStep step;
}
