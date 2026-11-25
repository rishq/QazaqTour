package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wqo implements xqo {
    public final String a;
    public final String b;
    public final bpy c;
    public final double d;
    public final int e;

    public wqo(String str, String str2, bpy bpyVar, double d, int i) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = bpyVar;
        this.d = d;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wqo)) {
            return false;
        }
        wqo wqoVar = (wqo) obj;
        return Intrinsics.f(this.a, wqoVar.a) && this.b.equals(wqoVar.b) && this.c.equals(wqoVar.c) && Double.compare(this.d, wqoVar.d) == 0 && this.e == wqoVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + jg3.a(this.d, d6e.a(this.c.a, fbu.a(this.a.hashCode() * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Ready(trailName=", this.a, ", address=", this.b, ", difficulty=");
        sbW.append(this.c);
        sbW.append(", averageRating=");
        sbW.append(this.d);
        sbW.append(", ratingCount=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
