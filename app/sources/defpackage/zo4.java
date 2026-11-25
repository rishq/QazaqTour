package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zo4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kba b;

    public /* synthetic */ zo4(kba kbaVar, byte b) {
        this.a = b;
        this.b = kbaVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        byte b = this.a;
        kba kbaVar = this.b;
        switch (b) {
            case 0:
                EditText editText = textInputLayout.getEditText();
                dp4 dp4Var = (dp4) kbaVar;
                textInputLayout.setEndIconVisible(dp4Var.e());
                yo4 yo4Var = dp4Var.f;
                editText.setOnFocusChangeListener(yo4Var);
                dp4Var.c.setOnFocusChangeListener(yo4Var);
                xo4 xo4Var = dp4Var.e;
                editText.removeTextChangedListener(xo4Var);
                editText.addTextChangedListener(xo4Var);
                break;
            case 1:
                EditText editText2 = textInputLayout.getEditText();
                if (!(editText2 instanceof AutoCompleteTextView)) {
                    k530.m("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
                } else {
                    AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText2;
                    mu9 mu9Var = (mu9) kbaVar;
                    ju9 ju9Var = mu9Var.e;
                    int boxBackgroundMode = mu9Var.a.getBoxBackgroundMode();
                    if (boxBackgroundMode == 2) {
                        autoCompleteTextView.setDropDownBackgroundDrawable(mu9Var.p);
                    } else if (boxBackgroundMode == 1) {
                        autoCompleteTextView.setDropDownBackgroundDrawable(mu9Var.o);
                    }
                    mu9Var.d(autoCompleteTextView);
                    autoCompleteTextView.setOnTouchListener(new lu9(mu9Var, autoCompleteTextView));
                    autoCompleteTextView.setOnFocusChangeListener(mu9Var.f);
                    autoCompleteTextView.setOnDismissListener(new iu9(mu9Var));
                    autoCompleteTextView.setThreshold(0);
                    autoCompleteTextView.removeTextChangedListener(ju9Var);
                    autoCompleteTextView.addTextChangedListener(ju9Var);
                    textInputLayout.setEndIconCheckable(true);
                    textInputLayout.setErrorIconDrawable((Drawable) null);
                    if (autoCompleteTextView.getKeyListener() == null && mu9Var.q.isTouchExplorationEnabled()) {
                        CheckableImageButton checkableImageButton = mu9Var.c;
                        WeakHashMap weakHashMap = tj20.a;
                        checkableImageButton.setImportantForAccessibility(2);
                    }
                    textInputLayout.setTextInputAccessibilityDelegate(mu9Var.g);
                    textInputLayout.setEndIconVisible(true);
                }
                break;
            default:
                EditText editText3 = textInputLayout.getEditText();
                kqp kqpVar = (kqp) kbaVar;
                kqpVar.c.setChecked(true ^ kqpVar.d());
                ju9 ju9Var2 = kqpVar.e;
                editText3.removeTextChangedListener(ju9Var2);
                editText3.addTextChangedListener(ju9Var2);
                break;
        }
    }
}
