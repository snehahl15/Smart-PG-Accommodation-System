package com.xworkz.pg.dao;

import com.xworkz.pg.dto.RoomDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomDAOImpl implements RoomDAO {
    String url = "jdbc:mysql://localhost:3306/pg_db";
    String userName = "root";
    String password = "Sneha@15";


    public int saveRoom(RoomDTO roomDTO) {

        int result = 0;



            String sql = "INSERT INTO room(room_number, sharing_type, rent, is_available) VALUES(?,?,?,?)";

            try (Connection connection = getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                preparedStatement.setString(1, roomDTO.getRoomNumber());
                preparedStatement.setString(2, roomDTO.getSharingType());
                preparedStatement.setDouble(3, roomDTO.getRent());
                preparedStatement.setInt(4, roomDTO.getIsAvailable());

                result = preparedStatement.executeUpdate();
                return  result;
            }catch (SQLException e){
                System.out.println("Database Error:"+e.getMessage());
                return result;
            }


    }


    @Override
    public List<RoomDTO> getAllRooms() {

        List<RoomDTO> roomList = new ArrayList<>();

        System.out.println("DAO layer");



            String sql  = "SELECT * FROM room WHERE is_available = 1";;

            try (Connection connection = getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(sql);
                 ResultSet resultSet = preparedStatement.executeQuery()) {

                while (resultSet.next()) {

                    RoomDTO roomDTO = new RoomDTO();

                    roomDTO.setRoomId(resultSet.getInt("room_id"));
                    roomDTO.setRoomNumber(resultSet.getString("room_number"));
                    roomDTO.setSharingType(resultSet.getString("sharing_type"));
                    roomDTO.setRent(resultSet.getDouble("rent"));
                    roomDTO.setIsAvailable(resultSet.getInt("is_available"));

                    roomList.add(roomDTO);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }

        return roomList;
    }

    @Override
    public RoomDTO getRoomById(int roomId) {

        RoomDTO roomDTO = null;

        System.out.println("DAO layer");



            String sql = "SELECT * FROM room WHERE room_id = ?";

            try (Connection connection = getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                preparedStatement.setInt(1, roomId);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {

                    if (resultSet.next()) {

                        roomDTO = new RoomDTO();

                        roomDTO.setRoomId(resultSet.getInt("room_id"));
                        roomDTO.setRoomNumber(resultSet.getString("room_number"));
                        roomDTO.setSharingType(resultSet.getString("sharing_type"));
                        roomDTO.setRent(resultSet.getDouble("rent"));
                        roomDTO.setIsAvailable(resultSet.getInt("is_available"));
                    }
                }
            }
            catch ( SQLException e) {
            e.printStackTrace();
        }

        return roomDTO;
    }

    @Override
    public int updateRoom(RoomDTO roomDTO) {

        int result = 0;

        System.out.println("DAO layer");



            String sql = "UPDATE room SET room_number = ?, sharing_type = ?, rent = ?, is_available = ? WHERE room_id = ?";

            try (Connection connection = getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                preparedStatement.setString(1, roomDTO.getRoomNumber());
                preparedStatement.setString(2, roomDTO.getSharingType());
                preparedStatement.setDouble(3, roomDTO.getRent());
                preparedStatement.setInt(4, roomDTO.getIsAvailable());
                preparedStatement.setInt(5, roomDTO.getRoomId());

                result = preparedStatement.executeUpdate();

                System.out.println("Rows affected: " + result);
            }

        catch ( SQLException e) {
            e.printStackTrace();
        }

        return result;
    }


    @Override
    public int deleteRoom(int roomId) {

        int result = 0;

        System.out.println("DAO layer");



            String sql = "UPDATE room SET is_available = 0 WHERE room_id = ?";

            try (Connection connection = getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                preparedStatement.setInt(1, roomId);

                result = preparedStatement.executeUpdate();

                System.out.println("Rows affected: " + result);
            }

         catch ( SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

   /* public int getRentAndShareTypeById(){

    }*/



    @Override
    public int checkRoomNumber(String roomNumber) {

        System.out.println("DAO layer");

        int result = 0;

        String sql = "SELECT * FROM room WHERE room_number = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, roomNumber);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {

                if (resultSet.next()) {
                    result = 1;
                }
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }

        return result;
    }

    @Override
    public int checkRoomAvailability(int roomId) {

        System.out.println("DAO Layer");
        int result = 0;

        String sql = "select exists(select 1 from room where room_id = ?  AND is_available = 1)as is_available";

        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){


           preparedStatement.setInt(1,roomId);

           try(ResultSet resultSet = preparedStatement.executeQuery()) {
               if (resultSet.next()){
                   result = resultSet.getInt("is_available");

               }

           }

            }catch (SQLException e ){
            System.out.println("Database Error:"+e.getMessage());
        }

        return result;
    }


    public Connection getConnection() throws SQLException {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

        }catch (ClassNotFoundException e){
            System.out.println("Database Error:"+e.getMessage());
        }

        return DriverManager.getConnection(url, userName, password);
    }
}
