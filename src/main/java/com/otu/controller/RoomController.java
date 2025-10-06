package com.otu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.otu.model.Customer;
import com.otu.model.Room;
import com.otu.service.RoomService;

@Controller
public class RoomController {
	
	private final RoomService roomService;

    @Autowired
    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }
    
    @GetMapping(value = "/rooms")
    public String toRoomPage(Model model) {
    	model.addAttribute("room", new Room());
    	return"rooms";
    }
    
    @PostMapping(value = "/processAddRoom")
    public String processAddCustomer(@ModelAttribute("room") Room room, Model model) {
    	
    	Room savedRoom = roomService.save(room);
    	
    	if(savedRoom != null) {
    		System.out.println("Saved room: " + savedRoom);
    	}
        
        
        return "redirect:/rooms";
    }
    
    @GetMapping("/viewroom")
    public String getAllRooms(Model model) {
        List<Room> rooms = roomService.getAllRooms();
        for (Room room: rooms) {
        	System.out.println("Saved room: " + room);
        }
        model.addAttribute("rooms", rooms);
        return "room-list";
        
    }
    
    

}
