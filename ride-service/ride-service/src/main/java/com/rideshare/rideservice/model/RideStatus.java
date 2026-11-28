package com.rideshare.rideservice.model;

/**
 * FLOW:
 * REQUESTED -> MATCHING -> ACCEPTED -> DRIVER_ARRIVED
 *           -> RIDE_STARTED -> COMPLETED
 *           -> CANCELLED (can happen at multiple stages)
 */
public enum RideStatus {
    REQUESTED,
    MATCHING,
    ACCEPTED,
    DRIVER_ARRIVED,
    RIDE_STARTED,
    COMPLETED,
    CANCELLED
}
