package com.company.interviewscheduler;

import com.company.interviewscheduler.entity.AvailabilitySlot;
import com.company.interviewscheduler.entity.Booking;
import com.company.interviewscheduler.exception.SlotAlreadyBookedException;
import com.company.interviewscheduler.repository.AvailabilitySlotRepository;
import com.company.interviewscheduler.service.SlotService;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class SlotServiceTest {

    @Autowired
    private SlotService slotService;

    @Autowired
    private AvailabilitySlotRepository slotRepository;

    private Long testSlotId;

    @BeforeEach
    void setup() {
        // Generate slots
        slotService.generateSlots();

        // Fetch a REAL slot ID from DB
        List<AvailabilitySlot> slots = slotRepository.findAll();
        testSlotId = slots.get(0).getId();
    }

    @Test
    void shouldBookSlotSuccessfully() {
        Booking booking = slotService.bookSlot(testSlotId, "TestUser");

        assertNotNull(booking.getId());
        assertTrue(booking.getSlot().isBooked());
    }

    @Test
    void shouldFailWhenSlotAlreadyBooked() {
        slotService.bookSlot(testSlotId, "User1");

        assertThrows(
                SlotAlreadyBookedException.class,
                () -> slotService.bookSlot(testSlotId, "User2")
        );
    }
}
