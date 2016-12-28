package com.zobayer.stock.web.controllers;

import com.zobayer.stock.core.services.LedgerService;
import com.zobayer.stock.core.security.AccountUserDetails;
import com.zobayer.stock.web.dto.LedgerDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/**
 * Author: Zobayer
 * Date: 9/29/2015
 * Time: 12:39 AM
 */
@Controller
@RequestMapping("/")
public class HomeController {

    @Autowired
    private LedgerService ledgerService;

    private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

    @RequestMapping(method = RequestMethod.GET)
    public String index(@AuthenticationPrincipal AccountUserDetails activeUserDetails, Model model) {
        logger.debug("get request for home page by {}", activeUserDetails.getUsername());

        LedgerDto ledgerDto = new LedgerDto();
        model.addAttribute("newledger", ledgerDto);

        Long ledgerCount = ledgerService.countActiveLedgersForUser(activeUserDetails.getUser());
        logger.debug("found {} ledgers for user {}", ledgerCount, activeUserDetails.getUsername());
        model.addAttribute("ledgercount", ledgerCount);

        return "home";
    }
}
