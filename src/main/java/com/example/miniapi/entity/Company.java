package com.example.miniapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "companies")
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "company_id")
    private Long id;
    @Column(nullable = false, unique = true, length = 200)
    private String name;
    @Column(nullable = false, columnDefinition = "text")
    private String address;
    @Column(nullable = false, columnDefinition = "text")
    private String website;
}
