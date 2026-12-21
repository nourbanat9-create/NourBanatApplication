package banat.nour.nourbanatapplication.repositories;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

import banat.nour.nourbanatapplication.Model.Book;

/**
 * مستودع الكتب (BookRepository)
 * الطبقة المسؤولة عن التعامل المباشر مع مجموعة "books" في Firebase Firestore في الوقت اللحظي (Real-time).
 */
public class BookRepository {

    private final FirebaseFirestore db;
    private final CollectionReference booksRef;
    private final MutableLiveData<List<Book>> booksLiveData;

    public BookRepository() {
        // 1. تهيئة Firebase Firestore والمستند المطلوب
        db = FirebaseFirestore.getInstance();
        booksRef = db.collection("books");
        booksLiveData = new MutableLiveData<>();
    }

    /**
     * جلب قائمة الكتب من Firebase Firestore بشكل لحظي وتحديث LiveData تلقائياً
     *
     * @return LiveData ينشر القائمة المحدثة
     */
    public LiveData<List<Book>> getBooksLiveData() {
        // الاستماع المستمر والتلقائي للتغيرات في مجموعة الكتب
        booksRef.addSnapshotListener((snapshot, error) -> {
            if (error != null) {
                booksLiveData.postValue(null);
                return;
            }

            if (snapshot != null) {
                List<Book> bookList = new ArrayList<>();
                for (DocumentSnapshot doc : snapshot.getDocuments()) {
                    Book book = doc.toObject(Book.class);
                    if (book != null) {
                        book.setBookId(doc.getId());
                        bookList.add(book);
                    }
                }
                booksLiveData.postValue(bookList);
            }
        });

        return booksLiveData;
    }

    /**
     * إضافة كتاب جديد إلى Firestore
     *
     * @param book     كائن الكتاب المراد حفظه
     * @param listener مستمع لمعرفة نتيجة العملية
     */
    public void addBook(Book book, OnCompleteListener<Void> listener) {
        String docId = booksRef.document().getId();
        if (book.getBookId() == null || book.getBookId().isEmpty()) {
            book.setBookId(docId);
        }
        booksRef.document(book.getBookId()).set(book).addOnCompleteListener(listener);
    }
}
