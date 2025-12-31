package com.ridex.appride;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editMin, editMax;
    private TextView textResult;
    private AppCompatButton btnCopy, btnShare;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editMin = findViewById(R.id.editMin);
        editMax = findViewById(R.id.editMax);
        textResult = findViewById(R.id.textRangeResult);
        btnCopy = findViewById(R.id.btnCopyRange);
        btnShare = findViewById(R.id.btnShareRange);

        findViewById(R.id.btnCalculateRange)
                .setOnClickListener(v -> calculateRange());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        findViewById(R.id.btnResetRange)
                .setOnClickListener(v -> reset());
    }

    private void calculateRange() {
        String minStr = editMin.getText().toString().trim();
        String maxStr = editMax.getText().toString().trim();

        if (minStr.isEmpty() || maxStr.isEmpty()) {
            Toast.makeText(this, "Enter both values", Toast.LENGTH_SHORT).show();
            return;
        }

        double min = Double.parseDouble(minStr);
        double max = Double.parseDouble(maxStr);

        if (max < min) {
            Toast.makeText(this, "Max must be greater than Min", Toast.LENGTH_SHORT).show();
            return;
        }

        double range = max - min;
        double midpoint = (max + min) / 2.0;
        double halfRange = range / 2.0;

        DecimalFormat df = new DecimalFormat("#.##");

        resultText =
                "Range: " + df.format(range) + "\n" +
                        "Midpoint: " + df.format(midpoint) + "\n" +
                        "Half-range: " + df.format(halfRange);

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(
                ClipData.newPlainText("RangeCompare", resultText));
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(intent, "Share Result"));
    }

    private void reset() {
        editMin.setText("");
        editMax.setText("");
        textResult.setText("Range result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
        resultText = "";
    }
}
