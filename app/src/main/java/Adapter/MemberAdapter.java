package com.example.profilekelompok.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.profilekelompok.R;
import com.example.profilekelompok.model.Member;
import java.util.List;

public class MemberAdapter extends RecyclerView.Adapter<MemberAdapter.ViewHolder> {
    private List<Member> memberList;

    public MemberAdapter(List<Member> memberList) {
        this.memberList = memberList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_member, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Member member = memberList.get(position);

        holder.tvNama.setText(member.getNama());
        holder.tvAlamat.setText("📍 " + member.getAlamat());
        holder.tvEmail.setText("📧 " + member.getEmail());
        holder.tvTelepon.setText("📱 " + member.getTelepon());
        holder.tvPendidikan.setText("🎓 " + member.getPendidikan());

        // Jika ada pengalaman
        if (member.getPengalaman() != null && !member.getPengalaman().isEmpty()
                && !member.getPengalaman().equals("-")) {
            holder.tvPengalaman.setVisibility(View.VISIBLE);
            holder.tvPengalaman.setText("💼 " + member.getPengalaman());
        } else {
            holder.tvPengalaman.setVisibility(View.GONE);
        }

        // Jika ada TTL
        if (member.getTtl() != null && !member.getTtl().isEmpty()
                && !member.getTtl().equals("-")) {
            holder.tvTtl.setVisibility(View.VISIBLE);
            holder.tvTtl.setText("🎂 " + member.getTtl());
        } else {
            holder.tvTtl.setVisibility(View.GONE);
        }

        holder.ivFoto.setImageResource(member.getFoto());
    }

    @Override
    public int getItemCount() {
        return memberList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivFoto;
        TextView tvNama, tvAlamat, tvEmail, tvTelepon, tvPendidikan, tvPengalaman, tvTtl;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivFoto = itemView.findViewById(R.id.ivFoto);
            tvNama = itemView.findViewById(R.id.tvNama);
            tvAlamat = itemView.findViewById(R.id.tvAlamat);
            tvEmail = itemView.findViewById(R.id.tvEmail);
            tvTelepon = itemView.findViewById(R.id.tvTelepon);
            tvPendidikan = itemView.findViewById(R.id.tvPendidikan);
            tvPengalaman = itemView.findViewById(R.id.tvPengalaman);
            tvTtl = itemView.findViewById(R.id.tvTtl);
        }
    }
}