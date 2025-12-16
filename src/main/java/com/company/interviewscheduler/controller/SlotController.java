package com.company.interviewscheduler.controller;

import com.company.interviewscheduler.entity.AvailabilitySlot;
import com.company.interviewscheduler.entity.Booking;
import com.company.interviewscheduler.service.SlotService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/slots")
public class SlotController {

    private final SlotService slotService;

    public SlotController(SlotService slotService) {
        this.slotService = slotService;
    }

    // Generate slots
    @PostMapping("/generate")
    public String generateSlots() {
        slotService.generateSlots();
        return "Slots generated for next 2 weeks";
    }

    // Get available slots
    @GetMapping
    public List<AvailabilitySlot> getAvailableSlots() {
        return slotService.getAvailableSlots();
    }

    // Book a slot
    @PostMapping("/book/{slotId}")
    public Booking bookSlot(
            @PathVariable Long slotId,
            @RequestParam String candidateName) {

        return slotService.bookSlot(slotId, candidateName);
    }
    @PutMapping("/update")
    public Booking updateSlot(
            @RequestParam Long bookingId,
            @RequestParam Long newSlotId) {

        return slotService.updateSlot(bookingId, newSlotId);
    }
    @GetMapping("/cursor")
    public List<AvailabilitySlot> getSlotsByCursor(
            @RequestParam(defaultValue = "0") Long cursor,
            @RequestParam(defaultValue = "10") int limit) {

        return slotService.getSlotsByCursor(cursor, limit);
    }

}
