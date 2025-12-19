package com.digi.controller.model;

import com.digi.enams.Status;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class User {
    private int userId;
    private String name;
    private String surname;
    private int year;
    private String email;
    private String password;
    private String verifyCode;
    private String resetToken;
    private Status status;

}
