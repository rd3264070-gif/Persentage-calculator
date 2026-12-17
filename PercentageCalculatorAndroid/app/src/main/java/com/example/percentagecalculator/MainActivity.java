package com.example.percentagecalculator;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.*;

public class MainActivity extends Activity {
    static { System.loadLibrary("percentage"); }
    private native double calculatePercentage(double obtained, double maximum);

    private final int navy = Color.rgb(10, 18, 38);
    private final int panel = Color.rgb(20, 32, 58);
    private final int cyan = Color.rgb(42, 210, 225);
    private EditText obtainedInput, maximumInput;
    private TextView result;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showSplash();
        new Handler().postDelayed(this::showCalculator, 3000);
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(radius);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private void showSplash() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(28, 28, 28, 28);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(8, 18, 45), Color.rgb(12, 65, 105)}));
        TextView logo = text("％", 76, cyan, true);
        logo.setGravity(Gravity.CENTER);
        root.addView(logo);
        TextView title = text("WELCOME TO", 18, Color.WHITE, true);
        title.setGravity(Gravity.CENTER);
        root.addView(title);
        TextView name = text("PERCENTAGE\nCALCULATOR", 30, cyan, true);
        name.setGravity(Gravity.CENTER);
        name.setPadding(0, 12, 0, 24);
        root.addView(name);
        ProgressBar progress = new ProgressBar(this);
        root.addView(progress);
        TextView loading = text("Preparing your calculator...", 14, Color.LTGRAY, false);
        loading.setPadding(0, 18, 0, 0);
        root.addView(loading);
        setContentView(root);
    }

    private void showCalculator() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 30, 24, 24);
        root.setBackgroundColor(navy);
        scroll.addView(root);

        TextView heading = text("PERCENTAGE\nCALCULATOR", 28, Color.WHITE, true);
        root.addView(heading);
        TextView subtitle = text("A simple, smart way to calculate your score", 14, Color.LTGRAY, false);
        subtitle.setPadding(0, 8, 0, 26);
        root.addView(subtitle);

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(20, 22, 20, 22);
        card.setBackground(shape(panel, 28));
        root.addView(card);

        card.addView(text("OBTAINED MARKS", 13, cyan, true));
        obtainedInput = input("Enter your obtained marks");
        card.addView(obtainedInput);

        TextView gap = text("MAXIMUM MARKS", 13, cyan, true);
        gap.setPadding(0, 20, 0, 0);
        card.addView(gap);
        maximumInput = input("Enter maximum marks");
        card.addView(maximumInput);

        Button calculate = button("CALCULATE PERCENTAGE", cyan, navy);
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, 56);
        bp.topMargin = 24;
        card.addView(calculate, bp);

        result = text("Your result will appear here", 19, Color.WHITE, true);
        result.setGravity(Gravity.CENTER);
        result.setPadding(12, 26, 12, 26);
        result.setBackground(shape(Color.rgb(12, 48, 72), 20));
        LinearLayout.LayoutParams rp = new LinearLayout.LayoutParams(-1, -2);
        rp.topMargin = 20;
        card.addView(result, rp);

        Button clear = button("CLEAR", Color.rgb(48, 65, 91), Color.WHITE);
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1, 52);
        cp.topMargin = 14;
        card.addView(clear, cp);
        clear.setOnClickListener(v -> {
            obtainedInput.setText("");
            maximumInput.setText("");
            result.setText("Your result will appear here");
        });
        calculate.setOnClickListener(v -> calculate());
        TextView footer = text("PERCENTAGE CALCULATOR  •  VERSION 1.0", 11, Color.LTGRAY, false);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 26, 0, 0);
        root.addView(footer);
        setContentView(scroll);
    }

    private EditText input(String hint) {
        EditText e = new EditText(this);
        e.setSingleLine(true);
        e.setTextSize(17);
        e.setTextColor(Color.WHITE);
        e.setHintTextColor(Color.GRAY);
        e.setHint(hint);
        e.setInputType(8194);
        e.setPadding(16, 12, 16, 12);
        e.setBackground(shape(Color.rgb(31, 47, 75), 16));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, 56);
        p.topMargin = 10;
        e.setLayoutParams(p);
        return e;
    }

    private Button button(String label, int bg, int fg) {
        Button b = new Button(this);
        b.setText(label); b.setTextColor(fg);
        b.setTextSize(14); b.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        b.setBackground(shape(bg, 18));
        return b;
    }

    private void calculate() {
        String a = obtainedInput.getText().toString().trim();
        String b = maximumInput.getText().toString().trim();
        if (a.isEmpty() || b.isEmpty()) {
            result.setText("Please enter both marks.");
            return;
        }
        try {
            double obtained = Double.parseDouble(a);
            double maximum = Double.parseDouble(b);
            if (maximum <= 0 || obtained < 0 || obtained > maximum) {
                result.setText("Invalid marks. Check your values.");
                return;
            }
            double percentage = calculatePercentage(obtained, maximum);
            result.setText(String.format(java.util.Locale.US, "YOUR PERCENTAGE\n%.2f%%", percentage));
        } catch (NumberFormatException ex) {
            result.setText("Please enter valid numbers.");
        }
    }
}
