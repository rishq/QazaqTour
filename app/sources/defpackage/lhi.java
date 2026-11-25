package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lhi implements nhi {
    public final String a;
    public final String b;
    public final tfg c;

    public lhi(tfg tfgVar, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = tfgVar;
    }

    @Override // defpackage.nhi
    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lhi)) {
            return false;
        }
        lhi lhiVar = (lhi) obj;
        return Intrinsics.f(this.a, lhiVar.a) && Intrinsics.f(this.b, lhiVar.b) && this.c.equals(lhiVar.c);
    }

    @Override // defpackage.nhi
    public final String getTitle() {
        return this.a;
    }

    public final int hashCode() {
        return this.c.b.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("LowCellConnectivity(title=", this.a, ", subtitle=", this.b, ", trailIds=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
