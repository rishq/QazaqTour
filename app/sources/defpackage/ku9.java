package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ku9 extends imy {
    public final /* synthetic */ mu9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku9(mu9 mu9Var, TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f = mu9Var;
    }

    @Override // defpackage.imy, defpackage.m7
    public final void d(View view, b8 b8Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = b8Var.a;
        super.d(view, b8Var);
        if (this.f.a.getEditText().getKeyListener() == null) {
            b8Var.h(Spinner.class.getName());
        }
        if (accessibilityNodeInfo.isShowingHintText()) {
            accessibilityNodeInfo.setHintText(null);
        }
    }

    @Override // defpackage.m7
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        super.e(view, accessibilityEvent);
        mu9 mu9Var = this.f;
        TextInputLayout textInputLayout = mu9Var.a;
        EditText editText = textInputLayout.getEditText();
        if (!(editText instanceof AutoCompleteTextView)) {
            k530.m("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            return;
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        if (accessibilityEvent.getEventType() == 1 && mu9Var.q.isEnabled() && textInputLayout.getEditText().getKeyListener() == null) {
            mu9Var.h(autoCompleteTextView);
            mu9Var.l = true;
            mu9Var.n = System.currentTimeMillis();
        }
    }
}
