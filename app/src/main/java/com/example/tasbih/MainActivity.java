package com.example.tasbih;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private int count = 0;
    private int totalCount = 0;
    private int dhikrIndex = 0;

    private final String[] adhkar = {
        "سبحان الله",
        "الحمد لله",
        "الله أكبر",
        "لا إله إلا الله",
        "أستغفر الله"
    };

    private TextView dhikrText;
    private TextView countText;
    private TextView totalText;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("tasbih_prefs", MODE_PRIVATE);
        count = prefs.getInt("count", 0);
        totalCount = prefs.getInt("totalCount", 0);
        dhikrIndex = prefs.getInt("dhikrIndex", 0);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackgroundColor(Color.parseColor("#0F172A"));
        root.setPadding(48, 80, 48, 60);

        TextView title = new TextView(this);
        title.setText("المسبحة الإلكترونية");
        title.setTextColor(Color.parseColor("#34D399"));
        title.setTextSize(26);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        totalText = new TextView(this);
        totalText.setTextColor(Color.parseColor("#94A3B8"));
        totalText.setTextSize(16);
        totalText.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams totalParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        totalParams.setMargins(0, 16, 0, 60);
        totalText.setLayoutParams(totalParams);
        root.addView(totalText);

        dhikrText = new TextView(this);
        dhikrText.setTextColor(Color.WHITE);
        dhikrText.setTextSize(30);
        dhikrText.setTypeface(null, Typeface.BOLD);
        dhikrText.setGravity(Gravity.CENTER);
        dhikrText.setPadding(40, 28, 40, 28);
        GradientDrawable dhikrBg = new GradientDrawable();
        dhikrBg.setColor(Color.parseColor("#1E293B"));
        dhikrBg.setCornerRadius(32);
        dhikrText.setBackground(dhikrBg);
        LinearLayout.LayoutParams dhikrParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        dhikrParams.setMargins(0, 0, 0, 60);
        dhikrText.setLayoutParams(dhikrParams);
        root.addView(dhikrText);

        Button countBtn = new Button(this);
        countBtn.setTextColor(Color.WHITE);
        countBtn.setTextSize(56);
        countBtn.setTypeface(null, Typeface.BOLD);
        GradientDrawable circleBg = new GradientDrawable();
        circleBg.setShape(GradientDrawable.OVAL);
        circleBg.setColor(Color.parseColor("#059669"));
        circleBg.setStroke(8, Color.parseColor("#34D399"));
        countBtn.setBackground(circleBg);
        int size = (int) (240 * getResources().getDisplayMetrics().density);
        LinearLayout.LayoutParams btnParams = new LinearLayout.LayoutParams(size, size);
        btnParams.setMargins(0, 20, 0, 60);
        countBtn.setLayoutParams(btnParams);
        countText = countBtn;
        root.addView(countBtn);

        LinearLayout controls = new LinearLayout(this);
        controls.setOrientation(LinearLayout.HORIZONTAL);
        controls.setGravity(Gravity.CENTER);

        Button nextDhikrBtn = createActionButton("تغيير الذكر", "#1E293B");
        Button resetBtn = createActionButton("تصفير", "#7F1D1D");

        LinearLayout.LayoutParams ctrlParams = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f
        );
        ctrlParams.setMargins(12, 0, 12, 0);
        nextDhikrBtn.setLayoutParams(ctrlParams);
        resetBtn.setLayoutParams(ctrlParams);

        controls.addView(nextDhikrBtn);
        controls.addView(resetBtn);
        root.addView(controls);

        updateUI();

        countBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY);
                count++;
                totalCount++;
                saveAndRefresh();
            }
        });

        nextDhikrBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dhikrIndex = (dhikrIndex + 1) % adhkar.length;
                count = 0;
                saveAndRefresh();
            }
        });

        resetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count = 0;
                saveAndRefresh();
            }
        });

        setContentView(root);
    }

    private Button createActionButton(String label, String hexColor) {
        Button btn = new Button(this);
        btn.setText(label);
        btn.setTextColor(Color.WHITE);
        btn.setTextSize(16);
        btn.setPadding(24, 28, 24, 28);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.parseColor(hexColor));
        bg.setCornerRadius(24);
        btn.setBackground(bg);
        return btn;
    }

    private void saveAndRefresh() {
        prefs.edit()
                .putInt("count", count)
                .putInt("totalCount", totalCount)
                .putInt("dhikrIndex", dhikrIndex)
                .apply();
        updateUI();
    }

    private void updateUI() {
        dhikrText.setText(adhkar[dhikrIndex]);
        countText.setText(String.valueOf(count));
        totalText.setText("المجموع الكلي: " + totalCount);
    }
}
