package com.saloon.review.service;

import com.saloon.review.model.Review;
import com.saloon.review.payload.dto.request.ReviewRequest;
import com.saloon.review.payload.dto.request.SaloonDTO;
import com.saloon.review.payload.dto.request.UserDTO;

import javax.naming.AuthenticationException;
import java.util.List;

public interface ReviewService {

    Review createReview(ReviewRequest review, UserDTO userDTO, SaloonDTO saloonDTO);
    List<Review> getReviewsBySaloonId(Long saloonId);
    Review updateReview(ReviewRequest request, Long reviewId,Long UserId);
    void DeleteReview(Long reviewId,Long userId) throws AuthenticationException;


}
