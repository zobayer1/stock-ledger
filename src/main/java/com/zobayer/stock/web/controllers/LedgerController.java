package com.zobayer.stock.web.controllers;

import com.zobayer.stock.core.services.LedgerService;
import com.zobayer.stock.security.AccountUserDetails;
import com.zobayer.stock.web.dto.LedgerDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.List;

/**
 * Author: Zobayer
 * Date: 9/29/2015
 * Time: 12:39 AM
 */
@Controller
public class LedgerController {

    @Autowired
    private LedgerService ledgerService;

    private static final Logger logger = LoggerFactory.getLogger(LedgerController.class);

    @RequestMapping(value = "/", method = RequestMethod.GET)
    public String home(@AuthenticationPrincipal AccountUserDetails activeUserDetails, Model model) {
        logger.debug("get request for home page by {}", activeUserDetails.getUsername());

        LedgerDto ledgerDto = new LedgerDto();
        model.addAttribute("ledger", ledgerDto);

        List<LedgerDto> ledgerDtoList = ledgerService.getOpenLedgersByUser(activeUserDetails.getUser());
        logger.debug("Found {} open ledger entries for user {}", ledgerDtoList.size(), activeUserDetails.getUsername());
        model.addAttribute("ledgers", ledgerDtoList);

        return "home";
    }
}
