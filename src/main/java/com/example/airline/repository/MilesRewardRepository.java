package com.example.airline.repository;

import com.example.airline.model.MilesReward;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MilesRewardRepository extends JpaRepository<MilesReward, Long> {
}
