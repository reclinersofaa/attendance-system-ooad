package com.attendance.system.controller;

import java.time.LocalDateTime;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.boot.web.error.ErrorAttributeOptions;
import org.springframework.boot.web.servlet.error.ErrorAttributes;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.ServletWebRequest;

@Controller
public class AppErrorController implements ErrorController {

    private final ErrorAttributes errorAttributes;

    public AppErrorController(ErrorAttributes errorAttributes) {
        this.errorAttributes = errorAttributes;
    }

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        Map<String, Object> error = errorAttributes.getErrorAttributes(
                new ServletWebRequest(request),
                ErrorAttributeOptions.of(
                        ErrorAttributeOptions.Include.MESSAGE,
                        ErrorAttributeOptions.Include.BINDING_ERRORS));

        model.addAttribute("timestamp", LocalDateTime.now());
        model.addAttribute("status", error.getOrDefault("status", 500));
        model.addAttribute("error", error.getOrDefault("error", "Application Error"));
        model.addAttribute("message", error.getOrDefault("message", "Something went wrong."));
        model.addAttribute("path", error.getOrDefault("path", request.getRequestURI()));
        return "error";
    }

    @GetMapping("/error-page")
    public String errorPage() {
        return "error";
    }
}