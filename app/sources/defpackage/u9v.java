package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u9v extends w9v {
    public final String a;
    public final String b;
    public final c9e c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final boolean h;

    public u9v(String str, String str2, c9e c9eVar, String str3, String str4, String str5, String str6, boolean z) {
        str2.getClass();
        str6.getClass();
        this.a = str;
        this.b = str2;
        this.c = c9eVar;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = z;
    }

    @Override // defpackage.w9v
    public final String a() {
        return this.b;
    }

    @Override // defpackage.w9v
    public final c9e b() {
        return this.c;
    }

    @Override // defpackage.w9v
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u9v)) {
            return false;
        }
        u9v u9vVar = (u9v) obj;
        return this.a.equals(u9vVar.a) && Intrinsics.f(this.b, u9vVar.b) && this.c.equals(u9vVar.c) && Intrinsics.f(this.d, u9vVar.d) && this.e.equals(u9vVar.e) && this.f.equals(u9vVar.f) && Intrinsics.f(this.g, u9vVar.g) && this.h == u9vVar.h;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.d;
        return Boolean.hashCode(this.h) + fbu.a(fbu.a(fbu.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Park(uniqueId=", this.a, ", groupName=", this.b, ", photo=");
        sbW.append(this.c);
        sbW.append(", sightName=");
        sbW.append(this.d);
        sbW.append(", trailName=");
        rr4.B(sbW, this.e, ", trailSlug=", this.f, ", trailId=");
        sbW.append(this.g);
        sbW.append(", shouldShowSightsName=");
        sbW.append(this.h);
        sbW.append(")");
        return sbW.toString();
    }
}
