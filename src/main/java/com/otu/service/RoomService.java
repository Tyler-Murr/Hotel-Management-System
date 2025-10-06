package com.otu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.otu.model.Room;
import com.otu.repository.RoomRepository;

@Service
public class RoomService {
	
	private final RoomRepository roomRepository;

    @Autowired
    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public Room save(Room room) {
        // Check if a room with the same room number already exists
        Room existingRoom = roomRepository.findByRoomNumber(room.getRoomNumber());
        if (existingRoom != null  ) {
            // Handle duplicate room number scenario, you may throw an exception, log an error, or handle it based on your application logic
            // For now, let's just return null to indicate failure
            return null;
        }
        return roomRepository.save(room);
    }

	public List<Room> getAllRooms() {
		// TODO Auto-generated method stub
		
		return roomRepository.findAll();
	}

	public Room findRoom(int roomNumber) {
		// TODO Auto-generated method stub
		return roomRepository.findByRoomNumber(roomNumber);
	}

}
