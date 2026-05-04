package com.example.quiz.services;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.quiz.models.Mahasiswa;

@Service
public class MahasiswaService {

    private final Map<String, Mahasiswa> mahasiswaMap = new HashMap<>();

    public MahasiswaService() {
        // Contoh data awal
        Mahasiswa mahasiswa1 = new Mahasiswa("123", "John Doe");
        Mahasiswa mahasiswa2 = new Mahasiswa("456", "Jane Doe");
        mahasiswaMap.put(mahasiswa1.getNim(), mahasiswa1);
        mahasiswaMap.put(mahasiswa2.getNim(), mahasiswa2);
    }

    // ✅ Ambil semua data
    public Map<String, Mahasiswa> getAllMahasiswa() {
        return mahasiswaMap;
    }

    // ✅ Ambil berdasarkan NIM
    public Mahasiswa getMahasiswaByNim(String nim) {
        return mahasiswaMap.get(nim);
    }

    // ✅ Tambah data
    public Mahasiswa createMahasiswa(Mahasiswa mahasiswa) {
        mahasiswaMap.put(mahasiswa.getNim(), mahasiswa);
        return mahasiswa;
    }

    // ✅ Update data
    public Mahasiswa updateMahasiswa(String nim, Mahasiswa mahasiswa) {
        if (mahasiswaMap.containsKey(nim)) {
            mahasiswaMap.put(nim, mahasiswa);
            return mahasiswa;
        }
        return null;
    }

    // ✅ Hapus data
    public void deleteMahasiswa(String nim) {
        mahasiswaMap.remove(nim);
    }
}
