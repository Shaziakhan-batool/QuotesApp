package com.example.quotesapp;

import android.content.Context;
import android.content.res.Resources;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Scanner;

public class QuotesRepository {
    private List<Quote> quotes;
    private static QuotesRepository instance;

    private QuotesRepository(Context context) {
        loadQuotesFromJson(context);
    }

    public static synchronized QuotesRepository getInstance(Context context) {
        if (instance == null) {
            instance = new QuotesRepository(context);
        }
        return instance;
    }

    private void loadQuotesFromJson(Context context) {
        try {
            Resources resources = context.getResources();
            InputStream inputStream = resources.openRawResource(R.raw.quotes);
            String json = new Scanner(inputStream).useDelimiter("\\A").next();

            Gson gson = new Gson();
            Type listType = new TypeToken<List<Quote>>(){}.getType();
            quotes = gson.fromJson(json, listType);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Quote> getQuotes() {
        return quotes;
    }

    public Quote getQuote(int index) {
        if (quotes != null && index >= 0 && index < quotes.size()) {
            return quotes.get(index);
        }
        return null;
    }

    public int getCount() {
        return quotes != null ? quotes.size() : 0;
    }
}