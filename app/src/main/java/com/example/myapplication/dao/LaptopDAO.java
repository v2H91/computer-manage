package com.example.myapplication.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.myapplication.database.DbHelper;
import com.example.myapplication.model.Laptop;

import java.util.ArrayList;
import java.util.List;

public class LaptopDAO {
    private SQLiteDatabase db;

    public LaptopDAO(Context context) {
        DbHelper dbHelper = new DbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public long insert(Laptop lp) {
        ContentValues values = new ContentValues();
        values.put("tenLaptop", lp.getTenLaptop());
        values.put("loai", lp.getLoai());
        values.put("giaTri", lp.getGiaTri());
        values.put("kichThuocManHinh", lp.getKichThuocManHinh());
        values.put("chip", lp.getChip());
        values.put("ram", lp.getRam());
        values.put("maHang", lp.getMaHang());
        return db.insert("Laptop", null, values);
    }

    public int update(Laptop lp) {
        ContentValues values = new ContentValues();
        values.put("tenLaptop", lp.getTenLaptop());
        values.put("loai", lp.getLoai());
        values.put("giaTri", lp.getGiaTri());
        values.put("kichThuocManHinh", lp.getKichThuocManHinh());
        values.put("chip", lp.getChip());
        values.put("ram", lp.getRam());
        values.put("maHang", lp.getMaHang());
        return db.update("Laptop", values, "maLaptop = ?", new String[]{String.valueOf(lp.getMaLaptop())});
    }

    public int delete(int maLaptop) {
        return db.delete("Laptop", "maLaptop = ?", new String[]{String.valueOf(maLaptop)});
    }

    public List<Laptop> getAll() {
        Cursor cursor = db.query("Laptop", null, null, null, null, null, null);
        return getListFromCursor(cursor);
    }

    // Lấy laptop theo mã hãng
    public List<Laptop> getLaptopByHang(int maHang) {
        Cursor cursor = db.query("Laptop", null, "maHang = ?", new String[]{String.valueOf(maHang)}, null, null, null);
        return getListFromCursor(cursor);
    }

    // Tìm kiếm laptop động với JOIN
    public List<Laptop> searchLaptopDynamic(String sizeOp, double sizeVal, String ratingOp, int ratingVal) {
        // SQL JOIN để lọc theo cả thuộc tính laptop và đánh giá của hãng
        String query = "SELECT Laptop.* FROM Laptop " +
                "INNER JOIN HangSanXuat ON Laptop.maHang = HangSanXuat.maHang " +
                "WHERE Laptop.kichThuocManHinh " + sizeOp + " ? " +
                "AND HangSanXuat.danhGia " + ratingOp + " ?";
        
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(sizeVal), String.valueOf(ratingVal)});
        return getListFromCursor(cursor);
    }

    private List<Laptop> getListFromCursor(Cursor cursor) {
        List<Laptop> list = new ArrayList<>();
        if (cursor != null) {
            int idxMa = cursor.getColumnIndex("maLaptop");
            int idxTen = cursor.getColumnIndex("tenLaptop");
            int idxLoai = cursor.getColumnIndex("loai");
            int idxGia = cursor.getColumnIndex("giaTri");
            int idxSize = cursor.getColumnIndex("kichThuocManHinh");
            int idxChip = cursor.getColumnIndex("chip");
            int idxRam = cursor.getColumnIndex("ram");
            int idxMaHang = cursor.getColumnIndex("maHang");

            while (cursor.moveToNext()) {
                Laptop lp = new Laptop();
                if (idxMa != -1) lp.setMaLaptop(cursor.getInt(idxMa));
                if (idxTen != -1) lp.setTenLaptop(cursor.getString(idxTen));
                if (idxLoai != -1) lp.setLoai(cursor.getString(idxLoai));
                if (idxGia != -1) lp.setGiaTri(cursor.getDouble(idxGia));
                if (idxSize != -1) lp.setKichThuocManHinh(cursor.getDouble(idxSize));
                if (idxChip != -1) lp.setChip(cursor.getString(idxChip));
                if (idxRam != -1) lp.setRam(cursor.getInt(idxRam));
                if (idxMaHang != -1) lp.setMaHang(cursor.getInt(idxMaHang));
                list.add(lp);
            }
            cursor.close();
        }
        return list;
    }
}
