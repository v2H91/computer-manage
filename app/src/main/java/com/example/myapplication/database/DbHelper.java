package com.example.myapplication.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DbHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "LaptopManagement.db";
    private static final int DB_VERSION = 4;

    public DbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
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

        // --- CHÈN DỮ LIỆU MẪU PHONG PHÚ ĐỂ TEST TÌM KIẾM NÂNG CAO ---
        
        // 1. Hãng sản xuất (Đầy đủ các mức đánh giá từ 1 đến 5 sao)
        db.execSQL("INSERT INTO HangSanXuat (tenHang, danhGia) VALUES ('Dell', 5)");    // 1
        db.execSQL("INSERT INTO HangSanXuat (tenHang, danhGia) VALUES ('Asus', 4)");    // 2
        db.execSQL("INSERT INTO HangSanXuat (tenHang, danhGia) VALUES ('HP', 3)");      // 3
        db.execSQL("INSERT INTO HangSanXuat (tenHang, danhGia) VALUES ('Apple', 5)");   // 4
        db.execSQL("INSERT INTO HangSanXuat (tenHang, danhGia) VALUES ('Lenovo', 4)");  // 5
        db.execSQL("INSERT INTO HangSanXuat (tenHang, danhGia) VALUES ('Acer', 2)");    // 6 (Thấp)
        db.execSQL("INSERT INTO HangSanXuat (tenHang, danhGia) VALUES ('MSI', 5)");     // 7
        db.execSQL("INSERT INTO HangSanXuat (tenHang, danhGia) VALUES ('Hãng Giá Rẻ', 1)"); // 8 (Rất thấp)

        // 2. Laptop mẫu (Đa dạng kích thước màn hình và cấu hình)
        
        // Dell (5 sao)
        db.execSQL("INSERT INTO Laptop (tenLaptop, loai, giaTri, kichThuocManHinh, chip, ram, maHang) VALUES ('Dell XPS 13', 'Premium', 35000000, 13.3, 'i7', 16, 1)");
        db.execSQL("INSERT INTO Laptop (tenLaptop, loai, giaTri, kichThuocManHinh, chip, ram, maHang) VALUES ('Dell XPS 17', 'Đồ họa', 55000000, 17.0, 'i9', 32, 1)");
        
        // Asus (4 sao)
        db.execSQL("INSERT INTO Laptop (tenLaptop, loai, giaTri, kichThuocManHinh, chip, ram, maHang) VALUES ('Asus Zenbook 14', 'Văn phòng', 22000000, 14.0, 'i5', 16, 2)");
        db.execSQL("INSERT INTO Laptop (tenLaptop, loai, giaTri, kichThuocManHinh, chip, ram, maHang) VALUES ('Asus TUF Gaming', 'Gaming', 25000000, 15.6, 'Ryzen 7', 16, 2)");
        
        // HP (3 sao)
        db.execSQL("INSERT INTO Laptop (tenLaptop, loai, giaTri, kichThuocManHinh, chip, ram, maHang) VALUES ('HP Envy 13', 'Mỏng nhẹ', 20000000, 13.3, 'i5', 8, 3)");
        db.execSQL("INSERT INTO Laptop (tenLaptop, loai, giaTri, kichThuocManHinh, chip, ram, maHang) VALUES ('HP Victus', 'Gaming', 21000000, 16.1, 'i5', 16, 3)");
        
        // Apple (5 sao)
        db.execSQL("INSERT INTO Laptop (tenLaptop, loai, giaTri, kichThuocManHinh, chip, ram, maHang) VALUES ('MacBook Air M1', 'Sinh viên', 18500000, 13.3, 'M1', 8, 4)");
        db.execSQL("INSERT INTO Laptop (tenLaptop, loai, giaTri, kichThuocManHinh, chip, ram, maHang) VALUES ('MacBook Pro 16', 'Workstation', 65000000, 16.2, 'M3 Max', 64, 4)");
        
        // Lenovo (4 sao)
        db.execSQL("INSERT INTO Laptop (tenLaptop, loai, giaTri, kichThuocManHinh, chip, ram, maHang) VALUES ('ThinkPad X1 Carbon', 'Doanh nhân', 42000000, 14.0, 'i7', 16, 5)");
        
        // Acer (2 sao)
        db.execSQL("INSERT INTO Laptop (tenLaptop, loai, giaTri, kichThuocManHinh, chip, ram, maHang) VALUES ('Acer Aspire 3', 'Giá rẻ', 8000000, 15.6, 'Celeron', 4, 6)");
        
        // MSI (5 sao)
        db.execSQL("INSERT INTO Laptop (tenLaptop, loai, giaTri, kichThuocManHinh, chip, ram, maHang) VALUES ('MSI Titan GT77', 'Gaming', 110000000, 17.3, 'i9', 128, 7)");
        
        // Hãng Giá Rẻ (1 sao)
        db.execSQL("INSERT INTO Laptop (tenLaptop, loai, giaTri, kichThuocManHinh, chip, ram, maHang) VALUES ('Laptop Cũ nát', 'Phế liệu', 2000000, 11.6, 'Pentium', 2, 8)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS Laptop");
        db.execSQL("DROP TABLE IF EXISTS HangSanXuat");
        onCreate(db);
    }
}
