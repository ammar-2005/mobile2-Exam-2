package com.example.exam_2;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.PopupMenu;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.material.tabs.TabLayoutMediator;
import com.example.exam_2.databinding.ActivityModeBinding;

public class ModeActivity extends AppCompatActivity {

    private ActivityModeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityModeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        setupViewPagerAndTabs();
        setupPopupMenu();
        setupCustomBackNavigation();
    }

    private void setupViewPagerAndTabs() {
        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        binding.viewPager.setAdapter(adapter);

        final String[] tabTitles = {
                getString(R.string.tab_first),
                getString(R.string.tab_second),
                getString(R.string.tab_third)
        };

        new TabLayoutMediator(binding.tabLayout, binding.viewPager, (tab, position) -> 
                tab.setText(tabTitles[position])).attach();
    }

    private void setupPopupMenu() {
        binding.btnSetMode.setOnClickListener(view -> {
            PopupMenu popup = new PopupMenu(ModeActivity.this, view);
            popup.getMenu().add(0, 1, 0, R.string.mode_light);
            popup.getMenu().add(0, 2, 0, R.string.mode_night);
            popup.getMenu().add(0, 3, 0, R.string.mode_system);

            popup.setOnMenuItemClickListener(item -> {
                int itemId = item.getItemId();
                if (itemId == 1) {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                } else if (itemId == 2) {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                } else if (itemId == 3) {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
                }
                return true;
            });
            popup.show();
        });
    }

    private void setupCustomBackNavigation() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                int currentTab = binding.viewPager.getCurrentItem();
                if (currentTab > 0) {
                    binding.viewPager.setCurrentItem(0);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            getOnBackPressedDispatcher().onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}