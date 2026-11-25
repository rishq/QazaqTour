package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f07 {
    public final cpy a;
    public final apy b;
    public final m17 c;

    public f07(cpy cpyVar, apy apyVar, m17 m17Var) {
        this.a = cpyVar;
        this.b = apyVar;
        this.c = m17Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f07)) {
            return false;
        }
        f07 f07Var = (f07) obj;
        return this.a.equals(f07Var.a) && this.b.equals(f07Var.b) && this.c.equals(f07Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + cy3.b(this.a.hashCode() * 31, 31, this.b.a);
    }

    public final String toString() {
        return "CueSheetCue(distanceFromStartFormatted=" + this.a + ", description=" + this.b + ", cueType=" + this.c + ")";
    }
}
