package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cb5 {
    public final bb5 a;
    public final bb5 b;
    public final bb5 c;
    public final bb5 d;

    public cb5(bb5 bb5Var, bb5 bb5Var2, bb5 bb5Var3, bb5 bb5Var4) {
        this.a = bb5Var;
        this.b = bb5Var2;
        this.c = bb5Var3;
        this.d = bb5Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cb5)) {
            return false;
        }
        cb5 cb5Var = (cb5) obj;
        return this.a.equals(cb5Var.a) && this.b.equals(cb5Var.b) && this.c.equals(cb5Var.c) && this.d.equals(cb5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DifficultyBreakdown(easy=" + this.a + ", moderate=" + this.b + ", hard=" + this.c + ", strenuous=" + this.d + ")";
    }
}
