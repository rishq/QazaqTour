package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class srx {
    public final float a;
    public final apy b;
    public final apy c;
    public final apy d;
    public final rrx e;
    public final apy f;
    public final boolean g;

    public srx(float f, apy apyVar, apy apyVar2, apy apyVar3, rrx rrxVar, apy apyVar4, boolean z) {
        rrxVar.getClass();
        this.a = f;
        this.b = apyVar;
        this.c = apyVar2;
        this.d = apyVar3;
        this.e = rrxVar;
        this.f = apyVar4;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof srx)) {
            return false;
        }
        srx srxVar = (srx) obj;
        return Float.compare(this.a, srxVar.a) == 0 && this.b.equals(srxVar.b) && this.c.equals(srxVar.c) && this.d.equals(srxVar.d) && this.e == srxVar.e && this.f.equals(srxVar.f) && this.g == srxVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + cy3.b((this.e.hashCode() + cy3.b(cy3.b(cy3.b(Float.hashCode(this.a) * 31, 31, this.b.a), 31, this.c.a), 31, this.d.a)) * 31, 31, this.f.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SunAndMoonViewState(sunPercent=");
        sb.append(this.a);
        sb.append(", sunrise=");
        sb.append(this.b);
        sb.append(", sunset=");
        sb.append(this.c);
        sb.append(", daylightDescription=");
        sb.append(this.d);
        sb.append(", moonPhase=");
        sb.append(this.e);
        sb.append(", moonPhaseDescription=");
        sb.append(this.f);
        sb.append(", showSunArc=");
        return u.m(")", sb, this.g);
    }
}
