package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xg4 implements zg4 {
    public final tfg a;
    public final boolean b;
    public final boolean c;

    public xg4(tfg tfgVar, boolean z, boolean z2) {
        this.a = tfgVar;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xg4)) {
            return false;
        }
        xg4 xg4Var = (xg4) obj;
        return this.a.equals(xg4Var.a) && this.b == xg4Var.b && this.c == xg4Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jg3.b(this.a.b.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Content(sections=");
        sb.append(this.a);
        sb.append(", showsNullState=");
        sb.append(this.b);
        sb.append(", showsClearRoute=");
        return u.m(")", sb, this.c);
    }
}
