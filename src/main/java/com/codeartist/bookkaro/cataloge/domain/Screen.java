package com.codeartist.bookkaro.cataloge.domain;

import jakarta.persistence.*;
import org.jspecify.annotations.NonNull;

@Entity
@Table(name ="screen" ,
        uniqueConstraints = @UniqueConstraint(

                name = "uk_screen_name_rowCount_seatsPerRow", columnNames = {"name","rowCount","seatsPerRow"}
        ))
public class Screen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,length = 50)
    private String name;
    @Column(nullable = false,name = "row_count")
    private int rowCount;
    @Column(nullable = false,name = "seats_per_row")
    private int seatsPerRow;
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(
    name = "venue_id",foreignKey = @ForeignKey(name = "fk_screen_venue"),nullable = false
    )
    private Venue venue;

    public Screen() {}; // for JPA we need empty Contructor

    public Screen(String name, int rowCount, int seatsPerRow,Venue venue) {
        this.name = name;
        this.rowCount = rowCount;
        this.seatsPerRow = seatsPerRow;
        this.venue = venue;
    }

    public Long getId() {return id;}
    public String getName() {return name;}
    public int getRowCount() {return rowCount;}
    public int getSeatsPerRow() {return seatsPerRow;}
    public Venue getVenue() {return venue;}
}
