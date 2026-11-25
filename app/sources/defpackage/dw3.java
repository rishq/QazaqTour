package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dw3 {
    public final evd a;
    public final ckl b;

    static {
        ckl cklVar = vww.f;
        evd evdVar = evd.c;
        ta20.Y(cklVar);
    }

    public dw3(evd evdVar, ckl cklVar) {
        evdVar.getClass();
        this.a = evdVar;
        this.b = cklVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dw3)) {
            return false;
        }
        dw3 dw3Var = (dw3) obj;
        return Intrinsics.f(this.a, dw3Var.a) && this.b.equals(dw3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 527) * 961);
    }

    public final String toString() {
        return c.r(this.a.a.a, CoreConstants.DOT, '/') + "/" + this.b;
    }
}
