package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uv00 {
    public final y60 a;
    public final String b;
    public final String c;
    public final String d;
    public final double e;
    public final sf9 f;
    public final String g;
    public final cpy h;
    public final String i;
    public final cpy j;
    public final tfg k;
    public final String l;
    public final String m;

    public uv00(y60 y60Var, String str, String str2, String str3, double d, sf9 sf9Var, String str4, cpy cpyVar, String str5, cpy cpyVar2, tfg tfgVar, String str6, String str7) {
        y60Var.getClass();
        sf9Var.getClass();
        this.a = y60Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = d;
        this.f = sf9Var;
        this.g = str4;
        this.h = cpyVar;
        this.i = str5;
        this.j = cpyVar2;
        this.k = tfgVar;
        this.l = str6;
        this.m = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uv00)) {
            return false;
        }
        uv00 uv00Var = (uv00) obj;
        return Intrinsics.f(this.a, uv00Var.a) && this.b.equals(uv00Var.b) && this.c.equals(uv00Var.c) && this.d.equals(uv00Var.d) && Double.compare(this.e, uv00Var.e) == 0 && this.f == uv00Var.f && this.g.equals(uv00Var.g) && this.h.equals(uv00Var.h) && this.i.equals(uv00Var.i) && Intrinsics.f(this.j, uv00Var.j) && this.k.equals(uv00Var.k) && Intrinsics.f(this.l, uv00Var.l) && Intrinsics.f(this.m, uv00Var.m);
    }

    public final int hashCode() {
        int iA = fbu.a(rr4.b(this.h, fbu.a((this.f.hashCode() + jg3.a(this.e, fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31)) * 31, 31, this.g), 31), 31, this.i);
        cpy cpyVar = this.j;
        int iB = fbu.b((iA + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31, this.k.b);
        String str = this.l;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.m;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TripAssistantResultTrailViewState(identity=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", url=");
        rr4.B(sb, this.c, ", location=", this.d, ", rating=");
        sb.append(this.e);
        sb.append(", difficultyIcon=");
        sb.append(this.f);
        sb.append(", routeType=");
        sb.append(this.g);
        sb.append(", distanceText=");
        sb.append(this.h);
        sb.append(", elevationGainText=");
        sb.append(this.i);
        sb.append(", durationText=");
        sb.append(this.j);
        sb.append(", features=");
        sb.append(this.k);
        sb.append(", profilePhotoUrl=");
        sb.append(this.l);
        return u.q(sb, ", curatedDescription=", this.m, ")");
    }
}
