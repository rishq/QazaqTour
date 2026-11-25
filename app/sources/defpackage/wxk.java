package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wxk extends aij {
    public final boolean b;

    public wxk(boolean z) {
        this.b = z;
    }

    @Override // defpackage.aij
    public final sy0 L(cyk cykVar) {
        String str = cykVar.i;
        double d = cykVar.c;
        long j = cykVar.e;
        long j2 = cykVar.d;
        ed0 ed0Var = cykVar.o;
        boolean z = cykVar.g;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j3 = cykVar.j;
        Double dValueOf = Double.valueOf(((jCurrentTimeMillis - j3) / 1000.0d) / 3600.0d);
        if (j3 <= -1) {
            dValueOf = null;
        }
        return new qj(str, d, j, j2, ed0Var, z, dValueOf != null ? dValueOf.doubleValue() : 0.0d, this.b, cykVar.k, cykVar.h, cykVar.a, cykVar.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wxk) && this.b == ((wxk) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return rr4.n("ActivityRecapStart(isReplay=", ")", this.b);
    }
}
