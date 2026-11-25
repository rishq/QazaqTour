package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zel {
    public static final zel d = new zel(isg.H(new y2u[0]), false);
    public final tfg a;
    public final ouq b;
    public final boolean c;

    public zel(tfg tfgVar, ouq ouqVar, boolean z) {
        ouqVar.getClass();
        this.a = tfgVar;
        this.b = ouqVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zel)) {
            return false;
        }
        zel zelVar = (zel) obj;
        return Intrinsics.f(this.a, zelVar.a) && this.b == zelVar.b && this.c == zelVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MultiSegmentPolylineViewState(routes=");
        sb.append(this.a);
        sb.append(", variant=");
        sb.append(this.b);
        sb.append(", isMultiSegmentEnabled=");
        return u.m(")", sb, this.c);
    }

    public /* synthetic */ zel(tfg tfgVar, boolean z) {
        this(tfgVar, ouq.ROUTE_LINE, z);
    }
}
