package com.example.myapplication.model;

public class Laptop {
    private int maLaptop;
    private String tenLaptop;
    private String loai;
    private double giaTri;
    private double kichThuocManHinh;
    private String chip;
    private int ram;
    private int maHang;

    public Laptop() {
    }

    public Laptop(String tenLaptop, String loai, double giaTri, double kichThuocManHinh, String chip, int ram, int maHang) {
        this.tenLaptop = tenLaptop;
        this.loai = loai;
        this.giaTri = giaTri;
        this.kichThuocManHinh = kichThuocManHinh;
        this.chip = chip;
        this.ram = ram;
        this.maHang = maHang;
    }

    public int getMaLaptop() {
        return maLaptop;
    }

    public void setMaLaptop(int maLaptop) {
        this.maLaptop = maLaptop;
    }

    public String getTenLaptop() {
        return tenLaptop;
    }

    public void setTenLaptop(String tenLaptop) {
        this.tenLaptop = tenLaptop;
    }

    public String getLoai() {
        return loai;
    }

    public void setLoai(String loai) {
        this.loai = loai;
    }

    public double getGiaTri() {
        return giaTri;
    }

    public void setGiaTri(double giaTri) {
        this.giaTri = giaTri;
    }

    public double getKichThuocManHinh() {
        return kichThuocManHinh;
    }

    public void setKichThuocManHinh(double kichThuocManHinh) {
        this.kichThuocManHinh = kichThuocManHinh;
    }

    public String getChip() {
        return chip;
    }

    public void setChip(String chip) {
        this.chip = chip;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public int getMaHang() {
        return maHang;
    }

    public void setMaHang(int maHang) {
        this.maHang = maHang;
    }
}
