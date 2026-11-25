package defpackage;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class zid extends n2 {
    public final Callable d;

    public zid(egd egdVar, Callable callable) {
        super(egdVar);
        this.d = callable;
    }

    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        try {
            Object objCall = this.d.call();
            cn1.d0(objCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            Collection collection = (Collection) objCall;
            yid yidVar = new yid(xhxVar);
            yidVar.c = collection;
            this.c.o(yidVar);
        } catch (Throwable th) {
            hvo.K(th);
            laa.error(th, xhxVar);
        }
    }
}
