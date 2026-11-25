package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yfr implements zfr {
    public final int a;

    public yfr(int i) {
        this.a = i;
    }

    @Override // defpackage.zfr
    public final Integer a() {
        return Integer.valueOf(this.a);
    }

    @Override // defpackage.zfr
    public final Integer b() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yfr) && this.a == ((yfr) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return d6e.h(this.a, "Year(year=", ")");
    }
}
