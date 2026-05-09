package com.example.myapplication.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.LaptopActivity;
import com.example.myapplication.R;
import com.example.myapplication.dao.HangSanXuatDAO;
import com.example.myapplication.model.HangSanXuat;

import java.util.List;

public class HangSanXuatAdapter extends RecyclerView.Adapter<HangSanXuatAdapter.ViewHolder> {
    private Context context;
    private List<HangSanXuat> list;
    private HangSanXuatDAO dao;

    public HangSanXuatAdapter(Context context, List<HangSanXuat> list) {
        this.context = context;
        this.list = list;
        this.dao = new HangSanXuatDAO(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_hang_san_xuat, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HangSanXuat h = list.get(position);
        holder.tvTenHang.setText(h.getTenHang());
        holder.tvDanhGia.setText("Đánh giá: " + h.getDanhGia() + " sao");

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, LaptopActivity.class);
            intent.putExtra("maHang", h.getMaHang());
            intent.putExtra("tenHang", h.getTenHang());
            context.startActivity(intent);
        });

        holder.btnXoa.setOnClickListener(v -> {
            if (dao.delete(h.getMaHang()) > 0) {
                list.remove(position);
                notifyDataSetChanged();
                Toast.makeText(context, "Xóa thành công", Toast.LENGTH_SHORT).show();
            }
        });

        holder.btnSua.setOnClickListener(v -> showUpdateDialog(h));
    }

    private void showUpdateDialog(HangSanXuat h) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View view = LayoutInflater.from(context).inflate(R.layout.dialog_hang_san_xuat, null);
        builder.setView(view);
        AlertDialog dialog = builder.create();

        EditText edTenHang = view.findViewById(R.id.edTenHang);
        EditText edDanhGia = view.findViewById(R.id.edDanhGia);
        Button btnSave = view.findViewById(R.id.btnSave);

        edTenHang.setText(h.getTenHang());
        edDanhGia.setText(String.valueOf(h.getDanhGia()));

        btnSave.setOnClickListener(v -> {
            h.setTenHang(edTenHang.getText().toString());
            h.setDanhGia(Integer.parseInt(edDanhGia.getText().toString()));
            if (dao.update(h) > 0) {
                notifyDataSetChanged();
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTenHang, tvDanhGia;
        Button btnSua, btnXoa;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTenHang = itemView.findViewById(R.id.tvTenHang);
            tvDanhGia = itemView.findViewById(R.id.tvDanhGia);
            btnSua = itemView.findViewById(R.id.btnSua);
            btnXoa = itemView.findViewById(R.id.btnXoa);
        }
    }
}
