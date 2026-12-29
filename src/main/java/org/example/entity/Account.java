package org.example.entity;

import lombok.*;
import org.example.enums.AccountStep;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Account implements Serializable {

   private Long id;
   private String fullName;
   private String phoneNumber;
   private String password;

   private AccountStep step;
}
