package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class fci {
    public static final eci Companion = new eci();
    public static final xvh[] d = {null, myh.a(f2i.PUBLICATION, new alg(26)), null};
    public final boolean a;
    public final kuq b;
    public final String c;

    public /* synthetic */ fci(int i, boolean z, kuq kuqVar, String str) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, dci.a.getDescriptor());
            throw null;
        }
        this.a = z;
        this.b = kuqVar;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fci)) {
            return false;
        }
        fci fciVar = (fci) obj;
        return this.a == fciVar.a && this.b == fciVar.b && Intrinsics.f(this.c, fciVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineSegmentDraft(isFreeDraw=");
        sb.append(this.a);
        sb.append(", formatId=");
        sb.append(this.b);
        sb.append(", encodedPolyline=");
        return u.p(sb, this.c, ")");
    }

    public fci(boolean z, kuq kuqVar, String str) {
        kuqVar.getClass();
        this.a = z;
        this.b = kuqVar;
        this.c = str;
    }
}
