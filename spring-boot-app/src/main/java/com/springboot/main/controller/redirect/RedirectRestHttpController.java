package com.springboot.main.controller.redirect;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

// ResponseEntity + 302: 需要灵活控制HTTP状态码和响应头
@RestController
@RequestMapping(value = "/v1")
public class RedirectRestHttpController {

    // TODO. 构建重定向URL路径并设置参数
    @GetMapping(value = "/redirect")
    public ResponseEntity<String> redirect() {
        URI uri = UriComponentsBuilder
                .fromPath("/v1/data3/{id}")
                .buildAndExpand("e17dd1f1")
                .toUri();
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(uri)
                .build();
    }

    @GetMapping(value = "/data3/{id}")
    public String data(@PathVariable(name = "id") String id) {
        return "Redirect data page: " + id;
    }
}
