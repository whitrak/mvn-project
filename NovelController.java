package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Novel;
import com.example.demospringboot.service.NovelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RestController
@RequestMapping("/api/novel")
public class NovelController {

    @Autowired
    private NovelService novelService;

    @PostMapping("/novel/save")
    public String save(Novel n) {
        novelService.save(n);
        return "redirect:/dashboard";
    }
}
