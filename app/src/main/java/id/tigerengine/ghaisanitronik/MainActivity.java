package id.tigerengine.ghaisanitronik;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText inputDateDayFinder;
    private CardView resultCard;
    private TextView textDayNameResult;
    private Button btnFindDay, btnCopy, btnShare, btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputDateDayFinder = findViewById(R.id.inputDateDayFinder);
        resultCard = findViewById(R.id.resultCardDayFinder);
        textDayNameResult = findViewById(R.id.textDayNameResult);
        btnFindDay = findViewById(R.id.btnFindDay);
        btnCopy = findViewById(R.id.btnCopyDayFinder);
        btnShare = findViewById(R.id.btnShareDayFinder);
        btnReset = findViewById(R.id.btnResetDayFinder);

        btnFindDay.setOnClickListener(view -> {
            String dateStr = inputDateDayFinder.getText().toString().trim();
            if (TextUtils.isEmpty(dateStr)) {
                inputDateDayFinder.setError("Please enter a date!");
                return;
            }
            String dayName = getDayName(dateStr);
            if (dayName == null) {
                inputDateDayFinder.setError("Invalid date! Use YYYY-MM-DD");
                resultCard.setVisibility(View.GONE);
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
                return;
            }
            textDayNameResult.setText("Day: " + dayName);
            resultCard.setVisibility(View.VISIBLE);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        });

        btnReset.setOnClickListener(view -> {
            inputDateDayFinder.setText("");
            resultCard.setVisibility(View.GONE);
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        });

        btnCopy.setOnClickListener(view -> {
            String result = textDayNameResult.getText().toString();
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("DayFinder Result", result);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(MainActivity.this, "Copied!", Toast.LENGTH_SHORT).show();
        });

        btnShare.setOnClickListener(view -> {
            String result = textDayNameResult.getText().toString();
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, result);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        });
    }

    // Returns day name for YYYY-MM-DD date or null if invalid
    private String getDayName(String dateStr) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        try {
            Date date = sdf.parse(dateStr);
            SimpleDateFormat dayFormat = new SimpleDateFormat("EEEE", Locale.US);
            return dayFormat.format(date);
        } catch (ParseException | NullPointerException e) {
            return null;
        }
    }
}