package banat.nour.nourbanatapplication.ViewModel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.google.android.gms.tasks.OnCompleteListener;

import java.util.List;

import banat.nour.nourbanatapplication.Model.Book;
import banat.nour.nourbanatapplication.repositories.BookRepository;

/**
 * BookViewModel Class
 * Connects the BookRepository to the UI and holds LiveData for the list of books.
 */
public class BookViewModel extends AndroidViewModel {

    private final BookRepository repository;
    private final LiveData<List<Book>> booksLiveData;

    public BookViewModel(@NonNull Application application) {
        super(application);
        // Initialize the repository and retrieve the real-time books LiveData
        repository = new BookRepository();
        booksLiveData = repository.getBooksLiveData();
    }

    /**
     * Exposes LiveData list of books for UI observation in Activity/Fragment.
     *
     * @return LiveData containing list of books.
     */
    public LiveData<List<Book>> getBooks() {
        return booksLiveData;
    }

    /**
     * Adds a new book by delegating the call to BookRepository.
     */
    public void addBook(Book book, OnCompleteListener<Void> listener) {
        repository.addBook(book, listener);
    }
}
