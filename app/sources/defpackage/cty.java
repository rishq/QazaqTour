package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cty {
    public final String a;
    public final long b;
    public final int c;

    public cty(int i, long j, String str) {
        str.getClass();
        this.a = str;
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cty)) {
            return false;
        }
        cty ctyVar = (cty) obj;
        return Intrinsics.f(this.a, ctyVar.a) && this.b == ctyVar.b && this.c == ctyVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + u.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "TilesetDisk(path=", this.a, ", sizeBytes=");
        sbT.append(", fileCount=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
