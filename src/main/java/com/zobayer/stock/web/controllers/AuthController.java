package com.zobayer.stock.web.controllers;

import com.zobayer.stock.web.dto.UserLightDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.ModelAndView;

/**
 * Author: Zobayer
 * Date: 11/16/2015
 * Time: 3:05 AM
 */
@Controller
public class AuthController {
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public ModelAndView loginForm() {
        logger.debug("get request for login page");

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (!(auth instanceof AnonymousAuthenticationToken)) {
            logger.debug("user is already logged in, redirecting to home page");
            return new ModelAndView("redirect:/home");
        }

        return new ModelAndView("login");
    }

    @RequestMapping(value = "/register", method = RequestMethod.GET)
    public ModelAndView registrationForm(Model model) {
        logger.debug("get request for register page");

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (!(auth instanceof AnonymousAuthenticationToken)) {
            logger.debug("user is already logged in, redirecting to home page");
            return new ModelAndView("redirect:/home");
        }

        UserLightDto userDto = new UserLightDto();
        model.addAttribute("user", userDto);

        return new ModelAndView("register");
    }

    @RequestMapping(value = "/registration", method = RequestMethod.POST)
    public ModelAndView registerUserAccount(@ModelAttribute("user") UserLightDto userDto, BindingResult result, WebRequest request, Errors errors) {
        logger.debug("post request for registration form submit");
        return new ModelAndView("registration", "user", userDto);
    }

}
