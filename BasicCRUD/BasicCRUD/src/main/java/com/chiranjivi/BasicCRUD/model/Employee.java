package com.chiranjivi.BasicCRUD.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Employee {
    private int id;
    private String name;
    private double salary;
    private String department;

}
