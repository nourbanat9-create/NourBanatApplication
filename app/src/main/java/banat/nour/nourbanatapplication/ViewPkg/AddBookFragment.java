package banat.nour.nourbanatapplication.ViewPkg;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import banat.nour.nourbanatapplication.Model.Book;
import banat.nour.nourbanatapplication.R;
import banat.nour.nourbanatapplication.ViewModel.BookViewModel;

/**
 * AddBookFragment - Step-by-step implementation for adding a new book to BookLoop.
 * Demonstrates input validation, FirebaseAuth user binding, and ViewModel/Firestore integration.
 */
public class AddBookFragment extends Fragment {

    // 1. Declare View variables
    private TextInputEditText etTitle;
    private TextInputEditText etAuthor;
    private TextInputEditText etCategory;
    private RadioGroup rgType;
    private RadioButton rbSwap;
    private RadioButton rbBorrow;
    private RadioButton rbSale;
    private MaterialButton btnSubmitBook;

    private BookViewModel bookViewModel;

    public AddBookFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        // Inflate fragment_add_book layout
        View view = inflater.inflate(R.layout.fragment_add_book, container, false);

        // 2. Bind XML views via findViewById
        etTitle = view.findViewById(R.id.etTitle);
        etAuthor = view.findViewById(R.id.etAuthor);
        etCategory = view.findViewById(R.id.etCategory);
        rgType = view.findViewById(R.id.rgType);
        rbSwap = view.findViewById(R.id.rbSwap);
        rbBorrow = view.findViewById(R.id.rbBorrow);
        rbSale = view.findViewById(R.id.rbSale);
        btnSubmitBook = view.findViewById(R.id.btnSubmitBook);

        // 3. Obtain BookViewModel
        bookViewModel = new ViewModelProvider(requireActivity()).get(BookViewModel.class);

        // 4. Set click listener for the submit button
        btnSubmitBook.setOnClickListener(v -> saveBookToFirestore());

        return view;
    }

    /**
     * Reads input fields, validates user data, creates a Book object,
     * and saves it into Firebase Firestore via BookViewM odel.
     */
    private void saveBookToFirestore() {
        String title = etTitle.getText() != null ? etTitle.getText().toString().trim() : "";
        String author = etAuthor.getText() != null ? etAuthor.getText().toString().trim() : "";
        String category = etCategory.getText() != null ? etCategory.getText().toString().trim() : "";

        // Validation Step 1: Ensure Book Title is not empty
        if (title.isEmpty()) {
            etTitle.setError("Book title is required");
            etTitle.requestFocus();
            return;
        }

        // Validation Step 2: Ensure Author Name is not empty
        if (author.isEmpty()) {
            etAuthor.setError("Author name is required");
            etAuthor.requestFocus();
            return;
        }

        // Validation Step 3: Determine offer type (Swap, Borrow, or Sale)
        String type = "Swap";
        if (rbBorrow.isChecked()) {
            type = "Borrow";
        } else if (rbSale.isChecked()) {
            type = "Sale";
        }

        // Step 4: Retrieve logged-in user's UID from FirebaseAuth
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        String ownerId = currentUser != null ? currentUser.getUid() : "anonymous_user";

        // Step 5: Instantiate new Book model object
        Book newBook = new Book(
                "",                             // bookId auto-generated in repository
                title,                          // Book Title
                author,                         // Author Name
                category.isEmpty() ? "General" : category, // Category
                type,                           // Offer Type (Swap / Borrow / Sale)
                "Available",                    // Default Status
                "",                             // Image URL placeholder
                ownerId                         // Current User UID
        );

        // Step 6: Save Book to Firebase Firestore using ViewModel
        bookViewModel.addBook(newBook, task -> {
            if (task.isSuccessful()) {
                Toast.makeText(requireContext(), "Book added successfully!", Toast.LENGTH_SHORT).show();
                // Pop fragment back to return to the previous screen
                requireActivity().getSupportFragmentManager().popBackStack();
            } else {
                Toast.makeText(requireContext(), "Failed to add book. Please try again.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}