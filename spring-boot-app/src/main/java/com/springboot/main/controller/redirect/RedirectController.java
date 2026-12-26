package com.springboot.main.controller.redirect;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

// @Controller + redirect: Spring MVC 页面跳转
// redirect前缀只有方法返回值被当作视图名称(View Name)处理时才生效
@Controller
@RequestMapping(value = "/v1")
public class RedirectController {

    @GetMapping(value = "/other1")
    public String other() {
        return "redirect:/v1/base1";
    }

    @ResponseBody
    @GetMapping(value = "/base1")
    public String base() {
        return "Base page 1";
    }
}
