package com.example.amazonrefactorwithdatabase.Model;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryID {
    @NotEmpty(message = "ID cannot be empty. Please provide a valid ID.")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name cannot be empty. Please enter a name.")
    @Size(min = 2, message = "Name must be at least 4 characters long.")
    @Column(columnDefinition = "varchar(20) not null")
    private String name;
}
