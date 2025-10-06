package com.otu.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.otu.model.Booking;
import com.otu.model.Customer;
import com.otu.model.Room;
import com.otu.service.BookingService;
import com.otu.service.CustomerService;
import com.otu.service.RoomService;

@Controller
public class BookingController {
	
	private final BookingService bookingService;
	private final CustomerService customerService;
	private final RoomService roomService;

    @Autowired
    public BookingController(BookingService bookingService, CustomerService customerService,RoomService roomService) {
        this.bookingService = bookingService;
        this.customerService = customerService;
        this.roomService = roomService;

    }
    
    @GetMapping(value = "/bookings")
    public String toBookingPage() {
    	return"bookings";
    }

    @PostMapping(value = "/processAddBooking")
    public String processAddBooking(
            @RequestParam("customerName") String customerName,
            @RequestParam("roomNumber") int roomNumber,
            @RequestParam("startDate") String startDateStr,
            @RequestParam("endDate") String endDateStr) {
        
        // Convert dates to LocalDate
        LocalDate startDate = LocalDate.parse(startDateStr, DateTimeFormatter.ISO_DATE);
        LocalDate endDate = LocalDate.parse(endDateStr, DateTimeFormatter.ISO_DATE);
        
        Customer customer = customerService.findCustomer(customerName);
        
        Room room = roomService.findRoom(roomNumber);
        
        if(customer != null && room !=null) {
        	System.out.println("Customer Name: " + customerName);
            System.out.println("Room Number: " + roomNumber);
            System.out.println("Start Date: " + startDate);
            System.out.println("End Date: " + endDate);
            
            Booking booking = bookingService.addBooking(customer,room,startDate,endDate);
            System.out.print(booking);
            
        }
        
        
        return "redirect:/bookings";
    }
    
    @GetMapping(value = "/viewbooking")
    public String showBookings(Model model) {
    	List<Booking> bookings = bookingService.getAllBookings(); // Assuming you have a service for managing bookings
        model.addAttribute("bookings", bookings);

    	
    	
    	return "booking-list";
    }

}
