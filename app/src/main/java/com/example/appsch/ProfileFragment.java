package com.example.appsch;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ProfileFragment extends Fragment {

    private TextView tvName, tvEmail;
    private Button btnLogin, btnLogout;
    private View layoutUserInfo, layoutLoginPrompt, layoutRecentActivity;
    private RecyclerView rvHistory;
    private BookAdapter historyAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Ánh xạ View
        tvName = view.findViewById(R.id.profile_name);
        tvEmail = view.findViewById(R.id.profile_email);
        btnLogin = view.findViewById(R.id.btn_login);
        btnLogout = view.findViewById(R.id.btn_logout);
        layoutUserInfo = view.findViewById(R.id.layout_user_info);
        layoutLoginPrompt = view.findViewById(R.id.layout_login_prompt);
        layoutRecentActivity = view.findViewById(R.id.layout_recent_activity);
        rvHistory = view.findViewById(R.id.rv_history);

        // Thiết lập RecyclerView cho lịch sử đọc
        setupHistoryRecyclerView();

        updateUI();

        btnLogin.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new LoginFragment())
                    .addToBackStack(null)
                    .commit();
        });

        btnLogout.setOnClickListener(v -> {
            UserManager.getInstance().setLoggedIn(false);
            updateUI();
        });

        return view;
    }

    private void setupHistoryRecyclerView() {
        rvHistory.setLayoutManager(new LinearLayoutManager(getContext()));
        List<Book> history = BookRepository.getInstance().getHistoryBooks();
        historyAdapter = new BookAdapter(history, book -> {
            Intent intent = new Intent(getActivity(), ReaderActivity.class);
            intent.putExtra("book", book);
            startActivity(intent);
        });
        rvHistory.setAdapter(historyAdapter);
    }

    private void updateUI() {
        UserManager userManager = UserManager.getInstance();
        boolean loggedIn = userManager.isLoggedIn();

        if (loggedIn) {
            layoutUserInfo.setVisibility(View.VISIBLE);
            layoutRecentActivity.setVisibility(View.VISIBLE);
            btnLogout.setVisibility(View.VISIBLE);
            layoutLoginPrompt.setVisibility(View.GONE);

            tvName.setText(userManager.getUserName());
            tvEmail.setText(userManager.getUserEmail());
            
            // Cập nhật danh sách lịch sử
            List<Book> history = BookRepository.getInstance().getHistoryBooks();
            historyAdapter.updateList(history);
        } else {
            layoutUserInfo.setVisibility(View.GONE);
            layoutRecentActivity.setVisibility(View.GONE);
            btnLogout.setVisibility(View.GONE);
            layoutLoginPrompt.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        updateUI();
    }
}