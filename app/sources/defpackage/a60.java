package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a60 {
    public final String a;
    public final z50 b;
    public final long c;

    public a60(String str, z50 z50Var, long j) {
        str.getClass();
        z50Var.getClass();
        this.a = str;
        this.b = z50Var;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a60)) {
            return false;
        }
        a60 a60Var = (a60) obj;
        return Intrinsics.f(this.a, a60Var.a) && this.b == a60Var.b && b40.c.m32equalsimpl0(this.c, a60Var.c);
    }

    public final int hashCode() {
        return b40.c.m33hashCodeimpl(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String strA = c60.a(this.a);
        String strM34toStringimpl = b40.c.m34toStringimpl(this.c);
        StringBuilder sb = new StringBuilder("QazaqTourMapLayerDownload(layerUid=");
        sb.append(strA);
        sb.append(", downloadStatus=");
        sb.append(this.b);
        sb.append(", mapLocalId=");
        return u.p(sb, strM34toStringimpl, ")");
    }
}
