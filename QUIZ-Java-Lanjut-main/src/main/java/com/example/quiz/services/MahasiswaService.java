package com.example.quiz.services;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.example.quiz.models.Mahasiswa;

@Service
public class MahasiswaService {

  private final Map<String, Mahasiswa> mahasiswaMap = new HashMap<>();

    public MahasiswaService() {
        // Contoh data awal
        Mahasiswa mahasiswa1 = new Mahasiswa("123", "herher");
        Mahasiswa mahasiswa2 = new Mahasiswa("456", "Jane Doe");
        mahasiswaMap.put(mahasiswa1.getNim(), mahasiswa1);
        mahasiswaMap.put(mahasiswa2.getNim(), mahasiswa2);
    }
    public List<Mahasiswa> getAllMahasiswa() {
        return new ArrayList<>(mahasiswaMap.values());
    }
    public Mahasiswa getMahasiswaByNim(String nim) {
        return mahasiswaMap.get(nim);
    }
    public Mahasiswa addMahasiswa(Mahasiswa mahasiswa) {
        mahasiswaMap.put(mahasiswa.getNim(), mahasiswa);
        return mahasiswa;
    }
    public Mahasiswa updateMahasiswa(String nim, Mahasiswa mahasiswa) {
        mahasiswaMap.put(nim, mahasiswa);
        return mahasiswa;
    }
    public void deleteMahasiswa(String nim) {
        mahasiswaMap.remove(nim);
    }

}
