package com.example.myapplication;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class Fragment3 extends Fragment {

    private static final String ARG_USER_NAME = "arg_user_name";
    private String userName;
    private OnFragment3Listener listener;

    public interface OnFragment3Listener {
        void onConfirmationChanged(boolean isChecked);
    }

    public Fragment3() {
        // Required empty public constructor
    }

    public static Fragment3 newInstance(String userName) {
        Fragment3 fragment = new Fragment3();
        Bundle args = new Bundle();
        args.putString(ARG_USER_NAME, userName);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnFragment3Listener) {
            listener = (OnFragment3Listener) context;
        } else {
            throw new RuntimeException(context.toString() + " must implement OnFragment3Listener");
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            userName = getArguments().getString(ARG_USER_NAME, "");
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_3, container, false);

        TextView tvUserName = view.findViewById(R.id.tvUserName);
        CheckBox cbConfirm = view.findViewById(R.id.cbConfirm);
        Button btnFinish = view.findViewById(R.id.btnFinish);

        if (userName != null && !userName.trim().isEmpty()) {
            tvUserName.setText("Welcome, " + userName);
        } else {
            tvUserName.setText("Welcome");
        }

        btnFinish.setEnabled(false);
        btnFinish.setText("Continue");

        cbConfirm.setOnCheckedChangeListener((buttonView, isChecked) -> {
            btnFinish.setEnabled(isChecked);
            btnFinish.setText(isChecked ? "Finish" : "Continue");

            if (listener != null) {
                listener.onConfirmationChanged(isChecked);
            }
        });

        return view;
    }

    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }
}