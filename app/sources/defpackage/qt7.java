package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qt7 implements st7 {
    public final apy a;
    public final apy b;
    public final char c;

    public qt7(apy apyVar, apy apyVar2, char c) {
        this.a = apyVar;
        this.b = apyVar2;
        this.c = c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qt7)) {
            return false;
        }
        qt7 qt7Var = (qt7) obj;
        return this.a.equals(qt7Var.a) && this.b.equals(qt7Var.b) && this.c == qt7Var.c;
    }

    public final int hashCode() {
        return Character.hashCode(this.c) + cy3.b(this.a.a.hashCode() * 31, 31, this.b.a);
    }

    public final String toString() {
        return "SeparatedStat(firstStat=" + this.a + ", secondStat=" + this.b + ", separator=" + this.c + ")";
    }
}
