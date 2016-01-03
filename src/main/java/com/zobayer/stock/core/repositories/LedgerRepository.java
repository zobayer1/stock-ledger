package com.zobayer.stock.core.repositories;

import com.zobayer.stock.core.entities.Ledger;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

/**
 * @author zobayer
 * @version 1.0
 * @since 1/3/16
 */
@Repository
public interface LedgerRepository extends PagingAndSortingRepository<Ledger, Long> {
}
