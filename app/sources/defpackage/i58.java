package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i58 {
    public final long a;
    public final int b;
    public final long c;
    public final String d;
    public final float e;

    public i58(long j, int i, long j2, String str, float f) {
        str.getClass();
        this.a = j;
        this.b = i;
        this.c = j2;
        this.d = str;
        this.e = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i58)) {
            return false;
        }
        i58 i58Var = (i58) obj;
        return this.a == i58Var.a && this.b == i58Var.b && this.c == i58Var.c && Intrinsics.f(this.d, i58Var.d) && Float.compare(this.e, i58Var.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + fbu.a(u.b(d6e.a(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.a, "LayerDownloadWithFraction(id=", ", downloadStatus=", this.b);
        u.B(this.c, ", mapLocalId=", ", layerUid=", sbN);
        sbN.append(this.d);
        sbN.append(", fraction=");
        sbN.append(this.e);
        sbN.append(")");
        return sbN.toString();
    }
}
