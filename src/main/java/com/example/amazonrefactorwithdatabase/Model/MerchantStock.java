package com.example.amazonrefactorwithdatabase.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class MerchantStock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Product ID cannot be empty. Please provide the associated product ID.")
    @Column(columnDefinition = "int not null")//from jakrta Persistence
    private Integer productId;

    @NotNull(message = "Merchant ID cannot be empty. Please provide the associated merchant ID.")
    @Column(columnDefinition = "int not null")
    private Integer merchantId;

    @NotNull(message = "Stock cannot be null. Please enter an initial stock quantity.")
    @Column(columnDefinition = "int not null")
    private Integer stock;

    @NotNull(message = "quantity for Content Creator must notbe Null")
    @Positive(message = "quantity for Content Creator must be Positive Number")
    @Max(value = 10, message = "Maximum quantity for Content Creator is 10")
    @Column(columnDefinition = "int not null")
    private Integer quantityForContentCreator;//يحدد التاجر اثناء انشاء ميرشنت ستوك كم عدد القطع اللي يبي يوزعها بالمجان على صناع المحتوى
}
