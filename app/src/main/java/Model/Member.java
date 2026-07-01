package com.example.profilekelompok.model;

public class Member {
    private String nama;
    private String alamat;
    private String email;
    private String telepon;
    private String pendidikan;
    private String pengalaman;
    private String ttl;
    private int foto;

    // Constructor lengkap
    public Member(String nama, String alamat, String email, String telepon,
                  String pendidikan, String pengalaman, String ttl, int foto) {
        this.nama = nama;
        this.alamat = alamat;
        this.email = email;
        this.telepon = telepon;
        this.pendidikan = pendidikan;
        this.pengalaman = pengalaman;
        this.ttl = ttl;
        this.foto = foto;
    }

    // Getter
    public String getNama() { return nama; }
    public String getAlamat() { return alamat; }
    public String getEmail() { return email; }
    public String getTelepon() { return telepon; }
    public String getPendidikan() { return pendidikan; }
    public String getPengalaman() { return pengalaman; }
    public String getTtl() { return ttl; }
    public int getFoto() { return foto; }

    // Setter
    public void setNama(String nama) { this.nama = nama; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public void setEmail(String email) { this.email = email; }
    public void setTelepon(String telepon) { this.telepon = telepon; }
    public void setPendidikan(String pendidikan) { this.pendidikan = pendidikan; }
    public void setPengalaman(String pengalaman) { this.pengalaman = pengalaman; }
    public void setTtl(String ttl) { this.ttl = ttl; }
    public void setFoto(int foto) { this.foto = foto; }
}