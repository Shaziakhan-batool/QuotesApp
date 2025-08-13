package com.example.quotesapp;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class QuotesViewModel extends ViewModel {
    private MutableLiveData<Quote> currentQuote = new MutableLiveData<>();
    private QuotesRepository repository;
    private int currentIndex = 0;

    public void init(QuotesRepository repository) {
        this.repository = repository;
        loadQuote(currentIndex);
    }

    public LiveData<Quote> getCurrentQuote() {
        return currentQuote;
    }

    public String getShareableQuoteText() {
        Quote quote = currentQuote.getValue();
        if (quote != null) {
            return "\"" + quote.getText() + "\" - " + quote.getAuthor();
        }
        return "";
    }

    public void loadQuote(int index) {
        if (repository != null && repository.getCount() > 0) {
            currentIndex = index % repository.getCount();
            currentQuote.setValue(repository.getQuote(currentIndex));
        }
    }

    public void nextQuote() {
        loadQuote(currentIndex + 1);
    }

    public void previousQuote() {
        loadQuote(currentIndex - 1);
    }
}