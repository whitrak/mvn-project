package com.example.demospringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demospringboot.service.BorrowerService;
import com.example.demospringboot.service.BukuService;
import com.example.demospringboot.service.KomikService;
import com.example.demospringboot.service.LibrarianService;
import com.example.demospringboot.service.NovelService;

@Controller
public class DashboardController {

    @Autowired private BukuService bukuService;
    @Autowired private KomikService komikService;
    @Autowired private NovelService novelService;
    @Autowired private BorrowerService borrowerService;
    @Autowired private LibrarianService librarianService;

    @GetMapping("/dashboard")
    @RequestMapping("/error")
    public String handleError() {
        return "error";
    }
    public String dashboard(Model model,
                            @RequestParam(required = false) String success)
    {
        model.addAttribute("bukuList", bukuService.findAll());
        model.addAttribute("komikList", komikService.findAll());
        model.addAttribute("novelList", novelService.findAll());
        model.addAttribute("borrowerList", borrowerService.findAll());
        model.addAttribute("librarianList", librarianService.findAll());

        if (success != null) {
            model.addAttribute("successMessage", "Peminjaman berhasil disimpan!");
        }

        // RETURN VIEW, BUKAN REDIRECT
        return "dashboard";
    }
}