package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l6i {
    public final ysb a;
    public final boolean b;
    public final double c;

    public l6i(ysb ysbVar, boolean z, double d) {
        ysbVar.getClass();
        this.a = ysbVar;
        this.b = z;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l6i)) {
            return false;
        }
        l6i l6iVar = (l6i) obj;
        return Intrinsics.f(this.a, l6iVar.a) && this.b == l6iVar.b && n3l.g(this.c, l6iVar.c);
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        String strK = n3l.k(this.c);
        StringBuilder sb = new StringBuilder("LegacyTrailWithClosedStatusAndDistance(trail=");
        sb.append(this.a);
        sb.append(", isClosed=");
        sb.append(this.b);
        sb.append(", length=");
        return u.p(sb, strK, ")");
    }
}
