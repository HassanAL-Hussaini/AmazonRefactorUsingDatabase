package com.example.amazonrefactorwithdatabase.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class CategoryID {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name cannot be empty. Please enter a name.")
    @Size(min = 2,max = 20 ,  message = "Name must be at least 2 characters long. and nor more than 20")
    @Column(columnDefinition = "varchar(20) not null")
    private String name;
}
