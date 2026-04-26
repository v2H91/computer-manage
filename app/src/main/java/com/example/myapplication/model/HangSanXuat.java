package com.example.myapplication.model;

public class HangSanXuat {
    private int maHang;
    private String tenHang;
    private int danhGia;

    public HangSanXuat() {
    }

    public HangSanXuat(String tenHang, int danhGia) {
        this.tenHang = tenHang;
        this.danhGia = danhGia;
    }

    public HangSanXuat(int maHang, String tenHang, int danhGia) {
        this.maHang = maHang;
        this.tenHang = tenHang;
        this.danhGia = danhGia;
    }

    public int getMaHang() {
        return maHang;
    }

    public void setMaHang(int maHang) {
        this.maHang = maHang;
    }

    public String getTenHang() {
        return tenHang;
    }

    public void setTenHang(String tenHang) {
        this.tenHang = tenHang;
    }

    public int getDanhGia() {
        return danhGia;
    }

    public void setDanhGia(int danhGia) {
        this.danhGia = danhGia;
    }
}
