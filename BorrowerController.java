package com.example.demospringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demospringboot.entity.Borrower;
import com.example.demospringboot.service.BorrowerService;

@Controller
@RestController
@RequestMapping("/api/borrower")
public class BorrowerController {

    @Autowired
    private BorrowerService borrowerService;

    @PostMapping("/borrower/add")
    public String add(Borrower b) {
        borrowerService.save(b);
        return "redirect:/dashboard";
    }
}
