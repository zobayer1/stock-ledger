package com.zobayer.stock.web.controllers.ledger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

/**
 * Author: Zobayer
 * Date: 9/29/2015
 * Time: 12:39 AM
 */
@Controller
public class LedgerController {
    private static final Logger logger = LoggerFactory.getLogger(LedgerController.class);

    @RequestMapping(value = "/home", method = RequestMethod.GET)
    public ModelAndView home() {
        logger.debug("redirect to home page");
        return new ModelAndView("home");
    }
}
