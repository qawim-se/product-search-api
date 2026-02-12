package com.dev.productsearchapi.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.TextScore;

@Data
@Document(collation = "Product")
public class Product {

    @Id
    private String id;

    @Indexed(unique = true)
    private String itemId;

    private String itemName;
    private String category;
    private boolean inStock;

    @TextScore
    private Float score;
}
