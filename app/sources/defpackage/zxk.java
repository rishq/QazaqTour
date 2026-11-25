package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zxk extends aij {
    public final int b;
    public final oyk c;
    public final boolean d;

    public zxk(int i, oyk oykVar, boolean z) {
        this.b = i;
        this.c = oykVar;
        this.d = z;
    }

    @Override // defpackage.aij
    public final sy0 L(cyk cykVar) {
        ys0 ys0Var = cykVar.p;
        boolean z = cykVar.g;
        long j = this.b;
        long j2 = cykVar.h;
        String str = cykVar.a;
        String str2 = cykVar.b;
        oyk oykVar = this.c;
        return new yk(ys0Var, z, j, Boolean.valueOf(this.d), oykVar != null ? oykVar.getAnalyticsValue$memories_ui() : null, Long.valueOf(j2), str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zxk)) {
            return false;
        }
        zxk zxkVar = (zxk) obj;
        return this.b == zxkVar.b && this.c == zxkVar.c && this.d == zxkVar.d;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.b) * 31;
        oyk oykVar = this.c;
        return Boolean.hashCode(this.d) + ((iHashCode + (oykVar == null ? 0 : oykVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityShareModuleViewed(pageCount=");
        sb.append(this.b);
        sb.append(", lastPageSeen=");
        sb.append(this.c);
        sb.append(", petAssetAvailable=");
        return u.m(")", sb, this.d);
    }
}
