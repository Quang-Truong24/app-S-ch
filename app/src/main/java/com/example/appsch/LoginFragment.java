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

public class LoginFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_login, container, false);

        Button btnLogin = view.findViewById(R.id.btn_do_login);
        TextView tvGoToRegister = view.findViewById(R.id.tv_go_to_register);
        View btnBack = view.findViewById(R.id.btn_back);

        btnBack.setOnClickListener(v -> getParentFragmentManager().popBackStack());

        btnLogin.setOnClickListener(v -> {
            // Xử lý đăng nhập giả lập
            UserManager.getInstance().setLoggedIn(true);
            Toast.makeText(getContext(), "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();
            getParentFragmentManager().popBackStack();
        });

        tvGoToRegister.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new RegisterFragment())
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }
}