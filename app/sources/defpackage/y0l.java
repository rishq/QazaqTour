package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y0l implements xj9 {
    public final vie a;
    public final double b;
    public final double c;

    public y0l(vie vieVar, double d, double d2) {
        vieVar.getClass();
        this.a = vieVar;
        this.b = d;
        this.c = d2;
    }

    @Override // defpackage.xj9
    public final double a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0l)) {
            return false;
        }
        y0l y0lVar = (y0l) obj;
        return Intrinsics.f(this.a, y0lVar.a) && n3l.g(this.b, y0lVar.b) && Double.compare(this.c, y0lVar.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + jg3.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        String strK = n3l.k(this.b);
        StringBuilder sb = new StringBuilder("Point(location=");
        sb.append(this.a);
        sb.append(", distanceFromStart=");
        sb.append(strK);
        sb.append(", gradePercent=");
        return d6e.f(this.c, ")", sb);
    }
}
