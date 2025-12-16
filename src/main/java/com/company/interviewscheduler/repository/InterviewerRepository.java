package com.company.interviewscheduler.repository;

import com.company.interviewscheduler.entity.Interviewer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InterviewerRepository
        extends JpaRepository<Interviewer, Long> {
}
