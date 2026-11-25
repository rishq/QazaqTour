package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b70 extends g70 {
    public final boolean c;
    public final String d;
    public final long e;
    public final int f;
    public final String g;

    public b70(String str, String str2, boolean z, int i, long j) {
        this.c = z;
        this.d = str;
        this.e = j;
        this.f = i;
        this.g = str2;
    }

    @Override // defpackage.g70
    public final String a() {
        return this.d;
    }

    @Override // defpackage.g70
    public final String b() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b70)) {
            return false;
        }
        b70 b70Var = (b70) obj;
        return this.c == b70Var.c && this.d.equals(b70Var.d) && cb60.y(this.e, b70Var.e) && this.f == b70Var.f && this.g.equals(b70Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + d6e.a(this.f, u.b(fbu.a(Boolean.hashCode(this.c) * 31, 31, this.d), 31, this.e), 31);
    }

    public final String toString() {
        String strQ = e250.Q(this.d);
        String strK = cb60.K(this.e);
        String strT = kf60.T(this.f);
        String strX = nh60.x(this.g);
        StringBuilder sb = new StringBuilder("Feature(isActive=");
        sb.append(this.c);
        sb.append(", name=");
        sb.append(strQ);
        sb.append(", rowId=");
        rr4.B(sb, strK, ", sortOrder=", strT, ", uid=");
        return u.p(sb, strX, ")");
    }
}
