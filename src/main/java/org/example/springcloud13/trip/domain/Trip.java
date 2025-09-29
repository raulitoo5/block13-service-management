package org.example.springcloud13.trip.domain;

import jakarta.persistence.*;
import lombok.Data;
import org.example.springcloud13.client.domain.Client;

import java.util.Date;
import java.util.List;

@Entity
@Data
public class Trip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String origin;
    private String destination;
    private Date departureDate;
    private Date arrivalDate;
    private String status;

    @ManyToMany
    @JoinTable(name = "trip_passenger",
            joinColumns = @JoinColumn(name = "trip_id"),
            inverseJoinColumns = @JoinColumn(name = "passenger_id")
    )
    private List<Client> passengers;
}
