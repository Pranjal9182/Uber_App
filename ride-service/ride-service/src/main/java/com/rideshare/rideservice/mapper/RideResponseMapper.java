package com.rideshare.rideservice.mapper;

import com.rideshare.rideservice.dto.RideResponse;
import com.rideshare.rideservice.model.Ride;

public class RideResponseMapper {
    private RideResponseMapper(){}
    public static RideResponse MapToResponse(Ride ride){
        return RideResponse.builder()
                .id((ride.getId()))
                .riderId(ride.getRiderId())
                .driverId(ride.getDriverId())
                .pickupLatitude(ride.getPickupLatitude())
                .pickupLongitude(ride.getPickupLongitude())
                .pickupAddress(ride.getPickupAddress())
                .dropLatitude(ride.getDropLatitude())
                .dropLongitude(ride.getDropLongitude())
                .dropAddress(ride.getDropAddress())
                .status(ride.getStatus())
                .estimatedFare(ride.getEstimatedFare())
                .actualFare(ride.getActualFare())
                .createdAt(ride.getCreatedAt())
                .updatedAt(ride.getUpdatedAt())
                .startedAt(ride.getStartedAt())
                .completedAt(ride.getCompletedAt())

        .build();

    }
}
