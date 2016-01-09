package com.zobayer.stock.core.repositories;

import com.zobayer.stock.core.entities.Ledger;
import com.zobayer.stock.core.entities.User;
import com.zobayer.stock.util.globals.LedgerStatus;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.stream.Stream;

/**
 * @author zobayer
 * @version 1.0
 * @since 1/3/16
 */
@Repository
public interface LedgerRepository extends PagingAndSortingRepository<Ledger, Long> {

    Stream<Ledger> streamAllByLedgerStatusAndCreateUser(LedgerStatus ledgerStatus, User user);

    Long countByLedgerStatusNotAndCreateUser(LedgerStatus ledgerStatus, User user);

}
