package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hjp extends ijp {
    public final long j;
    public final String k;
    public final vie l;
    public final double m;
    public final boolean n;

    public hjp(long j, String str, vie vieVar, double d, boolean z) {
        super(j, str, vieVar, c9k.RegionalParkPin, d, z);
        this.j = j;
        this.k = str;
        this.l = vieVar;
        this.m = d;
        this.n = z;
    }

    @Override // defpackage.x8k
    public final vie b() {
        return this.l;
    }

    @Override // defpackage.ijp, defpackage.x8k
    public final long c() {
        return this.j;
    }

    @Override // defpackage.ijp, defpackage.x8k
    public final boolean e() {
        return this.n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hjp) {
            hjp hjpVar = (hjp) obj;
            if (n9g.a(this.j, hjpVar.j) && this.k.equals(hjpVar.k) && this.l.equals(hjpVar.l) && Double.compare(this.m, hjpVar.m) == 0 && this.n == hjpVar.n) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ijp
    public final String h() {
        return this.k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.n) + jg3.a(this.m, jwo.a(this.l, fbu.a(Long.hashCode(this.j) * 31, 31, this.k), 31), 31);
    }

    @Override // defpackage.ijp
    public final double i() {
        return this.m;
    }

    public final String toString() {
        String strB = n9g.b(this.j);
        String strR = s9j.R(this.m);
        StringBuilder sbW = rr4.w("Regional(id=", strB, ", name=", this.k, ", coordinate=");
        sbW.append(this.l);
        sbW.append(", popularity=");
        sbW.append(strR);
        sbW.append(", selected=");
        return u.m(")", sbW, this.n);
    }
}
