package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qdp {
    public static final qdp c = new qdp(0, "");
    public final long a;
    public final String b;

    public qdp(long j, String str) {
        str.getClass();
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qdp) {
            qdp qdpVar = (qdp) obj;
            if (this.a == qdpVar.a && Intrinsics.f(this.b, qdpVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u.k("TopSight(id=", pjf.W(this.a), ", name=", mbj.q0(this.b), ")");
    }
}
