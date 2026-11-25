package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class txk extends aij {
    public final boolean b;
    public final oyk c;
    public final long d;
    public final long e;
    public final boolean f;

    public txk(boolean z, oyk oykVar, long j, long j2, boolean z2) {
        oykVar.getClass();
        this.b = z;
        this.c = oykVar;
        this.d = j;
        this.e = j2;
        this.f = z2;
    }

    @Override // defpackage.aij
    public final sy0 L(cyk cykVar) {
        String str = cykVar.i;
        double d = cykVar.c;
        long j = cykVar.e;
        long j2 = cykVar.d;
        ed0 ed0Var = cykVar.o;
        boolean z = cykVar.g;
        boolean z2 = cykVar.k;
        long j3 = cykVar.h;
        String str2 = cykVar.a;
        String str3 = cykVar.b;
        return new oj(str, d, j, j2, ed0Var, z, this.b, this.c.getAnalyticsValue$memories_ui(), z2, j3, (this.e - this.d) / 1000, str2, str3, this.f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof txk)) {
            return false;
        }
        txk txkVar = (txk) obj;
        return this.b == txkVar.b && this.c == txkVar.c && this.d == txkVar.d && this.e == txkVar.e && this.f == txkVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + u.b(u.b((this.c.hashCode() + (Boolean.hashCode(this.b) * 31)) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityRecapEnd(isReplay=");
        sb.append(this.b);
        sb.append(", lastPageSeen=");
        sb.append(this.c);
        sb.append(", startTimestamp=");
        sb.append(this.d);
        u.B(this.e, ", endTimestamp=", ", viewedFullRecap=", sb);
        return u.m(")", sb, this.f);
    }
}
