package com.rideshare.matching_service.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Event consume from kafka topic: ride.requested
 * Published by Ride Service when a rider requests a ride
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RideRequestedEvent {
    private String riderId;
    private String rideId;
    private double pickupLatitude;
    private double pickupLongitude;
    private double pickupAddress;
    private double dropLatitude;
    private double dropLongitude;
    private String dropAddress;

}
