package com.beautystore.domain.port;

import com.beautystore.domain.model.Review;

import java.util.List;

public interface ReviewsProviderPort {
    List<Review> fetchReviews(String placeId);
}
