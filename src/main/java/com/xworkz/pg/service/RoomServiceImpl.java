
package com.xworkz.pg.service;

import com.xworkz.pg.dao.RoomDAO;
import com.xworkz.pg.dao.RoomDAOImpl;
import com.xworkz.pg.dto.RoomDTO;

import java.util.List;

public class RoomServiceImpl  implements  RoomService{

    RoomDAO roomDAO = new RoomDAOImpl();

    public String saveRoom(RoomDTO roomDTO) {


        System.out.println("Service layer");

        if (roomDTO == null) {
            return "Room details cannot be null";
        }

        if (roomDTO.getRoomNumber() == null || roomDTO.getRoomNumber().isEmpty()) {
            return "Room number is required";
        }

        if (roomDTO.getRent() <= 0) {
            return "Invalid room rent";
        }



        int result = roomDAO.checkRoomNumber(roomDTO.getRoomNumber());

        System.out.println("Duplicate check result: " + result);
        System.out.println("Room number: " + roomDTO.getRoomNumber());

        if (result == 1) {
            return "Data already exists in the DB";
        }

        int save = roomDAO.saveRoom(roomDTO);

        if (save == 1) {
            return "Data has been saved successfully";
        }

        return "Data has not been saved";
    }

    public List<RoomDTO> getAllRooms() {

        System.out.println("Service layer");

        List<RoomDTO> roomList = roomDAO.getAllRooms();

        if (roomList.isEmpty()) {
            System.out.println("No rooms found");
            return roomList;
        }

        return roomList;
    }

    @Override
    public RoomDTO getRoomById(int roomId) {

        System.out.println("Service layer");

        if (roomId <= 0) {
            System.out.println("Invalid room ID");
            return null;
        }

        RoomDTO roomDTO = roomDAO.getRoomById(roomId);

        if (roomDTO == null) {
            System.out.println("Room not found");
            return null;
        }

        return roomDTO;
    }

    @Override
    public String updateRoom(RoomDTO roomDTO) {

        System.out.println("Service layer");

        if (roomDTO == null) {
            return "Room details cannot be null";
        }

        if (roomDTO.getRoomId() <= 0) {
            return "Invalid room ID";
        }

        if (roomDTO.getRoomNumber() == null || roomDTO.getRoomNumber().isEmpty()) {
            return "Room number is required";
        }

        if (roomDTO.getSharingType() == null || roomDTO.getSharingType().isEmpty()) {
            return "Sharing type is required";
        }

        if (roomDTO.getRent() <= 0) {
            return "Invalid room rent";
        }

        if (roomDTO.getIsAvailable() != 0 && roomDTO.getIsAvailable() != 1) {
            return "Invalid availability status";
        }

        int result = roomDAO.updateRoom(roomDTO);

        if (result > 0) {
            return "Room updated successfully";
        } else {
            return "Room not updated";
        }
    }

    @Override
    public String deleteRoom(int roomId) {

        System.out.println("Service layer");

        if (roomId <= 0) {
            return "Invalid room ID";
        }

        int result = roomDAO.deleteRoom(roomId);

        if (result > 0) {
            return "Room deleted successfully";
        } else {
            return "Room not found or already unavailable";
        }
    }

    @Override
    public int checkRoomAvailability(int roomId) {

        System.out.println("Service layer");

        if (roomId <= 0) {
            System.out.println("Invalid room ID");
            return 0;
        }

        int result = roomDAO.checkRoomAvailability(roomId);

        if (result == 1) {
            System.out.println("Room is available");
            return 1;
        } else {
            System.out.println("Room is unavailable or does not exist");
            return 0;
        }
    }
}
