package defpackage;

import android.text.Editable;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ju9 extends npy {
    public final /* synthetic */ byte b;
    public final /* synthetic */ kba c;

    public /* synthetic */ ju9(kba kbaVar, byte b) {
        this.b = b;
        this.c = kbaVar;
    }

    @Override // defpackage.npy, android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        switch (this.b) {
            case 0:
                mu9 mu9Var = (mu9) this.c;
                EditText editText = mu9Var.a.getEditText();
                if (!(editText instanceof AutoCompleteTextView)) {
                    k530.m("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
                } else {
                    AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
                    if (mu9Var.q.isTouchExplorationEnabled() && autoCompleteTextView.getKeyListener() != null && !mu9Var.c.hasFocus()) {
                        autoCompleteTextView.dismissDropDown();
                    }
                    autoCompleteTextView.post(new a6e(this, autoCompleteTextView, false, (byte) 5));
                }
                break;
        }
    }

    @Override // defpackage.npy, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.b) {
            case 1:
                kqp kqpVar = (kqp) this.c;
                kqpVar.c.setChecked(!kqpVar.d());
                break;
        }
    }
}
