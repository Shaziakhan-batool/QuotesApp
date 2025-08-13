package com.example.quotesapp;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

public class QuotesViewModelFactory implements ViewModelProvider.Factory {
    private QuotesRepository repository;

    public QuotesViewModelFactory(QuotesRepository repository) {
        this.repository = repository;
    }

    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(QuotesViewModel.class)) {
            return (T) new QuotesViewModel();
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}