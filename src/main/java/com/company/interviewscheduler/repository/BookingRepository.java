package com.company.interviewscheduler.repository;

import com.company.interviewscheduler.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository
        extends JpaRepository<Booking, Long> {
}
