
package com.xworkz.pg.controller;

import com.xworkz.pg.dto.RoomDTO;
import com.xworkz.pg.service.RoomServiceImpl;

import java.util.List;

public class RoomController {

    RoomServiceImpl roomService = new RoomServiceImpl();

    public String saveRoom(RoomDTO roomDTO) {

        System.out.println("Controller layer");

        String result = roomService.saveRoom(roomDTO);

        return result;
    }

    public List<RoomDTO> getAllRooms() {

        System.out.println("Controller layer");

        List<RoomDTO> roomList = roomService.getAllRooms();

        return roomList;
    }

    public RoomDTO getRoomById(int roomId) {

        System.out.println("Controller layer");

        return roomService.getRoomById(roomId);
    }

    public String updateRoom(RoomDTO roomDTO) {

        System.out.println("Controller layer");

        return roomService.updateRoom(roomDTO);
    }

    public String deleteRoom(int roomId) {

        System.out.println("Controller layer");

        return roomService.deleteRoom(roomId);
    }

    public int checkRoomAvailability(int roomId) {

        System.out.println("Controller layer");

        return roomService.checkRoomAvailability(roomId);
    }
}
