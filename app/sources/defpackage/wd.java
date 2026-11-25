package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wd extends WeakReference {
    public final wgh a;
    public final boolean b;
    public iat c;

    public wd(wgh wghVar, moa moaVar, ReferenceQueue referenceQueue) {
        super(moaVar, referenceQueue);
        mcj.I(wghVar, "Argument must not be null");
        this.a = wghVar;
        boolean z = moaVar.b;
        this.c = null;
        this.b = z;
    }
}
