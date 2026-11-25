package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u3v implements y3v {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Long e;
    public final String f;
    public final cpb g;

    public u3v(String str, String str2, String str3, String str4, Long l, String str5, cpb cpbVar) {
        d6e.z(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = l;
        this.f = str5;
        this.g = cpbVar;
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
        if (!(obj instanceof u3v)) {
            return false;
        }
        u3v u3vVar = (u3v) obj;
        return Intrinsics.f(this.a, u3vVar.a) && Intrinsics.f(this.b, u3vVar.b) && Intrinsics.f(this.c, u3vVar.c) && Intrinsics.f(this.d, u3vVar.d) && Intrinsics.f(this.e, u3vVar.e) && Intrinsics.f(this.f, u3vVar.f) && this.g == u3vVar.g;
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
        cpb cpbVar = this.g;
        return iHashCode2 + (cpbVar != null ? cpbVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Poi(name=", this.a, ", highlightedName=", this.b, ", objectId=");
        rr4.B(sbW, this.c, ", subtext=", this.d, ", id=");
        h18.s(sbW, this.e, ", queryId=", this.f, ", subType=");
        sbW.append(this.g);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ u3v(String str, String str2, String str3, String str4, Long l, cpb cpbVar) {
        this(str, str2, str3, str4, l, null, cpbVar);
    }
}
