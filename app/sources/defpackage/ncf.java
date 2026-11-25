package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ncf {
    public final String a;
    public final double b;
    public final String c;
    public final double d;
    public final String e;
    public final int f;
    public final int g;
    public final ArrayList h;
    public final String i;
    public final long j;
    public final long k;

    public ncf(String str, double d, String str2, double d2, String str3, int i, int i2, ArrayList arrayList, String str4, long j, long j2) {
        this.a = str;
        this.b = d;
        this.c = str2;
        this.d = d2;
        this.e = str3;
        this.f = i;
        this.g = i2;
        this.h = arrayList;
        this.i = str4;
        this.j = j;
        this.k = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ncf)) {
            return false;
        }
        ncf ncfVar = (ncf) obj;
        return this.a.equals(ncfVar.a) && Double.compare(this.b, ncfVar.b) == 0 && this.c.equals(ncfVar.c) && Double.compare(this.d, ncfVar.d) == 0 && this.e.equals(ncfVar.e) && this.f == ncfVar.f && this.g == ncfVar.g && this.h.equals(ncfVar.h) && this.i.equals(ncfVar.i) && this.j == ncfVar.j && this.k == ncfVar.k;
    }

    public final int hashCode() {
        return Long.hashCode(this.k) + u.b(fbu.a(jwo.c(this.h, d6e.a(this.g, d6e.a(this.f, fbu.a(jg3.a(this.d, fbu.a(jg3.a(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31), 31, this.e), 31), 31), 31), 31, this.i), 31, this.j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GuideTrail(difficulty=");
        sb.append(this.a);
        sb.append(", elevationGain=");
        sb.append(this.b);
        cy3.s(sb, ", guideTrailOverview=", this.c, ", length=");
        sb.append(this.d);
        sb.append(", name=");
        sb.append(this.e);
        fbu.r(this.f, this.g, ", order=", ", photoCount=", sb);
        sb.append(", photos=");
        sb.append(this.h);
        sb.append(", slug=");
        sb.append(this.i);
        u.B(this.j, ", trailId=", ", mapId=", sb);
        return d6e.r(sb, ")", this.k);
    }
}
