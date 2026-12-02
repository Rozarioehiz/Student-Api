package com.studentApi.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
public class Students {
    @Id
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private  String department;
    private  LocalDateTime createdAt;
}
