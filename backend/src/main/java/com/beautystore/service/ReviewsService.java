package com.beautystore.service;

import com.beautystore.domain.model.Review;
import com.beautystore.domain.port.ReviewsProviderPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewsService {

    private final ReviewsProviderPort reviewsProvider;

    public ReviewsService(ReviewsProviderPort reviewsProvider) {
        this.reviewsProvider = reviewsProvider;
    }

    public List<Review> fetch(String placeId) {
        return reviewsProvider.fetchReviews(placeId);
    }
}
