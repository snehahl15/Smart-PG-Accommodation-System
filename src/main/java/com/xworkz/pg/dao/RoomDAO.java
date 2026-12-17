package com.xworkz.pg.dao;

import com.xworkz.pg.dto.RoomDTO;

import java.util.List;

public interface RoomDAO {

    public int saveRoom(RoomDTO roomDTO);

    List<RoomDTO> getAllRooms();
    RoomDTO getRoomById(int roomId);

    int updateRoom(RoomDTO roomDTO);

    int deleteRoom(int roomId);
    int checkRoomNumber(String roomNumber);

    int checkRoomAvailability(int roomId);
}
