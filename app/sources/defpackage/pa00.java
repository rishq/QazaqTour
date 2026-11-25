package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pa00 implements qa00 {
    public final ta00 a;
    public final boolean b;
    public final boolean c;
    public final long d;

    public pa00(ta00 ta00Var, boolean z, boolean z2, long j) {
        ta00Var.getClass();
        this.a = ta00Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pa00)) {
            return false;
        }
        pa00 pa00Var = (pa00) obj;
        return this.a == pa00Var.a && this.b == pa00Var.b && this.c == pa00Var.c && v30.b(this.d, pa00Var.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "Visible(variant=" + this.a + ", showDontShowAgain=" + this.b + ", hasFeatureAccess=" + this.c + ", trailId=" + v30.d(this.d) + ")";
    }
}
