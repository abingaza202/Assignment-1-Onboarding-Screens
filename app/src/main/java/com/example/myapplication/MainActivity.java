package com.example.myapplication;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;

import com.example.myapplication.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity
        implements Fragment2.OnFragment2Listener, Fragment3.OnFragment3Listener {

    private ActivityMainBinding binding;
    private int currentFragment = 1;
    private String userName = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Fragment1 fragment1 = Fragment1.newInstance(null, null);

        getSupportFragmentManager()
                .beginTransaction()
                .add(R.id.fragment_container, fragment1)
                .commit();

        binding.buttonContinue.setOnClickListener(view -> {
            if (currentFragment == 1) {
                openFragment2();
            }
        });
    }

    private void openFragment2() {
        Fragment2 fragment2 = Fragment2.newInstance(userName, null);
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment2);
        transaction.addToBackStack(null);
        transaction.commit();

        currentFragment = 2;
        binding.buttonContinue.setVisibility(View.GONE);
    }

    @Override
    public void onContinueClicked(String name) {
        this.userName = name != null ? name.trim() : "";

        Fragment3 fragment3 = Fragment3.newInstance(this.userName);
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment3);
        transaction.addToBackStack(null);
        transaction.commit();

        currentFragment = 3;
        binding.buttonContinue.setVisibility(View.GONE);
    }

    @Override
    public void onConfirmationChanged(boolean isChecked) {
        // تم التعامل مع حالة الـ CheckBox والزر داخل Fragment3 عبر الواجهة أيضاً
    }

    public void setUserName(String name) {
        this.userName = name;
    }

    public String getUserName() {
        return userName;
    }
}