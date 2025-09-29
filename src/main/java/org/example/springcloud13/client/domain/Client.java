package org.example.springcloud13.client.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;
import org.example.springcloud13.trip.domain.Trip;

@Entity
@Data
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String lastName;
    private int age;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String phone;
}
