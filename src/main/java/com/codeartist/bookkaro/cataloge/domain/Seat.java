package com.codeartist.bookkaro.cataloge.domain;

import jakarta.persistence.*;

@Entity
@Table(name="seat",
        uniqueConstraints = @UniqueConstraint(name = "uk_screen_rowLabel_seatNumber",
                columnNames = {"screen","rowLabel","seatNumber"})
)
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "screenId", nullable = false ,foreignKey = @ForeignKey(name = "fk_screen_id"))
    private Screen screen;

    @Column(nullable = false,name = "row_label")
    private String rowLabel;

    @Column(nullable = false,name = "seat_number")
    private int seatNumber;

    protected Seat(){}
    public Seat(Screen screen, String rowLabel, int seatNumber) {
        this.screen = screen;
        this.rowLabel = rowLabel;
        this.seatNumber = seatNumber;
    }

    public Long getId() {return id;}
    public Screen getScreen() {return screen;}
    public String getRowLabel() {return rowLabel;}
    public int getSeatNumber() {return seatNumber;}
    public String getLabel(){return rowLabel+"-"+seatNumber;}
}
