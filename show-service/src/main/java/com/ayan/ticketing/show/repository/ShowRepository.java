package com.ayan.ticketing.show.repository;

import com.ayan.ticketing.show.entity.Show;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {

    Page<Show> findByVenue_City(String city, Pageable pageable);

    Page<Show> findByStartTimeBetween(Instant from, Instant to, Pageable pageable);
}
