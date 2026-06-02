package com.example.appsch;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class LibraryFragment extends Fragment {

    private RecyclerView recyclerView;
    private BookAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_library, container, false);

        recyclerView = view.findViewById(R.id.recycler_view_library);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Book> bookList = BookRepository.getInstance().getAllBooks();

        adapter = new BookAdapter(bookList, new BookAdapter.OnBookClickListener() {
            @Override
            public void onBookClick(Book book) {
                // Thêm vào lịch sử khi nhấn vào sách
                BookRepository.getInstance().addToHistory(book);

                Intent intent = new Intent(getActivity(), ReaderActivity.class);
                intent.putExtra("book", book);
                startActivity(intent);
            }
        });

        recyclerView.setAdapter(adapter);

        return view;
    }
}