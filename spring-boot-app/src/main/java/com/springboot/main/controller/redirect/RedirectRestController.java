package com.springboot.main.controller.redirect;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

// @RestController + sendRedirect(): REST Controller 中需要执行HTTP重定向
@RestController
@RequestMapping(value = "/v1")
public class RedirectRestController {

    @GetMapping("/other2")
    public void other(HttpServletResponse response) throws IOException {
        response.sendRedirect("/v1/base2");
    }

    @GetMapping("/base2")
    public String base() {
        return "Base page 2";
    }
}