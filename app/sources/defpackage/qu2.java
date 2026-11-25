package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qu2 extends rut {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;

    public qu2(String str, String str2, String str3, String str4, long j) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
    }

    @Override // defpackage.rut
    public final String b() {
        return this.c;
    }

    @Override // defpackage.rut
    public final String c() {
        return this.d;
    }

    @Override // defpackage.rut
    public final String d() {
        return this.a;
    }

    @Override // defpackage.rut
    public final long e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rut) {
            qu2 qu2Var = (qu2) ((rut) obj);
            if (this.a.equals(qu2Var.a) && this.b.equals(qu2Var.b) && this.c.equals(qu2Var.c) && this.d.equals(qu2Var.d) && this.e == qu2Var.e) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.rut
    public final String f() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        long j = this.e;
        return ((int) ((j >>> 32) ^ j)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutId=");
        sb.append(this.a);
        sb.append(", variantId=");
        sb.append(this.b);
        sb.append(", parameterKey=");
        sb.append(this.c);
        sb.append(", parameterValue=");
        sb.append(this.d);
        sb.append(", templateVersion=");
        return d6e.r(sb, "}", this.e);
    }
}
