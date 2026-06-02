package com.example.appsch;

import java.util.ArrayList;
import java.util.List;

public class BookRepository {
    private static BookRepository instance;
    private List<Book> allBooks;
    private List<Book> historyBooks;
    private List<Book> favoriteBooks;

    private BookRepository() {
        allBooks = initBookData(); // Gọi hàm khởi tạo dữ liệu
        historyBooks = new ArrayList<>();
        favoriteBooks = new ArrayList<>();
    }

    // Hàm khởi tạo danh sách sách mẫu
    public ArrayList<Book> initBookData() {
        ArrayList<Book> list = new ArrayList<>();

        // 1. Quyển sách: Nhà Giả Kim
        list.add(new Book(
                "Nhà Giả Kim",
                "Paulo Coelho",
                "Khi bạn khao khát một điều gì đó, cả vũ trụ sẽ hợp lực giúp bạn đạt được điều đó. Đây là hành trình của chàng chăn cừu Santiago đi tìm kho báu của đời mình."
        ));

        // 2. Quyển sách: Đắc Nhân Tâm
        list.add(new Book(
                "Đắc Nhân Tâm",
                "Dale Carnegie",
                "Nguyên tắc đầu tiên là đừng bao giờ chỉ trích hay than phiền về người khác. Hãy thành thật khen ngợi và biết ơn những người xung quanh bạn."
        ));

        // 3. Quyển sách: Hạt Giống Tâm Hồn
        list.add(new Book(
                "Hạt Giống Tâm Hồn",
                "Nhiều tác giả",
                "Cuộc sống luôn có những thử thách nhưng cũng tràn đầy hy vọng. Hãy giữ vững niềm tin và lan tỏa tình yêu thương đến mọi người."
        ));

        // 4. Quyển sách: Mắt Biếc
        list.add(new Book(
                "Mắt Biếc",
                "Nguyễn Nhật Ánh",
                "Ngạn thầm yêu Hà Lan, cô bạn có đôi mắt biếc xinh đẹp. Câu chuyện tình dẫu buồn nhưng đầy chất thơ, gắn liền với làng Đo Đo và những kỷ niệm tuổi thơ."
        ));

        // 5. Quyển sách: Sapiens
        list.add(new Book(
                "Sapiens: Lược sử loài người",
                "Yuval Noah Harari",
                "Từ một loài động vật không mấy nổi bật ở Đông Phi, con người đã vươn lên trở thành kẻ thống trị hành tinh. Cuốn sách khám phá cách chúng ta tạo ra tôn giáo, quốc gia và tiền tệ."
        ));

        return list;
    }

    public static synchronized BookRepository getInstance() {
        if (instance == null) {
            instance = new BookRepository();
        }
        return instance;
    }

    public List<Book> getAllBooks() {
        return allBooks;
    }

    public List<Book> getHistoryBooks() {
        return historyBooks;
    }

    public void addToHistory(Book book) {
        // Xóa nếu đã tồn tại để đưa lên đầu danh sách
        historyBooks.removeIf(b -> b.getId().equals(book.getId()));
        historyBooks.add(0, book);
    }

    public List<Book> getFavoriteBooks() {
        return favoriteBooks;
    }

    public void toggleFavorite(Book book) {
        boolean exists = false;
        for (int i = 0; i < favoriteBooks.size(); i++) {
            if (favoriteBooks.get(i).getId().equals(book.getId())) {
                favoriteBooks.remove(i);
                exists = true;
                break;
            }
        }
        if (!exists) {
            favoriteBooks.add(book);
        }
    }

    public boolean isFavorite(Book book) {
        for (Book b : favoriteBooks) {
            if (b.getId().equals(book.getId())) return true;
        }
        return false;
    }
}