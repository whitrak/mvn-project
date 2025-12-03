package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Buku;
import com.example.demospringboot.service.BukuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RestController
@RequestMapping("/api/buku")
public class BukuController {

    @Autowired
    private BukuService bukuService;

    @PostMapping("/buku/add")
    public String add(Buku b) {
        bukuService.save(b);
        return "redirect:/dashboard";
    }
}
