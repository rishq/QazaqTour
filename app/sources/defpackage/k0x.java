package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k0x {
    public final long a;
    public final String b;
    public final n6p c;
    public final List d;
    public final boolean e;
    public final int f;

    public k0x(long j, String str, n6p n6pVar, List list, boolean z, int i) {
        str.getClass();
        list.getClass();
        this.a = j;
        this.b = str;
        this.c = n6pVar;
        this.d = list;
        this.e = z;
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0x)) {
            return false;
        }
        k0x k0xVar = (k0x) obj;
        return s30.a(this.a, k0xVar.a) && Intrinsics.f(this.b, k0xVar.b) && this.c.equals(k0xVar.c) && Intrinsics.f(this.d, k0xVar.d) && this.e == k0xVar.e && this.f == k0xVar.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + jg3.b(fbu.b((this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("StampBookItem(parkId=", s30.b(this.a), ", parkName=", this.b, ", parkAssetIdentifier=");
        sbW.append(this.c);
        sbW.append(", activityMapIds=");
        sbW.append(this.d);
        sbW.append(", visited=");
        sbW.append(this.e);
        sbW.append(", shareAssetOrder=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
