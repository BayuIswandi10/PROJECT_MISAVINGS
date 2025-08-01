package jd.ac.astra.polytechnic.prg6_project_misavings_kel01;

import android.text.Editable;
import android.text.TextWatcher;

public abstract class SimpleTextWatcher implements TextWatcher {
    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        // Default implementation (can be overridden if needed)
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        // Default implementation (can be overridden if needed)
    }

    @Override
    public void afterTextChanged(Editable s) {
        // Default implementation (can be overridden if needed)
    }
}
