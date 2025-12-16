package com.company.interviewscheduler.repository;

import com.company.interviewscheduler.entity.AvailabilitySlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;


import java.util.List;

public interface AvailabilitySlotRepository
        extends JpaRepository<AvailabilitySlot, Long> {

    // Get only free slots
    List<AvailabilitySlot> findByBookedFalse();
    List<AvailabilitySlot> findByIdGreaterThanAndBookedFalseOrderByIdAsc(
            Long cursor, Pageable pageable);

}
