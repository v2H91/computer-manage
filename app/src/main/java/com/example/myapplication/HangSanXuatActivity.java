package com.example.myapplication;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.adapter.HangSanXuatAdapter;
import com.example.myapplication.dao.HangSanXuatDAO;
import com.example.myapplication.model.HangSanXuat;

import java.util.List;

public class HangSanXuatActivity extends AppCompatActivity {
    private RecyclerView rvHang;
    private HangSanXuatDAO dao;
    private List<HangSanXuat> list;
    private HangSanXuatAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hang_san_xuat);

        rvHang = findViewById(R.id.rvHangSanXuat);
        Button btnAdd = findViewById(R.id.btnAddHang);

        dao = new HangSanXuatDAO(this);
        loadData();

        btnAdd.setOnClickListener(v -> showAddDialog());
    }

    private void loadData() {
        list = dao.getAll();
        adapter = new HangSanXuatAdapter(this, list);
        rvHang.setLayoutManager(new LinearLayoutManager(this));
        rvHang.setAdapter(adapter);
    }

    private void showAddDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_hang_san_xuat, null);
        builder.setView(view);
        AlertDialog dialog = builder.create();

        EditText edTenHang = view.findViewById(R.id.edTenHang);
        EditText edDanhGia = view.findViewById(R.id.edDanhGia);
        Button btnSave = view.findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            String ten = edTenHang.getText().toString();
            String dgStr = edDanhGia.getText().toString();

            if (ten.isEmpty() || dgStr.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ", Toast.LENGTH_SHORT).show();
                return;
            }

            HangSanXuat h = new HangSanXuat(ten, Integer.parseInt(dgStr));
            if (dao.insert(h) > 0) {
                loadData();
                dialog.dismiss();
                Toast.makeText(this, "Thêm thành công", Toast.LENGTH_SHORT).show();
            }
        });
        dialog.show();
    }
}
