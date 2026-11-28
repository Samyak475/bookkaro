package com.codeartist.bookkaro.cataloge.domain;

import jakarta.persistence.*;

@Entity // Used to mark this class as an DB Table all below fields are column with 1 PK
@Table(name = "venue",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_venue_name_city_address",
                columnNames = {"name","city","address"}
        )) // Use to mark the table name and various other properties

public class Venue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 100)
    private String name;

    @Column(length = 255)
    private String address;
    @Column(nullable = false,length = 50)
    private String city;
    // JPA requries No Arg Constructor
    protected  Venue() {
    }
    public Venue( String name, String address, String city) {

        this.name = name;
        this.address = address;
        this.city = city;
    }
    public void updateVenue(String name, String address, String city) {

        this.name = name;
        this.address = address;
        this.city = city;
    }
    public Long getId() {return this.id;}
    public String getName() {return this.name;}
    public String getAddress() {return this.address;}
    public String getCity() {return this.city;}

}
