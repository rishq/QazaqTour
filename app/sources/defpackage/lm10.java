package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lm10 implements xm10, f5w {
    public final e5w a;
    public final bpy b;

    public lm10(e5w e5wVar, bpy bpyVar) {
        this.a = e5wVar;
        this.b = bpyVar;
    }

    @Override // defpackage.f5w
    public final cpy d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lm10)) {
            return false;
        }
        lm10 lm10Var = (lm10) obj;
        return this.a.equals(lm10Var.a) && this.b.equals(lm10Var.b);
    }

    @Override // defpackage.f5w
    public final tfg g() {
        return this.a.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.f5w
    public final nnx i() {
        return this.a.b;
    }

    public final String toString() {
        return "Timeline(trialTimeline=" + this.a + ", containerTitle=" + this.b + ")";
    }
}
