package com.ReviewAgent.aicodereviewprocess.Repository;

import com.ReviewAgent.aicodereviewprocess.domain.Entity.ReviewEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewRepository extends JpaRepository<ReviewEntity, Long> {

}
