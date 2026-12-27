package com.example.myapplication;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.myapplication.databinding.Fragment2Binding;

public class Fragment2 extends Fragment {

    private Fragment2Binding binding;
    private OnFragment2Listener listener;

    public interface OnFragment2Listener {
        void onContinueClicked(String userName);
    }

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    private String mParam1;
    private String mParam2;

    public Fragment2() {
        // Required empty public constructor
    }

    public static Fragment2 newInstance(String param1, String param2) {
        Fragment2 fragment = new Fragment2();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnFragment2Listener) {
            listener = (OnFragment2Listener) context;
        } else {
            throw new RuntimeException(context.toString() + " must implement OnFragment2Listener");
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = Fragment2Binding.inflate(inflater, container, false);

        if (mParam1 != null && !mParam1.trim().isEmpty()
                && binding.editText.getText().toString().trim().isEmpty()) {
            binding.editText.setText(mParam1.trim());
        }

        binding.btnContinue.setOnClickListener(v -> {
            String name = binding.editText.getText().toString().trim();
            String email = binding.etEmail.getText().toString().trim();

            int selectedId = binding.rgGender.getCheckedRadioButtonId();
            String gender = "";
            if (selectedId != -1) {
                RadioButton selectedRadio = binding.getRoot().findViewById(selectedId);
                if (selectedRadio != null) {
                    gender = selectedRadio.getText().toString();
                }
            }

            if (listener != null) {
                listener.onContinueClicked(name);
            }
        });

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }
}