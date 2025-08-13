package com.example.quotesapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ShareCompat;
import androidx.lifecycle.ViewModelProvider;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private QuotesViewModel quotesViewModel;
    private TextView quoteText, quoteAuthor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        quoteText = findViewById(R.id.quoteText);
        quoteAuthor = findViewById(R.id.quoteAuthor);

        // Get repository instance
        QuotesRepository repository = QuotesRepository.getInstance(this);

        // Initialize ViewModel with Factory
        QuotesViewModelFactory factory = new QuotesViewModelFactory(repository);
        quotesViewModel = new ViewModelProvider(this, factory).get(QuotesViewModel.class);
        quotesViewModel.init(repository);

        // Observe LiveData
        quotesViewModel.getCurrentQuote().observe(this, quote -> {
            if (quote != null) {
                quoteText.setText(quote.getText());
                quoteAuthor.setText(quote.getAuthor());
            }
        });

        // Set click listeners
        findViewById(R.id.previousButton).setOnClickListener(v -> quotesViewModel.previousQuote());
        findViewById(R.id.nextButton).setOnClickListener(v -> quotesViewModel.nextQuote());
        findViewById(R.id.shareButton).setOnClickListener(v -> shareQuote());
    }

    private void shareQuote() {
        String shareText = quotesViewModel.getShareableQuoteText();
        if (!shareText.isEmpty()) {
            ShareCompat.IntentBuilder.from(this)
                    .setType("text/plain")
                    .setText(shareText)
                    .setChooserTitle("Share quote via")
                    .startChooser();
        } else {
            Toast.makeText(this, "No quote to share", Toast.LENGTH_SHORT).show();
        }
    }
}