package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tv20 extends WeakReference {
    public final win a;
    public final byte b;
    public Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public tv20(ek20 ek20Var, int i, win winVar, ReferenceQueue referenceQueue) {
        super(ek20Var, referenceQueue);
        this.b = i;
        this.a = winVar;
    }

    public final boolean a() {
        boolean z;
        Object obj = this.c;
        if (obj != null) {
            this.a.f(obj);
            z = true;
        } else {
            z = false;
        }
        this.c = null;
        return z;
    }
}
