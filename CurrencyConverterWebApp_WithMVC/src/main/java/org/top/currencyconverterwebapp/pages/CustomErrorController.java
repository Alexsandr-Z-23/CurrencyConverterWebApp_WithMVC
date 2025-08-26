package org.top.currencyconverterwebapp.pages;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        Integer statusCode = (Integer) request.getAttribute("jakarta.servlet.error.status_code");
        Exception exception = (Exception) request.getAttribute("jakarta.servlet.error.exception");

        String errorTitle = "Error";
        String errorMessage = "An unexpected error occurred";

        if (statusCode != null) {
            HttpStatus httpStatus = HttpStatus.valueOf(statusCode);
            errorTitle = httpStatus.getReasonPhrase();
            errorMessage = "HTTP Error " + statusCode;
        }

        if (exception != null) {
            errorMessage = exception.getMessage();
        }

        model.addAttribute("errorTitle", errorTitle);
        model.addAttribute("errorMessage", errorMessage);
        model.addAttribute("statusCode", statusCode);

        return "error";
    }
}