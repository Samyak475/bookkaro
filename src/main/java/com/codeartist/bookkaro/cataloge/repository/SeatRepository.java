package com.codeartist.bookkaro.cataloge.repository;

import com.codeartist.bookkaro.cataloge.domain.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat,Long> {
    public List<Seat> findByScreenIdOrderByRowLabelAscSeatNumberAsc(Long screenId);
}
