package com.example.exam_2;

import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return TabFragment.newInstance(position);
    }

    @Override
    public int getItemCount() {
        return 3;
    }

    public static class TabFragment extends Fragment {
        private static final String ARG_POS = "pos";

        public static TabFragment newInstance(int position) {
            TabFragment fragment = new TabFragment();
            Bundle args = new Bundle();
            args.putInt(ARG_POS, position);
            fragment.setArguments(args);
            return fragment;
        }

        @Nullable
        @Override
        public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
            View view = inflater.inflate(android.R.layout.simple_list_item_1, container, false);
            TextView textView = view.findViewById(android.R.id.text1);

            int position = getArguments() != null ? getArguments().getInt(ARG_POS) : 0;

            if (position == 0) {
                textView.setText(R.string.first_tab_content);
            } else if (position == 1) {
                textView.setText(R.string.second_tab_content);
            } else {
                textView.setText(R.string.third_tab_content);
            }

            textView.setGravity(Gravity.CENTER);
            textView.setTextSize(22);
            return view;
        }
    }
}