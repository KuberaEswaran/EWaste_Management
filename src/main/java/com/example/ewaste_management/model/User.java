package com.example.ewaste_management.model;

import jakarta.persistence.Entity;
import lombok.Data;


@Data
public class User {

    private String name;
    private String email;

}
