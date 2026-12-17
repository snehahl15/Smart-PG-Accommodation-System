
package com.xworkz.pg.runner;

import com.xworkz.pg.controller.RoomController;
import com.xworkz.pg.dto.RoomDTO;

import java.util.List;

public class RoomRunner {

    public static void main(String[] args) {

        RoomDTO roomDTO = new RoomDTO();

        RoomController roomController = new RoomController();

     /*  roomDTO.setRoomNumber("A221");
        roomDTO.setSharingType("FOUR");
        roomDTO.setRent(8000);
        roomDTO.setIsAvailable(1);

        RoomController roomController = new RoomController();

        String result = roomController.saveRoom(roomDTO);

        System.out.println(result);*/

       /* System.out.println("========== GET ALL ROOMS ==========");

        List<RoomDTO> roomList = roomController.getAllRooms();

        for (RoomDTO room : roomList) {
            System.out.println(room);
        }*/

       /* System.out.println("========== GET ROOM BY ID ==========");

        RoomDTO roomDTO1 = roomController.getRoomById(2);


        System.out.println(roomDTO1);*/



     /*   System.out.println("========== UPDATE ROOM ==========");

        RoomDTO updateDTO = new RoomDTO();

        updateDTO.setRoomId(1);
        updateDTO.setRoomNumber("A101");
        updateDTO.setSharingType("DOUBLE");
        updateDTO.setRent(9000);
        updateDTO.setIsAvailable(1);

        String updateResult = roomController.updateRoom(updateDTO);

        System.out.println(updateResult);*/

      /*  System.out.println("========== DELETE ROOM ==========");

        String deleteResult = roomController.deleteRoom(1);

        System.out.println(deleteResult);*/



        System.out.println("========== CHECK ROOM AVAILABILITY ==========");

      //  System.out.println("Test 1: Available Room");
        System.out.println(roomController.checkRoomAvailability(2));

     //   System.out.println("Test 2: Unavailable Room");
        System.out.println(roomController.checkRoomAvailability(1));

      //  System.out.println("Test 3: Room Not Found");
        System.out.println(roomController.checkRoomAvailability(99));

       // System.out.println("Test 4: Invalid Room ID");
        System.out.println(roomController.checkRoomAvailability(-1));
    }
}
