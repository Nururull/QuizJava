package com.example.quiz.controllers;

import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.quiz.models.Mahasiswa;
import com.example.quiz.services.MahasiswaService;


@RestController
@RequestMapping("mahasiswa")
public class MahasiswaController {
  private final MahasiswaService mahasiswaService;

  public MahasiswaController(MahasiswaService mahasiswaService) {
    this.mahasiswaService = mahasiswaService;
  }

  // running di http://localhost:8110/mahasiswa
  // kerjakan bagian service dan controller
  // model jangan dirubah
  // kerjakan tanpa menggunakan AI
  // hargai kemampuan diri sendiri dan junjung tinggi kejujuran
  // nilai bukan hasil yang utama. 
  // selamat mengerjakan

 // 1. tampilkan semua data mahasiswa
@GetMapping()
public Map<String, Mahasiswa> getAllMahasiswa() {
    return mahasiswaService.getAllMahasiswa();
}

// 2. tampilkan data mahasiswa berdasarkan nim
@GetMapping("/{nim}")
public Mahasiswa getMahasiswaByNim(@PathVariable String nim) {
    return mahasiswaService.getMahasiswaByNim(nim);
}

// 3. tambahkan data mahasiswa
@PostMapping()
public Mahasiswa createMahasiswa(@RequestBody Mahasiswa mahasiswa) {
    return mahasiswaService.createMahasiswa(mahasiswa);
}

// 4. update data mahasiswa
@PutMapping("/{nim}")
public Mahasiswa updateMahasiswa(@PathVariable String nim, @RequestBody Mahasiswa mahasiswa) {
    return mahasiswaService.updateMahasiswa(nim, mahasiswa);
}

// 5. hapus data mahasiswa
@DeleteMapping("/{nim}")
public void deleteMahasiswa(@PathVariable String nim) {
    mahasiswaService.deleteMahasiswa(nim);
}
}


