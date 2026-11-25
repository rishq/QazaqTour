package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xfr implements zfr {
    public final int a;
    public final int b;

    public xfr(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.zfr
    public final Integer a() {
        return Integer.valueOf(this.a);
    }

    @Override // defpackage.zfr
    public final Integer b() {
        return Integer.valueOf(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xfr)) {
            return false;
        }
        xfr xfrVar = (xfr) obj;
        return this.a == xfrVar.a && this.b == xfrVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return fbu.e(this.a, this.b, "Month(year=", ", month=", ")");
    }
}
