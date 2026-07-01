package com.example.profilekelompok.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.profilekelompok.R;
import com.example.profilekelompok.adapter.MemberAdapter;
import com.example.profilekelompok.model.Member;
import java.util.ArrayList;
import java.util.List;

public class BiodataFragment extends Fragment {
    private RecyclerView rvBiodata;
    private MemberAdapter adapter;
    private List<Member> memberList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_biodata, container, false);

        rvBiodata = view.findViewById(R.id.rvBiodata);
        rvBiodata.setLayoutManager(new LinearLayoutManager(getContext()));

        // Data member
        memberList = new ArrayList<>();

        // Reyhan Saputra
        memberList.add(new Member(
                "Reyhan Saputra",
                "Tangerang 13158",
                "saputrarehan336@gmail.com",
                "+6285156397943",
                "Ilmu Komputer (S1) - UYM",
                "Helper PT Supra Bakti Mandiri",
                "-",
                R.drawable.ic_person
        ));

        // M. Afif Fadila
        memberList.add(new Member(
                "M. Afif Fadila",
                "Jln. Bukit Tiara Blok D2/22",
                "affifadila25@gmail.com",
                "082298590194",
                "SMA",
                "-",
                "Tangerang, 25 September 2003",
                R.drawable.ic_person
        ));

        // Nanda Yudhistira Wibowo
        memberList.add(new Member(
                "Nanda Yudhistira Wibowo",
                "Jln. Alamanda 7 Blok E5 No 30",
                "nandayudhistirawibowo@gmail.com",
                "081288951254",
                "SMK",
                "-",
                "Tangerang, 26 Desember 2005",
                R.drawable.ic_person
        ));

        adapter = new MemberAdapter(memberList);
        rvBiodata.setAdapter(adapter);

        return view;
    }
}