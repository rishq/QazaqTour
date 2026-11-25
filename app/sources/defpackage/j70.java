package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j70 {
    public final int a;
    public final String b;
    public final boolean c;
    public final String d;

    public j70(int i, boolean z, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j70)) {
            return false;
        }
        j70 j70Var = (j70) obj;
        return this.a == j70Var.a && this.b.equals(j70Var.b) && this.c == j70Var.c && this.d.equals(j70Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.b(fbu.a(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        String strH = d6e.h(this.a, "DataDetailLevel(level=", ")");
        String strB = d6e.B("DateTimeString(timestamp=", this.b, ")");
        return rr4.r(rr4.w("Metadata(detailLevel=", strH, ", retrievedAt=", strB, ", shouldHideSummary="), rr4.n("HideSummary(shouldHideSummary=", ")", this.c), ", status=", d6e.B("TrailAPIStatus(status=", this.d, ")"), ")");
    }
}
