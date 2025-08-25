package com.saloon.review.controller;

import com.saloon.review.model.Review;
import com.saloon.review.payload.dto.request.ApiResponse;
import com.saloon.review.payload.dto.request.ReviewRequest;
import com.saloon.review.payload.dto.request.SaloonDTO;
import com.saloon.review.payload.dto.request.UserDTO;
import com.saloon.review.service.ReviewService;
import com.saloon.review.service.clients.SaloonFeignClient;
import com.saloon.review.service.clients.UserfeignClient;
import jakarta.ws.rs.Path;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;
    private final UserfeignClient userfeignClient;
    private final SaloonFeignClient saloonFeignClient;


    public ReviewController(ReviewService reviewService, UserfeignClient userfeignClient, SaloonFeignClient saloonFeignClient) {
        this.reviewService = reviewService;
        this.userfeignClient = userfeignClient;
        this.saloonFeignClient = saloonFeignClient;
    }

    @PostMapping("/saloon/{saloonId}")
    public ResponseEntity<Review> addReview(@RequestBody ReviewRequest request,
                                            @RequestHeader("Authorization") String jwt,
                                            @PathVariable Long saloonId) throws Exception {
        UserDTO user = userfeignClient.getUserProfile(jwt).getBody();
        SaloonDTO saloonDTO = saloonFeignClient.getSaloonDetailsById(saloonId).getBody();
        Review review = reviewService.createReview(request, user, saloonDTO);
        return ResponseEntity.ok(review);
    }

    @GetMapping("/saloon/{saloonId}")
    public ResponseEntity<List<Review>> reviewList(
                                                   @RequestHeader("Authorization") String jwt,
                                                   @PathVariable Long saloonId) throws Exception {
        SaloonDTO saloonDTO = saloonFeignClient.getSaloonDetailsById(saloonId).getBody();
        List<Review> review = reviewService.getReviewsBySaloonId(saloonDTO.getId());


        return ResponseEntity.ok(review);
    }

    @PutMapping("/{reviewId}")
    public ResponseEntity<Review> UpdateReview(@RequestBody ReviewRequest request,
                                               @RequestHeader("Authorization") String jwt,
                                               @PathVariable Long reviewId) throws Exception {

        UserDTO user = userfeignClient.getUserProfile(jwt).getBody();
        Review review = reviewService.updateReview(request, reviewId, user.getUserId());


        return ResponseEntity.ok(review);
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<ApiResponse> DeleteReview(@RequestHeader("Authorization") String jwt
            , @PathVariable Long reviewId) throws Exception {
        UserDTO user = userfeignClient.getUserProfile(jwt).getBody();
        reviewService.DeleteReview(reviewId, user.getUserId());
        ApiResponse response = new ApiResponse();
        response.setMessage("Review deleted successfully");

        return ResponseEntity.ok(response);
    }
}
