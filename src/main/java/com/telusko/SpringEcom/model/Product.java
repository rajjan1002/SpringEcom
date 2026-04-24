package com.telusko.SpringEcom.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Data      // (Lombok)
@NoArgsConstructor
@AllArgsConstructor
//Why needed?
//JPA requires default constructor
//AllArgsConstructor helps in manual object creation
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    👉 Auto-increment ID
    private int id;
    private String name;
    private String description;
    private String brand;
    private BigDecimal price;
    private String category;
    private Date releaseDate;
    private boolean productAvailable;
    private int stockQuantity;
    private String imageName;
    private String imageType;
    @Lob
    private byte[] imageData;

    public Product(int id){
        this.id = id;
    }

}