package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n6z {
    public final int a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;

    public n6z(int i, long j, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n6z)) {
            return false;
        }
        n6z n6zVar = (n6z) obj;
        return this.a == n6zVar.a && this.b == n6zVar.b && Intrinsics.f(this.c, n6zVar.c) && Intrinsics.f(this.d, n6zVar.d) && this.e.equals(n6zVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(fbu.a(u.b(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TopSightImageUrl(index=");
        sb.append(this.a);
        sb.append(", sightId=");
        sb.append(this.b);
        rr4.B(sb, ", name=", this.c, ", url=", this.d);
        return u.q(sb, ", cursor=", this.e, ")");
    }
}
