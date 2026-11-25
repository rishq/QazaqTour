package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ygg implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ View c;

    public /* synthetic */ ygg(View view, byte b) {
        this.b = b;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        View view = this.c;
        switch (b) {
            case 0:
                view.requestFocus();
                break;
            default:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
        }
    }
}
