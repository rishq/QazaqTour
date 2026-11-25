package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v3m implements h4m {
    public final boolean b;
    public final av0 c;
    public final String d;
    public final double e;
    public final double f;

    public v3m(boolean z, av0 av0Var, String str, double d, double d2) {
        av0Var.getClass();
        this.b = z;
        this.c = av0Var;
        this.d = str;
        this.e = d;
        this.f = d2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0024  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v3m)) {
            return false;
        }
        v3m v3mVar = (v3m) obj;
        if (this.b != v3mVar.b || this.c != v3mVar.c) {
            return false;
        }
        String str = v3mVar.d;
        String str2 = this.d;
        if (str2 == null) {
            if (str == null) {
                zEquals = true;
            } else {
                zEquals = false;
            }
        } else if (str == null) {
            zEquals = false;
        } else {
            zEquals = str2.equals(str);
        }
        return zEquals && Double.compare(this.e, v3mVar.e) == 0 && Double.compare(this.f, v3mVar.f) == 0;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + (Boolean.hashCode(this.b) * 31)) * 31;
        String str = this.d;
        return Double.hashCode(this.f) + jg3.a(this.e, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        String str = this.d;
        String strB = str == null ? "null" : d6e.B("AnalyticsSourceId(value=", str, ")");
        StringBuilder sb = new StringBuilder("MapPointTapped(isOnline=");
        sb.append(this.b);
        sb.append(", pointType=");
        sb.append(this.c);
        sb.append(", sourceId=");
        sb.append(strB);
        sb.append(", lat=");
        sb.append(this.e);
        return coi.l(sb, ", lng=", this.f, ")");
    }
}
