package com.example.repository;

import com.example.user.UserRecord;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

public interface ManageRepository extends JpaRepository<UserRecord,String> {
    
    List<UserRecord> findByTenureIsNotNullAndChurnIsNotNullAndTenureGreaterThanOrderByTenureAsc(Integer tenure, Pageable pageable);

    List<UserRecord> findByChurnIsNullAndTenureLessThanEqual(Integer tenure);

    List<UserRecord> findByChurnAndTenureLessThanEqual(Integer churn,Integer tenure);

}
