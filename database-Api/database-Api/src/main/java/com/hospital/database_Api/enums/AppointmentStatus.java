package com.hospital.database_Api.enums;

public enum AppointmentStatus {
    PENDING,          // requested
    CONFIRMED,        // approved by doctor/system
    RESCHEDULED,      // time/date changed
    CANCELLED,        // cancelled by patient/doctor

    CHECKED_IN,       // patient arrived
    IN_PROGRESS,      // consultation ongoing
    COMPLETED,        // consultation done

    NO_SHOW           // patient absent
}
