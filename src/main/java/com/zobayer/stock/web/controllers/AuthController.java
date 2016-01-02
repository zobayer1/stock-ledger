package com.zobayer.stock.web.controllers;

import com.zobayer.stock.core.services.UserService;
import com.zobayer.stock.util.exceptions.EmailAlreadyExistsException;
import com.zobayer.stock.util.exceptions.UserAlreadyExistsException;
import com.zobayer.stock.web.dto.UserLightDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;

/**
 * Author: Zobayer
 * Date: 11/16/2015
 * Time: 3:05 AM
 */
@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public String loginForm() {
        logger.debug("get request for login page");

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (!(auth instanceof AnonymousAuthenticationToken)) {
            logger.debug("user is already logged in, redirecting to home page");
            return "redirect:/home";
        }

        return "login";
    }

    @RequestMapping(value = "/register", method = RequestMethod.GET)
    public String registrationForm(Model model) {
        logger.debug("get request for register page");

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (!(auth instanceof AnonymousAuthenticationToken)) {
            logger.debug("user is already logged in, redirecting to home page");
            return "redirect:/home";
        }

        UserLightDto userDto = new UserLightDto();
        model.addAttribute("user", userDto);

        return "register";
    }

    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public String registerUserAccount(@ModelAttribute("user") @Valid UserLightDto userDto, BindingResult result,
                                      Model model, RedirectAttributes redirectAttributes) throws Exception {
        logger.debug("post request for registration form submit");

        if(!result.hasErrors()) {
            try {
                userDto = userService.createNewUser(userDto);
                redirectAttributes.addFlashAttribute("reg_success", "Registration Successful");
                return "redirect:/login";
            } catch (UserAlreadyExistsException ex) {
                result.rejectValue("username", "register.regform.errors.duplicateUsername");
            } catch (EmailAlreadyExistsException ex) {
                result.rejectValue("email", "register.regform.errors.duplicateEmail");
            } catch (Exception ex) {
                logger.debug("database exception");
                throw ex;
            }
        }
        model.addAttribute("user", userDto);
        return "register";
    }

    @RequestMapping(value = "/logout", method = RequestMethod.GET)
    public String logout(RedirectAttributes redirectAttributes) {
        logger.debug("user logged out");
        redirectAttributes.addFlashAttribute("logout_success", "Logout Successful");
        return "redirect:/login";
    }

}
