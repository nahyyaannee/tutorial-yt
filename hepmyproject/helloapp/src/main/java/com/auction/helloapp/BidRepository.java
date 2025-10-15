package com.auction.helloapp;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BidRepository extends JpaRepository<Bid, Long> {
    List<Bid> findByProductId(Long productId);
    Bid findTopByProductIdOrderByAmountDesc(Long productId);
}
