package com.example.myapplication.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.dao.HangSanXuatDAO;
import com.example.myapplication.dao.LaptopDAO;
import com.example.myapplication.model.HangSanXuat;
import com.example.myapplication.model.Laptop;

import java.util.List;

public class LaptopAdapter extends RecyclerView.Adapter<LaptopAdapter.ViewHolder> {
    private Context context;
    private List<Laptop> list;
    private LaptopDAO laptopDAO;
    private HangSanXuatDAO hangDAO;

    public LaptopAdapter(Context context, List<Laptop> list) {
        this.context = context;
        this.list = list;
        this.laptopDAO = new LaptopDAO(context);
        this.hangDAO = new HangSanXuatDAO(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_laptop, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Laptop lp = list.get(position);
        holder.tvTenLaptop.setText(lp.getTenLaptop());
        holder.tvChiTiet.setText(lp.getKichThuocManHinh() + " inch - " + lp.getChip() + " - " + lp.getRam() + "GB RAM");
        holder.tvGia.setText(String.format("%,.0f VNĐ", lp.getGiaTri()));

        holder.btnXoa.setOnClickListener(v -> {
            if (laptopDAO.delete(lp.getMaLaptop()) > 0) {
                list.remove(position);
                notifyDataSetChanged();
                Toast.makeText(context, "Xóa thành công", Toast.LENGTH_SHORT).show();
            }
        });

        holder.btnSua.setOnClickListener(v -> showUpdateDialog(lp));
    }

    private void showUpdateDialog(Laptop lp) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View view = LayoutInflater.from(context).inflate(R.layout.dialog_laptop, null);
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

        // Load data to spinner
        List<HangSanXuat> listHang = hangDAO.getAll();
        ArrayAdapter<String> adapter = new ArrayAdapter<>(context, android.R.layout.simple_spinner_item);
        for (HangSanXuat h : listHang) adapter.add(h.getMaHang() + " - " + h.getTenHang());
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnIdHang.setAdapter(adapter);

        // Fill current data
        edTen.setText(lp.getTenLaptop());
        edLoai.setText(lp.getLoai());
        edGia.setText(String.valueOf(lp.getGiaTri()));
        edKichThuoc.setText(String.valueOf(lp.getKichThuocManHinh()));
        edChip.setText(lp.getChip());
        edRam.setText(String.valueOf(lp.getRam()));
        
        // Find position of maHang in spinner
        for (int i = 0; i < listHang.size(); i++) {
            if (listHang.get(i).getMaHang() == lp.getMaHang()) {
                spnIdHang.setSelection(i);
                break;
            }
        }

        btnSave.setOnClickListener(v -> {
            lp.setTenLaptop(edTen.getText().toString());
            lp.setLoai(edLoai.getText().toString());
            lp.setGiaTri(Double.parseDouble(edGia.getText().toString()));
            lp.setKichThuocManHinh(Double.parseDouble(edKichThuoc.getText().toString()));
            lp.setChip(edChip.getText().toString());
            lp.setRam(Integer.parseInt(edRam.getText().toString()));
            
            String selectedHang = (String) spnIdHang.getSelectedItem();
            lp.setMaHang(Integer.parseInt(selectedHang.split(" - ")[0]));

            if (laptopDAO.update(lp) > 0) {
                notifyDataSetChanged();
                dialog.dismiss();
                Toast.makeText(context, "Cập nhật thành công", Toast.LENGTH_SHORT).show();
            }
        });

        dialog.show();
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTenLaptop, tvChiTiet, tvGia;
        Button btnSua, btnXoa;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTenLaptop = itemView.findViewById(R.id.tvTenLaptop);
            tvChiTiet = itemView.findViewById(R.id.tvChiTiet);
            tvGia = itemView.findViewById(R.id.tvGia);
            btnSua = itemView.findViewById(R.id.btnSua);
            btnXoa = itemView.findViewById(R.id.btnXoa);
        }
    }
}
