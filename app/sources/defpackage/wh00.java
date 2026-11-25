package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wh00 {
    public final String a;
    public final isb b;
    public final xh00 c;

    public wh00(String str, isb isbVar, xh00 xh00Var) {
        xh00Var.getClass();
        this.a = str;
        this.b = isbVar;
        this.c = xh00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wh00)) {
            return false;
        }
        wh00 wh00Var = (wh00) obj;
        return this.a.equals(wh00Var.a) && this.b.equals(wh00Var.b) && this.c == wh00Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TrailRecommendationResult(title=" + this.a + ", trail=" + this.b + ", recommendedType=" + this.c + ")";
    }
}
