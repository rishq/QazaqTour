package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x3v implements y3v {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Long e;
    public final String f;
    public final v3v g;

    public x3v(String str, String str2, String str3, String str4, Long l, String str5, v3v v3vVar) {
        d6e.z(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = l;
        this.f = str5;
        this.g = v3vVar;
    }

    @Override // defpackage.y3v
    public final String a() {
        return this.c;
    }

    @Override // defpackage.y3v
    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x3v)) {
            return false;
        }
        x3v x3vVar = (x3v) obj;
        return Intrinsics.f(this.a, x3vVar.a) && Intrinsics.f(this.b, x3vVar.b) && Intrinsics.f(this.c, x3vVar.c) && Intrinsics.f(this.d, x3vVar.d) && Intrinsics.f(this.e, x3vVar.e) && Intrinsics.f(this.f, x3vVar.f) && Intrinsics.f(this.g, x3vVar.g);
    }

    @Override // defpackage.y3v
    public final String getName() {
        return this.a;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        Long l = this.e;
        int iHashCode = (iA + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        v3v v3vVar = this.g;
        return iHashCode2 + (v3vVar != null ? v3vVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Trail(name=", this.a, ", highlightedName=", this.b, ", objectId=");
        rr4.B(sbW, this.c, ", subtext=", this.d, ", id=");
        h18.s(sbW, this.e, ", queryId=", this.f, ", reviewItem=");
        sbW.append(this.g);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ x3v(String str, String str2, String str3, String str4, Long l, v3v v3vVar) {
        this(str, str2, str3, str4, l, null, v3vVar);
    }
}
