package defpackage;

import android.os.Build;
import android.view.inputmethod.EditorInfo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nng {
    public final z5i a;
    public final hw b;
    public final Object c = new Object();
    public final cil d = new cil(new wv20[16]);
    public boolean e;

    public nng(z5i z5iVar, hw hwVar) {
        this.a = z5iVar;
        this.b = hwVar;
    }

    public final ven a(EditorInfo editorInfo) {
        synchronized (this.c) {
            if (this.e) {
                return null;
            }
            rgs rgsVarA = this.a.a(editorInfo);
            mng mngVar = new mng(this, (byte) 0);
            ven wenVar = Build.VERSION.SDK_INT >= 34 ? new wen(rgsVarA, mngVar) : new ven(rgsVarA, mngVar);
            this.d.c(new wv20(wenVar));
            return wenVar;
        }
    }

    public final boolean b() {
        return !this.e;
    }
}
