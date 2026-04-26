package com.example.myapplication.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.myapplication.database.DbHelper;
import com.example.myapplication.model.HangSanXuat;

import java.util.ArrayList;
import java.util.List;

public class HangSanXuatDAO {
    private SQLiteDatabase db;

    public HangSanXuatDAO(Context context) {
        DbHelper dbHelper = new DbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    // Thêm hãng sản xuất
    public long insert(HangSanXuat hang) {
        ContentValues values = new ContentValues();
        values.put("tenHang", hang.getTenHang());
        values.put("danhGia", hang.getDanhGia());
        return db.insert("HangSanXuat", null, values);
    }

    // Sửa hãng sản xuất
    public int update(HangSanXuat hang) {
        ContentValues values = new ContentValues();
        values.put("tenHang", hang.getTenHang());
        values.put("danhGia", hang.getDanhGia());
        return db.update("HangSanXuat", values, "maHang = ?", new String[]{String.valueOf(hang.getMaHang())});
    }

    // Xóa hãng sản xuất
    public int delete(int maHang) {
        return db.delete("HangSanXuat", "maHang = ?", new String[]{String.valueOf(maHang)});
    }

    // Lấy danh sách tất cả các hãng
    public List<HangSanXuat> getAll() {
        List<HangSanXuat> list = new ArrayList<>();
        Cursor cursor = db.query("HangSanXuat", null, null, null, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            do {
                HangSanXuat hang = new HangSanXuat();
                hang.setMaHang(cursor.getInt(0));
                hang.setTenHang(cursor.getString(1));
                hang.setDanhGia(cursor.getInt(2));
                list.add(hang);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return list;
    }
}
