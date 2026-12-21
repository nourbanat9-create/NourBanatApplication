package banat.nour.nourbanatapplication.Model;

/**
 * كائن نموذج الكتاب (Book Model Class)
 * متوافق مع قاعدة بيانات Firebase Firestore.
 */
public class Book {

    private String bookId;    // المعرف الفريد للكتاب في Firestore
    private String title;     // عنوان الكتاب
    private String author;    // اسم الكاتب / المؤلف
    private String category;  // الفئة / التصنيف (مثل: روايات، علوم، تاريخ)
    private String type;      // نوع العرض (Swap / Borrow / Sale)
    private String status;    // حالة الكتاب (Available / Reserved / Completed)
    private String imageUrl;  // رابط صورة غلاف الكتاب
    private String ownerId;   // معرف صاحب الكتاب (User UID)

    /**
     * 1. المنشئ الفارغ (Empty Constructor)
     * مطلوب بواسطة Firebase Firestore لتحويل مستندات Firestore تلقائياً إلى كائن Java.
     */
    public Book() {
    }

    /**
     * 2. المنشئ الكامل (Parameterized Constructor)
     * يُستخدم لإنشاء كائن كتاب جديد بجميع بياناته.
     */
    public Book(String bookId, String title, String author, String category,
                String type, String status, String imageUrl, String ownerId) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.type = type;
        this.status = status;
        this.imageUrl = imageUrl;
        this.ownerId = ownerId;
    }

    // ========================================================
    // Getters and Setters (دوال القراءة والتعديل لكل خاصية)
    // ========================================================

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }
}
