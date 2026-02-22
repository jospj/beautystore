package com.beautystore.infrastructure.reviews;

import com.beautystore.domain.model.Review;
import com.beautystore.domain.port.ReviewsProviderPort;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConditionalOnProperty(name = "providers.reviews", havingValue = "google", matchIfMissing = true)
public class GoogleReviewsProvider implements ReviewsProviderPort {

    @Override
    public List<Review> fetchReviews(String placeId) {
        return List.of(new Review("Google User", 5, "Great service"));
    }
}
