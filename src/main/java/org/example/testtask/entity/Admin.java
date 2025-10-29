package org.example.testtask.entity;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Admin {

    private int id;
    private String login;
    private String password;
    private String companyid;

}
