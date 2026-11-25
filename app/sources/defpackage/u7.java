package defpackage;

import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import com.google.android.material.internal.CheckableImageButton;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u7 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public final n030 b;

    public u7(n030 n030Var) {
        this.b = n030Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u7) {
            return this.b.equals(((u7) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        mu9 mu9Var = (mu9) this.b.b;
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) mu9Var.a.getEditText();
        if (autoCompleteTextView == null || autoCompleteTextView.getKeyListener() != null) {
            return;
        }
        CheckableImageButton checkableImageButton = mu9Var.c;
        int i = z ? 2 : 1;
        WeakHashMap weakHashMap = tj20.a;
        checkableImageButton.setImportantForAccessibility(i);
    }
}
