package com.company.interviewscheduler.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Interviewer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Max interviews allowed per week
    private int maxInterviewsPerWeek;
}
