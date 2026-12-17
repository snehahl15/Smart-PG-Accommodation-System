package com.xworkz.pg.service;

import com.xworkz.pg.dto.RoomDTO;

import java.util.List;

public interface RoomService {

    String saveRoom(RoomDTO roomDTO);

    List<RoomDTO> getAllRooms();
    RoomDTO getRoomById(int roomId);

    String updateRoom(RoomDTO roomDTO);

    String deleteRoom(int roomId);

    int checkRoomAvailability(int roomId);
}
