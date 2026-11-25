package defpackage;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j9a implements TextWatcher {
    public final EditText b;
    public i9a c;
    public boolean d = true;

    public j9a(EditText editText) {
        this.b = editText;
    }

    public static void a(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            r8a r8aVarA = r8a.a();
            if (editableText == null) {
                length = 0;
            } else {
                r8aVarA.getClass();
                length = editableText.length();
            }
            r8aVarA.g(0, length, 0, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Throwable {
        EditText editText = this.b;
        if (!editText.isInEditMode() && this.d && r8a.d() && i2 <= i3 && (charSequence instanceof Spannable)) {
            int iC = r8a.a().c();
            if (iC != 0) {
                if (iC == 1) {
                    r8a.a().g(i, i3 + i, 0, (Spannable) charSequence);
                    return;
                } else if (iC != 3) {
                    return;
                }
            }
            r8a r8aVarA = r8a.a();
            i9a i9aVar = this.c;
            if (i9aVar == null) {
                i9aVar = new i9a(editText);
                this.c = i9aVar;
            }
            r8aVarA.h(i9aVar);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
