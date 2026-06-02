package com.example.appsch;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class RegisterFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_register, container, false);

        Button btnRegister = view.findViewById(R.id.btn_do_register);
        TextView tvGoToLogin = view.findViewById(R.id.tv_go_to_login);
        View btnBack = view.findViewById(R.id.btn_back_register);

        btnBack.setOnClickListener(v -> getParentFragmentManager().popBackStack());

        btnRegister.setOnClickListener(v -> {
            // Xử lý đăng ký giả lập
            UserManager.getInstance().setLoggedIn(true);
            Toast.makeText(getContext(), "Đăng ký thành công!", Toast.LENGTH_SHORT).show();
            getParentFragmentManager().popBackStack();
        });

        tvGoToLogin.setOnClickListener(v -> {
            getParentFragmentManager().popBackStack();
        });

        return view;
    }
}