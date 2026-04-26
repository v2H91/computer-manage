package com.example.myapplication.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DbHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "LaptopManagement.db";
    private static final int DB_VERSION = 2; // Nâng lên 2 để reset database và chèn dữ liệu mẫu

    public DbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        // Bật ràng buộc khóa ngoại để JOIN hoạt động chính xác
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tạo bảng HangSanXuat
        db.execSQL("CREATE TABLE HangSanXuat (" +
                "maHang INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "tenHang TEXT, " +
                "danhGia INTEGER)");

        // Tạo bảng Laptop
        db.execSQL("CREATE TABLE Laptop (" +
                "maLaptop INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "tenLaptop TEXT, " +
                "loai TEXT, " +
                "giaTri REAL, " +
                "kichThuocManHinh REAL, " +
                "chip TEXT, " +
                "ram INTEGER, " +
                "maHang INTEGER, " +
                "FOREIGN KEY(maHang) REFERENCES HangSanXuat(maHang))");

        // Chèn dữ liệu mẫu (Sẽ chạy khi cài lại app hoặc xóa data)
        db.execSQL("INSERT INTO HangSanXuat (tenHang, danhGia) VALUES ('Dell', 5)"); // ID: 1
        db.execSQL("INSERT INTO HangSanXuat (tenHang, danhGia) VALUES ('Asus', 4)"); // ID: 2
        db.execSQL("INSERT INTO HangSanXuat (tenHang, danhGia) VALUES ('HP', 2)");   // ID: 3

        db.execSQL("INSERT INTO Laptop (tenLaptop, loai, giaTri, kichThuocManHinh, chip, ram, maHang) " +
                "VALUES ('Dell XPS 15', 'Văn phòng', 35000000, 15.6, 'Core i7', 16, 1)");
        db.execSQL("INSERT INTO Laptop (tenLaptop, loai, giaTri, kichThuocManHinh, chip, ram, maHang) " +
                "VALUES ('Asus ROG', 'Gaming', 45000000, 17.3, 'Core i9', 32, 2)");
        db.execSQL("INSERT INTO Laptop (tenLaptop, loai, giaTri, kichThuocManHinh, chip, ram, maHang) " +
                "VALUES ('HP Pavilion', 'Văn phòng', 15000000, 14.0, 'Core i5', 8, 3)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Xóa bảng cũ để tạo lại khi nâng version
        db.execSQL("DROP TABLE IF EXISTS Laptop");
        db.execSQL("DROP TABLE IF EXISTS HangSanXuat");
        onCreate(db);
    }
}
