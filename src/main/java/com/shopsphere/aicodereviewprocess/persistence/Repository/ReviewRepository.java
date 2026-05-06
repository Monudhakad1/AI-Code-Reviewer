package com.shopsphere.aicodereviewprocess.persistence.Repository;

import com.shopsphere.aicodereviewprocess.persistence.Entity.ReviewEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewRepository extends JpaRepository<ReviewEntity, Long> {

}
