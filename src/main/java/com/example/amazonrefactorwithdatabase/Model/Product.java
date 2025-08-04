package com.example.amazonrefactorwithdatabase.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Product name cannot be empty.")
    @Size(min = 4, message = "Product name must be at least 4 characters long.")
    @Column(columnDefinition = "varchar(20) not null")
    private String name;
    // for fetching APi from jsonPlaceHolder Comment.
    private String body;

    @NotNull
    @Positive(message = "Product price must be a positive number.")
    @Column(columnDefinition = "double not null")
    private double price;

    @NotNull(message = "Category ID must not be null. Please assign a valid category.")
    //category is object so use notNull with it.
    @ManyToOne
    @JoinColumn(name = "category_id", referencedColumnName = "id")
//    Foreign Key
    private CategoryID categoryID;//add Object of name and id;

    @NotNull(message="content creator product must not be empty")
    @Column(columnDefinition = "boolean not null default false")
    private boolean isContentCreatorProduct = false;
}
