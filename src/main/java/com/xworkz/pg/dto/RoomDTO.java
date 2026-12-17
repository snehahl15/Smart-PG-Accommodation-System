package com.xworkz.pg.dto;

import lombok.Data;
import lombok.Setter;

@Setter
@Data

public class RoomDTO {
    private int roomId;
    private String roomNumber;
    private String sharingType;
    private double rent;
    private int isAvailable;
}
