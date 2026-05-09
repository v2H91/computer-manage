package com.example.myapplication;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.adapter.LaptopAdapter;
import com.example.myapplication.dao.HangSanXuatDAO;
import com.example.myapplication.dao.LaptopDAO;
import com.example.myapplication.model.HangSanXuat;
import com.example.myapplication.model.Laptop;

import java.util.List;

public class LaptopActivity extends AppCompatActivity {
    private RecyclerView rvLaptop;
    private LaptopDAO laptopDAO;
    private HangSanXuatDAO hangDAO;
    private List<Laptop> list;
    private LaptopAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_laptop);

        rvLaptop = findViewById(R.id.rvLaptop);
        Button btnAdd = findViewById(R.id.btnAddLaptop);
        Button btnSearch = findViewById(R.id.btnSearch);

        laptopDAO = new LaptopDAO(this);
        hangDAO = new HangSanXuatDAO(this);
        
        loadData();

        btnAdd.setOnClickListener(v -> showAddDialog());
        
        btnSearch.setOnClickListener(v -> showSearchDialog());
    }

    private void showSearchDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_search_laptop, null);
        builder.setView(view);
        AlertDialog dialog = builder.create();

        Spinner spnSizeOp = view.findViewById(R.id.spnSizeOp);
        EditText edSize = view.findViewById(R.id.edScreenSize);
        Spinner spnRatingOp = view.findViewById(R.id.spnRatingOp);
        EditText edRating = view.findViewById(R.id.edRating);
        Button btnConfirm = view.findViewById(R.id.btnSearchConfirm);

        // Thiết lập Spinner toán tử
        String[] ops = {">", "<", "=", ">=", "<="};
        ArrayAdapter<String> opAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, ops);
        opAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnSizeOp.setAdapter(opAdapter);
        spnRatingOp.setAdapter(opAdapter);

        // Giá trị mặc định theo yêu cầu gốc
        spnSizeOp.setSelection(0); // >
        edSize.setText("14");
        spnRatingOp.setSelection(3); // >=
        edRating.setText("3");

        btnConfirm.setOnClickListener(v -> {
            try {
                String sizeOp = spnSizeOp.getSelectedItem().toString();
                double sizeVal = Double.parseDouble(edSize.getText().toString());
                String ratingOp = spnRatingOp.getSelectedItem().toString();
                int ratingVal = Integer.parseInt(edRating.getText().toString());

                list = laptopDAO.searchLaptopDynamic(sizeOp, sizeVal, ratingOp, ratingVal);
                adapter = new LaptopAdapter(this, list);
                rvLaptop.setAdapter(adapter);
                
                Toast.makeText(this, "Tìm thấy " + list.size() + " kết quả", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            } catch (Exception e) {
                Toast.makeText(this, "Vui lòng nhập số hợp lệ", Toast.LENGTH_SHORT).show();
            }
        });

        dialog.show();
    }

    private void loadData() {
        // Kiểm tra xem có maHang truyền vào từ Intent không
        int maHang = getIntent().getIntExtra("maHang", -1);
        String tenHang = getIntent().getStringExtra("tenHang");

        if (maHang != -1) {
            // Nếu có maHang, chỉ lấy laptop của hãng đó
            list = laptopDAO.getLaptopByHang(maHang);
            if (tenHang != null) {
                Toast.makeText(this, "Danh sách laptop hãng " + tenHang, Toast.LENGTH_SHORT).show();
            }
        } else {
            // Nếu không có, lấy tất cả laptop
            list = laptopDAO.getAll();
        }

        adapter = new LaptopAdapter(this, list);
        rvLaptop.setLayoutManager(new LinearLayoutManager(this));
        rvLaptop.setAdapter(adapter);
    }

    private void showAddDialog() {
        List<HangSanXuat> listHang = hangDAO.getAll();
        if (listHang.isEmpty()) {
            Toast.makeText(this, "Vui lòng thêm Hãng sản xuất trước!", Toast.LENGTH_SHORT).show();
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_laptop, null);
        builder.setView(view);
        AlertDialog dialog = builder.create();

        EditText edTen = view.findViewById(R.id.edTenLaptop);
        EditText edLoai = view.findViewById(R.id.edLoai);
        EditText edGia = view.findViewById(R.id.edGia);
        EditText edKichThuoc = view.findViewById(R.id.edKichThuoc);
        EditText edChip = view.findViewById(R.id.edChip);
        EditText edRam = view.findViewById(R.id.edRam);
        Spinner spnIdHang = view.findViewById(R.id.spnIdHang);
        Button btnSave = view.findViewById(R.id.btnSave);

        // Spinner Hãng
        ArrayAdapter<String> adapterHang = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item);
        for (HangSanXuat h : listHang) adapterHang.add(h.getMaHang() + " - " + h.getTenHang());
        adapterHang.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnIdHang.setAdapter(adapterHang);

        btnSave.setOnClickListener(v -> {
            try {
                String ten = edTen.getText().toString();
                String loai = edLoai.getText().toString();
                double gia = Double.parseDouble(edGia.getText().toString());
                double size = Double.parseDouble(edKichThuoc.getText().toString());
                String chip = edChip.getText().toString();
                int ram = Integer.parseInt(edRam.getText().toString());
                
                String selectedHang = (String) spnIdHang.getSelectedItem();
                int maHang = Integer.parseInt(selectedHang.split(" - ")[0]);

                Laptop lp = new Laptop(ten, loai, gia, size, chip, ram, maHang);
                if (laptopDAO.insert(lp) > 0) {
                    loadData();
                    dialog.dismiss();
                    Toast.makeText(this, "Thêm laptop thành công", Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                Toast.makeText(this, "Vui lòng nhập đúng định dạng số", Toast.LENGTH_SHORT).show();
            }
        });
        dialog.show();
    }
}
