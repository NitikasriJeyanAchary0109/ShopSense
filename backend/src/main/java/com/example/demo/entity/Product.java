package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name ="product")
@Getter
@Setter
public class Product{
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)  
  private int id;

  @ManyToOne
  @JoinColumn(name = "seller_id")
  private Seller seller_id;   

  private String name;
  private String description;
  private double price;
  private int stock_qty;
}