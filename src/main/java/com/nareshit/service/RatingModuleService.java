package com.nareshit.service;

import java.util.List;
import java.util.Optional;

import com.nareshit.entity.RatingModule;
import com.nareshit.model.RatingDTO;

public interface RatingModuleService {

	RatingModule giveRating(RatingDTO ratingDTO);

	List<RatingModule> getAllReviews();

	Optional<RatingModule> getById(Long id);

	String deleteById(Long id);

	
}
