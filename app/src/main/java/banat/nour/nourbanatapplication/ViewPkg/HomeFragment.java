package banat.nour.nourbanatapplication.ViewPkg;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import banat.nour.nourbanatapplication.databinding.FragmentHomeBinding;

/**
 * HomeFragment - Primary home screen for BookLoop.
 * Manages view binding, RecyclerView layout managers (horizontal & vertical), and user search/navigation events.
 */
public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;

    public HomeFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Initialize LayoutManagers for RecyclerViews
        setupRecyclerViews();

        // 2. Initialize Header & Search listeners
        setupSearchAndHeader();
    }

    private void setupRecyclerViews() {
        // Horizontal LayoutManager for Nearby Books
        LinearLayoutManager nearbyLayoutManager = new LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
        );
        binding.rvNearbyBooks.setLayoutManager(nearbyLayoutManager);

        // Vertical LayoutManager for Recent Books
        LinearLayoutManager recentLayoutManager = new LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.VERTICAL,
                false
        );
        binding.rvRecentBooks.setLayoutManager(recentLayoutManager);
    }

    private void setupSearchAndHeader() {
        binding.ibNotifications.setOnClickListener(v ->
                Toast.makeText(requireContext(), "No new notifications", Toast.LENGTH_SHORT).show()
        );

        binding.btnExploreFeatured.setOnClickListener(v ->
                Toast.makeText(requireContext(), "Exploring Book of the Month", Toast.LENGTH_SHORT).show()
        );

        binding.etSearchBooks.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Adapter filtering hook
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        binding.tvSeeAllNearby.setOnClickListener(v ->
                Toast.makeText(requireContext(), "View all Nearby Books", Toast.LENGTH_SHORT).show()
        );

        binding.tvSeeAllRecent.setOnClickListener(v ->
                Toast.makeText(requireContext(), "View all Recent Books", Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}