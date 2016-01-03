package com.zobayer.stock.core.repositories.activities;

import com.zobayer.stock.core.entities.activities.ActivityCompany;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

/**
 * @author zobayer
 * @version 1.0
 * @since 1/3/16
 */
@Repository
public interface ActivityCompanyRepository extends PagingAndSortingRepository<ActivityCompany, Long> {
}
