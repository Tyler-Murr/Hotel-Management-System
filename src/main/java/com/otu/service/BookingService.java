package com.otu.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.otu.model.Booking;
import com.otu.model.Customer;
import com.otu.model.Room;
import com.otu.repository.BookingRepository;

@Service
public class BookingService {
	
	private final BookingRepository bookingRepository;

    @Autowired
    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

	public  Booking addBooking(Customer customer, Room room, LocalDate startDate, LocalDate endDate) {
		
		Booking booking = new Booking(customer,room,startDate,endDate);
		
		return bookingRepository.save(booking);
	}

	public List<Booking> getAllBookings() {
		
		
		
		return bookingRepository.findAll();
	}

	
}
