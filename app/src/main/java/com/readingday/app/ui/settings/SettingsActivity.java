package com.readingday.app.ui.settings;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatDelegate;

import com.readingday.app.R;
import com.readingday.app.ui.AppSettings;
import com.readingday.app.ui.BaseActivity;

public class SettingsActivity extends BaseActivity {
    private static final int[] SIZE_IDS = {R.id.sizeSmall, R.id.sizeNormal, R.id.sizeLarge};
    private static final float[] SIZES = {0.85f, 1f, 1.2f};
    private static final int[] THEME_IDS = {R.id.themeLight, R.id.themeDark, R.id.themeSystem};
    private static final int[] THEMES = {AppCompatDelegate.MODE_NIGHT_NO,
            AppCompatDelegate.MODE_NIGHT_YES, AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        findViewById(R.id.backButton).setOnClickListener(v -> finish());

        RadioGroup size = findViewById(R.id.sizeGroup);
        for (int i = 0; i < SIZES.length; i++) {
            if (SIZES[i] == AppSettings.textScale(this)) size.check(SIZE_IDS[i]);
        }
        size.setOnCheckedChangeListener((group, id) -> {
            for (int i = 0; i < SIZE_IDS.length; i++) {
                if (SIZE_IDS[i] == id) AppSettings.setTextScale(this, SIZES[i]);
            }
            recreate();
        });

        RadioGroup theme = findViewById(R.id.themeGroup);
        for (int i = 0; i < THEMES.length; i++) {
            if (THEMES[i] == AppSettings.theme(this)) theme.check(THEME_IDS[i]);
        }
        theme.setOnCheckedChangeListener((group, id) -> {
            for (int i = 0; i < THEME_IDS.length; i++) {
                if (THEME_IDS[i] == id) AppSettings.setTheme(this, THEMES[i]);
            }
        });

        findViewById(R.id.emailButton).setOnClickListener(v ->
                open(new Intent(Intent.ACTION_SENDTO, Uri.parse(
                        "mailto:vicshootingstar@gmail.com?subject=ReadingDay%20Feedback"))));
        findViewById(R.id.githubButton).setOnClickListener(v ->
                open(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://github.com/kim-ys-1/ReadingDay"))));

        try {
            String version = getPackageManager()
                    .getPackageInfo(getPackageName(), 0).versionName;
            ((TextView) findViewById(R.id.version)).setText("앱 버전 " + version);
        } catch (PackageManager.NameNotFoundException ignored) {
            // 자기 패키지라 발생하지 않음
        }
    }

    private void open(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "열 수 있는 앱이 없어요.", Toast.LENGTH_SHORT).show();
        }
    }
}
