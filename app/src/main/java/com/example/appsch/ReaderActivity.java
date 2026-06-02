package com.example.appsch;

import android.content.Intent;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class ReaderActivity extends AppCompatActivity implements TextToSpeech.OnInitListener {

    private TextToSpeech tts;
    private Button btnSpeak, btnStop;
    private ImageButton btnFavorite;
    private TextView contentView;
    private TextView titleView;
    private TextView authorView;
    private Book currentBook;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reader);

        // Khởi tạo các view
        titleView = findViewById(R.id.reader_book_title);
        authorView = findViewById(R.id.reader_book_author);
        contentView = findViewById(R.id.reader_book_content);
        btnSpeak = findViewById(R.id.btn_speak);
        btnStop = findViewById(R.id.btn_stop);
        btnFavorite = findViewById(R.id.btn_favorite);

        // Lấy đối tượng sách từ Intent
        currentBook = (Book) getIntent().getSerializableExtra("book");

        if (currentBook != null) {
            // Lưu vào lịch sử đọc
            BookRepository.getInstance().addToHistory(currentBook);

            titleView.setText(currentBook.getTitle());
            authorView.setText(currentBook.getAuthor());
            contentView.setText(currentBook.getContent());
            updateFavoriteIcon();
        }

        // 1. Khởi tạo TextToSpeech
        tts = new TextToSpeech(this, this);

        // 3. Thiết lập sự kiện cho các nút bấm
        btnSpeak.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                speakOut();
            }
        });

        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (tts != null) {
                    tts.stop(); // Dừng đọc ngay lập tức
                }
            }
        });

        btnFavorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentBook != null) {
                    BookRepository.getInstance().toggleFavorite(currentBook);
                    updateFavoriteIcon();
                    String msg = BookRepository.getInstance().isFavorite(currentBook) ? "Đã thêm vào yêu thích" : "Đã xóa khỏi yêu thích";
                    Toast.makeText(ReaderActivity.this, msg, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void updateFavoriteIcon() {
        if (currentBook != null) {
            if (BookRepository.getInstance().isFavorite(currentBook)) {
                btnFavorite.setImageResource(android.R.drawable.btn_star_big_on);
            } else {
                btnFavorite.setImageResource(android.R.drawable.btn_star_big_off);
            }
        }
    }

    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            // Kiểm tra và thiết lập ngôn ngữ Tiếng Việt
            Locale locVietnamese = new Locale("vi", "VN");
            int result = tts.setLanguage(locVietnamese);

            // 1. Tự động kiểm tra gói ngôn ngữ
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.e("TTS", "Ngôn ngữ không hỗ trợ hoặc thiếu dữ liệu");
                Toast.makeText(this, "Thiếu dữ liệu tiếng Việt. Đang mở cài đặt...", Toast.LENGTH_SHORT).show();
                
                // Mở màn hình cài đặt dữ liệu TTS của hệ thống
                Intent installIntent = new Intent();
                installIntent.setAction(TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA);
                startActivity(installIntent);
            } else {
                btnSpeak.setEnabled(true);
            }
        } else {
            Log.e("TTS", "Khởi tạo thất bại!");
        }
    }

    private void speakOut() {
        if (currentBook != null && currentBook.getContent() != null) {
            String text = currentBook.getContent();
            // Sử dụng QUEUE_FLUSH để hủy bỏ các câu đang đọc dở và đọc câu mới ngay
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
        }
    }

    @Override
    protected void onDestroy() {
        // 2. Xử lý bộ nhớ: Giải phóng tài nguyên TTS khi đóng Activity
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}