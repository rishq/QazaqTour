package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class qs10 extends ss10 {
    public static final ps10 Companion = new ps10();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new ll10(26))};
    public final qzi b;

    public /* synthetic */ qs10(int i, qzi qziVar) {
        if (1 == (i & 1)) {
            this.b = qziVar;
        } else {
            waj.j0(i, 1, os10.a.getDescriptor());
            throw null;
        }
    }

    public final qzi a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qs10) && Intrinsics.f(this.b, ((qs10) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ByLoadConfig(loadConfig=" + this.b + ")";
    }

    public qs10(qzi qziVar) {
        qziVar.getClass();
        this.b = qziVar;
    }
}
