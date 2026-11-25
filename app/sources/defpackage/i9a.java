package defpackage;

import android.os.Handler;
import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class i9a extends o8a implements Runnable {
    public final WeakReference b;

    public i9a(EditText editText) {
        this.b = new WeakReference(editText);
    }

    @Override // defpackage.o8a
    public final void b() {
        Handler handler;
        EditText editText = (EditText) this.b.get();
        if (editText == null || (handler = editText.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j9a.a((EditText) this.b.get(), 1);
    }
}
