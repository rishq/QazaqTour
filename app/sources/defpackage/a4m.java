package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a4m implements h4m {
    public final yu0 b;
    public final av0 c;
    public final String d;

    public a4m(yu0 yu0Var, av0 av0Var, String str) {
        yu0Var.getClass();
        this.b = yu0Var;
        this.c = av0Var;
        this.d = str;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0024  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a4m)) {
            return false;
        }
        a4m a4mVar = (a4m) obj;
        if (this.b != a4mVar.b || this.c != a4mVar.c) {
            return false;
        }
        String str = a4mVar.d;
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
        return zEquals;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        av0 av0Var = this.c;
        int iHashCode2 = (iHashCode + (av0Var == null ? 0 : av0Var.hashCode())) * 31;
        String str = this.d;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String str = this.d;
        String strB = str == null ? "null" : d6e.B("AnalyticsSourceId(value=", str, ")");
        StringBuilder sb = new StringBuilder("NavigatorTapAnywhereMenuTapped(actionTaken=");
        sb.append(this.b);
        sb.append(", pointType=");
        sb.append(this.c);
        sb.append(", sourceId=");
        return u.p(sb, strB, ")");
    }
}
