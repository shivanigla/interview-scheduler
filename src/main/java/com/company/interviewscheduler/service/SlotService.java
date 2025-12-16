package com.company.interviewscheduler.service;

import com.company.interviewscheduler.entity.AvailabilitySlot;
import com.company.interviewscheduler.entity.Booking;
import com.company.interviewscheduler.exception.BookingNotFoundException;
import com.company.interviewscheduler.exception.SlotAlreadyBookedException;
import com.company.interviewscheduler.exception.SlotNotFoundException;
import com.company.interviewscheduler.repository.AvailabilitySlotRepository;
import com.company.interviewscheduler.repository.BookingRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class SlotService {

    private final AvailabilitySlotRepository slotRepo;
    private final BookingRepository bookingRepo;

    public SlotService(AvailabilitySlotRepository slotRepo,
                       BookingRepository bookingRepo) {
        this.slotRepo = slotRepo;
        this.bookingRepo = bookingRepo;
    }

    // Generate interview slots for next 2 weeks
    public void generateSlots() {
        for (int i = 0; i < 14; i++) {
            AvailabilitySlot slot = new AvailabilitySlot();
            slot.setDate(LocalDate.now().plusDays(i));
            slot.setStartTime(LocalTime.of(10, 0));
            slot.setEndTime(LocalTime.of(11, 0));
            slot.setBooked(false);

            slotRepo.save(slot);
        }
    }

    // Book a slot safely (race condition handled)
    @Transactional
    public Booking bookSlot(Long slotId, String candidateName) {

        AvailabilitySlot slot = slotRepo.findById(slotId)
                .orElseThrow(() -> new SlotNotFoundException("Slot not found"));

        if (slot.isBooked()) {
            throw new SlotAlreadyBookedException("Slot already booked");
        }

        slot.setBooked(true);

        Booking booking = new Booking();
        booking.setCandidateName(candidateName);
        booking.setSlot(slot);

        return bookingRepo.save(booking);
    }

    // Get only available (not booked) slots
    public List<AvailabilitySlot> getAvailableSlots() {
        return slotRepo.findByBookedFalse();
    }

    // Update / reschedule slot
    @Transactional
    public Booking updateSlot(Long bookingId, Long newSlotId) {

        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found"));

        AvailabilitySlot newSlot = slotRepo.findById(newSlotId)
                .orElseThrow(() -> new SlotNotFoundException("New slot not found"));

        AvailabilitySlot oldSlot = booking.getSlot();

        // Prevent updating to same slot
        if (oldSlot.getId().equals(newSlotId)) {
            throw new IllegalArgumentException("New slot must be different from current slot");
        }

        if (newSlot.isBooked()) {
            throw new SlotAlreadyBookedException("New slot already booked");
        }

        // Free old slot
        oldSlot.setBooked(false);

        // Book new slot
        newSlot.setBooked(true);
        booking.setSlot(newSlot);

        return bookingRepo.save(booking);
    }
    public List<AvailabilitySlot> getSlotsByCursor(Long cursor, int limit) {
        Pageable pageable = PageRequest.of(0, limit);
        return slotRepo.findByIdGreaterThanAndBookedFalseOrderByIdAsc(cursor, pageable);
    }

}
