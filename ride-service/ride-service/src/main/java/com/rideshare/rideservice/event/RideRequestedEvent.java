package com.rideshare.rideservice.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Event published to Kafka when a ride is requested
 * Matching service consumes this event
 * TOPIC: ride.requested
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RideRequestedEvent {
    private String rideId;
    private String riderId;

    //PICKUP
    private double pickupLatitude;
    private double pickupLongitude;
    private String pickupAddress;

    //DROP
    private double dropLatitude;
    private double dropLongitude;
    private String dropAddress;
}
