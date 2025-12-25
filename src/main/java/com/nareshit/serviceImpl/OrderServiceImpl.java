package com.nareshit.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nareshit.entity.BookModule;
import com.nareshit.entity.Customer;
import com.nareshit.entity.Orders;
import com.nareshit.model.OrderDTO;
import com.nareshit.repo.BookModuleRepo;
import com.nareshit.repo.CustomerRepo;
import com.nareshit.repo.OrderModuleRepo;
import com.nareshit.service.OrderModuleService;

@Service
public class OrderServiceImpl implements OrderModuleService {

    @Autowired private OrderModuleRepo orderModuleRepo;
    @Autowired private CustomerRepo customerRepo;
    @Autowired private BookModuleRepo bookModuleRepo;

    @Override
    @Transactional
    public String saveOrder(OrderDTO orderDto) {
    	
//    	System.out.println(orderDto.getCustomerId()+" "+orderDto.getTitle());

        if (orderDto == null) return "Invalid request";
        if (orderDto.getCustomerId() == null) return "customerId is required";
        
        if (orderDto.getTitle() == null || orderDto.getTitle().isEmpty()) {
            return "No book is selected , please select at least one to move forword";
        }

        Long customerId = orderDto.getCustomerId();
        List<String> books = orderDto.getTitle();

        boolean isPrimeUser = checkPrimeUser(customerId);

        if (!isPrimeUser) {
            if (books.size() > 1) {
                return "Non prime user can select only one book at a time";
            }
            
            List<Orders> anyLastWeekOrder =
                orderModuleRepo.findAnyLastWeekOrder(customerId, LocalDateTime.now().minusDays(7));

            if (!anyLastWeekOrder.isEmpty()) {
                return "Non prime user can only order one book a week ";
            }
        }

        for (String title : books) {
            BookModule book = bookModuleRepo.findByTitle(title); 
            if (book == null) { 
                return "Book with this title not found ";
            }

            Orders order = new Orders();
            order.setBookId(book.getId());
            order.setCustId(customerId);
            order.setStatus(false);

            orderModuleRepo.save(order);
        }

        return "success";
    }

    private boolean checkPrimeUser(Long customerId) {
        if (customerId == null) return false;
        return customerRepo.findById(customerId)
                .map(Customer::getPrime)
                .orElse(false);
    }
}
