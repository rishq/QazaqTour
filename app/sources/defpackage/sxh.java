package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sxh {
    public final ckl a;
    public final f5h b;

    public sxh(ckl cklVar, f5h f5hVar) {
        cklVar.getClass();
        this.a = cklVar;
        this.b = f5hVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sxh) {
            return Intrinsics.f(this.a, ((sxh) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
