package com.readingday.app.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.google.android.material.color.MaterialColors;
import com.readingday.app.R;

/** 모든 화면에 글자 크기와 테마 설정을 적용 */
public class BaseActivity extends AppCompatActivity {
    private float appliedScale;

    @Override
    protected void attachBaseContext(Context base) {
        appliedScale = AppSettings.textScale(base);
        Configuration config = new Configuration(base.getResources().getConfiguration());
        config.fontScale *= appliedScale; // 휴대폰 글자 크기에 곱함
        super.attachBaseContext(base.createConfigurationContext(config));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppSettings.theme(this));
        getTheme().applyStyle(R.style.ThemeOverlay_ReadingDay_Warm, true);
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setBackgroundColor(MaterialColors.getColor(
                this, android.R.attr.colorBackground, 0));
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (appliedScale != AppSettings.textScale(this)) recreate();
    }
}
