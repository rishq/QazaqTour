package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s48 {
    public final apy a;
    public final uoy b;
    public final uoy c;
    public final t48 d;
    public final boolean e;

    public s48(apy apyVar, uoy uoyVar, uoy uoyVar2, t48 t48Var, boolean z) {
        this.a = apyVar;
        this.b = uoyVar;
        this.c = uoyVar2;
        this.d = t48Var;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s48)) {
            return false;
        }
        s48 s48Var = (s48) obj;
        return this.a.equals(s48Var.a) && this.b.equals(s48Var.b) && this.c.equals(s48Var.c) && this.d.equals(s48Var.d) && this.e == s48Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Day(date=");
        sb.append(this.a);
        sb.append(", low=");
        sb.append(this.b);
        sb.append(", high=");
        sb.append(this.c);
        sb.append(", gradientViewState=");
        sb.append(this.d);
        sb.append(", isTodayRow=");
        return u.m(")", sb, this.e);
    }
}
