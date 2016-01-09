package com.zobayer.stock.core.services;

import com.zobayer.stock.core.entities.User;
import com.zobayer.stock.web.dto.LedgerDto;

import java.util.List;

/**
 * Author: Zobayer
 * Date: 1/4/2016
 * Time: 10:46 PM
 */
public interface LedgerService {
    List<LedgerDto> getOpenLedgersByUser(User user);

    Long countActiveLedgersForUser(User user);

    LedgerDto createNewLedger(LedgerDto ledgerDto, User user);
}
