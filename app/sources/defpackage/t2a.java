package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t2a implements x3f, xj9 {
    public final double a;
    public final double b;
    public final double c;
    public final vok d;
    public final lcw e;
    public final ohy f;
    public final float g;
    public final float h;
    public final v2y i;

    public t2a(double d, double d2, double d3, vok vokVar, lcw lcwVar, ohy ohyVar) {
        double dJ;
        float fH;
        vokVar.getClass();
        lcwVar.getClass();
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = vokVar;
        this.e = lcwVar;
        this.f = ohyVar;
        int[] iArr = s2a.a;
        int i = iArr[vokVar.ordinal()];
        if (i == 1) {
            dJ = n3l.j(d);
        } else {
            if (i != 2) {
                k530.a();
                throw null;
            }
            dJ = n3l.i(d);
        }
        this.g = (float) dJ;
        int i2 = iArr[vokVar.ordinal()];
        if (i2 == 1) {
            fH = (float) n3l.h(d2);
        } else {
            if (i2 != 2) {
                k530.a();
                throw null;
            }
            fH = (float) d2;
        }
        this.h = fH;
        this.i = myh.b(new p37(this, (byte) 17));
    }

    @Override // defpackage.xj9
    public final double a() {
        return this.a;
    }

    @Override // defpackage.x3f
    public final float b() {
        return this.g;
    }

    @Override // defpackage.x3f
    public final float c() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t2a)) {
            return false;
        }
        t2a t2aVar = (t2a) obj;
        return n3l.g(this.a, t2aVar.a) && n3l.g(this.b, t2aVar.b) && Double.compare(this.c, t2aVar.c) == 0 && this.d == t2aVar.d && Intrinsics.f(this.e, t2aVar.e) && Intrinsics.f(this.f, t2aVar.f);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31)) * 31)) * 31;
        ohy ohyVar = this.f;
        return iHashCode + (ohyVar == null ? 0 : ohyVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ElevationPoint(distanceFromStart=", n3l.k(this.a), ", elevation=", n3l.k(this.b), ", gradePercent=");
        sbW.append(this.c);
        sbW.append(", userMeasurementSystem=");
        sbW.append(this.d);
        sbW.append(", location=");
        sbW.append(this.e);
        sbW.append(", terrainTypeColor=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
