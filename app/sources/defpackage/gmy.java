package defpackage;

import android.view.ViewTreeObserver;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gmy implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ EditText b;

    public gmy(EditText editText) {
        this.b = editText;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        if (z) {
            EditText editText = this.b;
            if (editText.isFocused()) {
                editText.post(new ovx(editText, (byte) 4));
            }
            editText.getViewTreeObserver().removeOnWindowFocusChangeListener(this);
        }
    }
}
