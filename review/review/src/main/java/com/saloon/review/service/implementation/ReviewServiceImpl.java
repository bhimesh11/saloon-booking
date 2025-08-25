package com.saloon.review.service.implementation;

import com.saloon.review.model.Review;
import com.saloon.review.payload.dto.request.ReviewRequest;
import com.saloon.review.payload.dto.request.SaloonDTO;
import com.saloon.review.payload.dto.request.UserDTO;
import com.saloon.review.repository.ReviewRepository;
import com.saloon.review.service.ReviewService;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import javax.naming.AuthenticationException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    @Override
    public Review createReview(ReviewRequest review, UserDTO userDTO, SaloonDTO saloonDTO) {
        Review re = new Review();
        re.setReviewText(review.getReviewText());
        re.setRating(review.getReviewRating());
        re.setUserId(userDTO.getUserId());
        re.setSaloonId(saloonDTO.getId());
        re.setCreated_date(LocalDateTime.now());

        return reviewRepository.save(re);


    }

    @Override
    public List<Review> getReviewsBySaloonId(Long saloonId) {
        return reviewRepository.findBySaloonId(saloonId);
    }


    @Override
    public Review updateReview(ReviewRequest request, Long reviewId, Long UserId) {

        Review review = reviewRepository.findById(reviewId).orElseThrow(() -> new RuntimeException("Review Not Exists"));
        if (!review.getUserId().equals(UserId)) {
            throw new RuntimeException("User Id Not Matched for the review posted");
        }
        if (!review.getReviewText().equals(request.getReviewText()) || review.getRating() != request.getReviewRating()) {
            review.setRating(request.getReviewRating());
            review.setReviewText(request.getReviewText());

        }
        return reviewRepository.save(review);
    }

    @Override
    public void DeleteReview(Long reviewId,Long userId) throws AuthenticationException {
        Review review = reviewRepository.findById(reviewId).orElseThrow(() -> new RuntimeException("Review Not Exists"));
        if(!review.getUserId().equals(userId)) {
            throw new AuthenticationException("You do not have permission to delete this review");

        }
        reviewRepository.delete(review);
    }
}
