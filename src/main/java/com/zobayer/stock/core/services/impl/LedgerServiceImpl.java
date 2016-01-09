package com.zobayer.stock.core.services.impl;

import com.zobayer.stock.core.entities.Ledger;
import com.zobayer.stock.core.entities.User;
import com.zobayer.stock.core.entities.activities.ActivityLedger;
import com.zobayer.stock.core.repositories.LedgerRepository;
import com.zobayer.stock.core.repositories.activities.ActivityLedgerRepository;
import com.zobayer.stock.core.services.LedgerService;
import com.zobayer.stock.util.globals.ActivityAction;
import com.zobayer.stock.util.globals.LedgerStatus;
import com.zobayer.stock.web.dto.LedgerDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Stream;

/**
 * Author: Zobayer
 * Date: 1/4/2016
 * Time: 10:48 PM
 */
@Service
@Transactional
public class LedgerServiceImpl implements LedgerService {

    @Autowired
    private LedgerRepository ledgerRepo;

    @Autowired
    private ActivityLedgerRepository activityLedgerRepo;

    private static final Logger logger = LoggerFactory.getLogger(LedgerServiceImpl.class);

    @Override
    public List<LedgerDto> getOpenLedgersByUser(User user) {
        List<LedgerDto> ledgerDtos = new ArrayList<>();
        try (Stream<Ledger> ledgerStream = ledgerRepo.streamAllByLedgerStatusAndCreateUser(LedgerStatus.OPEN, user)) {
            ledgerStream.forEach(x -> ledgerDtos.add(new LedgerDto(x)));
        }
        return ledgerDtos;
    }

    @Override
    public Long countActiveLedgersForUser(User user) {
        return ledgerRepo.countByLedgerStatusNotAndCreateUser(LedgerStatus.DELETED, user);
    }

    @Override
    public LedgerDto createNewLedger(LedgerDto ledgerDto, User user) {
        Ledger ledger = ledgerDto.toLedger();
        ledger.setLedgerStatus(LedgerStatus.OPEN);
        ledger.setCreateUser(user);
        ledger.setCreateTime(new Date());
        ledger = ledgerRepo.save(ledger);

        ActivityLedger activityLedger = new ActivityLedger(ledger, user, ActivityAction.CREATE);
        activityLedgerRepo.save(activityLedger);

        return new LedgerDto(ledger);
    }
}
