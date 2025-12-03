package com.example.demospringboot.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demospringboot.entity.Peminjaman;
import com.example.demospringboot.service.BorrowerService;
import com.example.demospringboot.service.BukuService;
import com.example.demospringboot.service.LibrarianService;
import com.example.demospringboot.service.PeminjamanService;

@Controller
@RestController
@RequestMapping("/api/peminjaman")
public class PeminjamanController {

    @Autowired private BorrowerService borrowerService;
    @Autowired private LibrarianService librarianService;
    @Autowired private BukuService bukuService;
    @Autowired private PeminjamanService peminjamanService;

    @PostMapping("/peminjaman/simpan")
    public String simpan(Long borrower,
                         Long librarian,
                         Long buku,
                         int jumlah,
                         String tanggal)
    {
        Peminjaman p = new Peminjaman();

        // ✔ perbaikan: pakai findById()
        p.setBorrower(borrowerService.findById(borrower));
        p.setLibrarian(librarianService.findById(librarian));
        p.setBuku(bukuService.findById(buku));

        p.setJumlah(jumlah);

        // ✔ perbaikan tanggal
        p.setTanggal(LocalDate.parse(tanggal));

        peminjamanService.save(p);

        return "redirect:/dashboard?success=Peminjaman+Berhasil";
    }
}
