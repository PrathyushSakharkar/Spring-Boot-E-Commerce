package com.nareshit.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nareshit.entity.BookModule;
import com.nareshit.entity.Customer;
import com.nareshit.entity.RatingModule;
import com.nareshit.exception.BookIdNotFoundException;
import com.nareshit.exception.CustomerIdNotFoundException;
import com.nareshit.model.RatingDTO;
import com.nareshit.repo.BookModuleRepo;
import com.nareshit.repo.CustomerRepo;
import com.nareshit.repo.RatingModuleRepo;
import com.nareshit.service.RatingModuleService;

@Service
public class RatingServiceImpl implements RatingModuleService {

	@Autowired CustomerRepo  customerRepo;
	
	@Autowired BookModuleRepo bookModuleRepo;
	
	@Autowired RatingModuleRepo ratingModuleRepo;
	
	@Override
	public RatingModule giveRating(RatingDTO ratingDTO) {
		
		Customer byCustId = customerRepo.findById(ratingDTO.getCustomerId()).orElseThrow(()-> new CustomerIdNotFoundException("Customer of this is id is unvailable"));
		
		BookModule byBookId = bookModuleRepo.findById(ratingDTO.getBookId()) .orElseThrow(()-> new BookIdNotFoundException("Book with id not found"));
		
		RatingModule rrr = new RatingModule();
		rrr.setCustomer(byCustId);
		rrr.setBookModule(byBookId);
		rrr.setRate(ratingDTO.getRate());
		rrr.setReviewTxt(ratingDTO.getReviewTxt());
		
		ratingModuleRepo.save(rrr);
		
		return rrr;
	}


	@Override
	public List<RatingModule> getAllReviews() {
		
		List<RatingModule> list = ratingModuleRepo.findAll();
		
		return list;
	}


	@Override
	public Optional<RatingModule> getById(Long id) {
		Optional<RatingModule> byId = ratingModuleRepo.findById(id);
		return byId;
	}


	@Override
	public String deleteById(Long id) {
		ratingModuleRepo.deleteById(id);
		return "true";
	}

}
