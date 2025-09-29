package model;

public class Mahasiswa {
    private String nama;
    private String nim;

    public Mahasiswa(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
    }

    public String namaKamu() {
    return nama;
    }

    public String nimKamu() {
    return nim;
    }

}