package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n77 implements o77 {
    public final h40 a;
    public final tfg b;
    public final boolean c;
    public final boolean d;

    public n77(h40 h40Var, tfg tfgVar, boolean z, boolean z2) {
        this.a = h40Var;
        this.b = tfgVar;
        this.c = z;
        this.d = z2;
    }

    public static n77 a(n77 n77Var, boolean z, int i) {
        h40 h40Var = n77Var.a;
        tfg tfgVar = n77Var.b;
        if ((i & 4) != 0) {
            z = n77Var.c;
        }
        boolean z2 = (i & 8) != 0 ? n77Var.d : true;
        n77Var.getClass();
        return new n77(h40Var, tfgVar, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n77)) {
            return false;
        }
        n77 n77Var = (n77) obj;
        return this.a.equals(n77Var.a) && this.b.equals(n77Var.b) && this.c == n77Var.c && this.d == n77Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(fbu.b(this.a.hashCode() * 31, 31, this.b.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(identity=");
        sb.append(this.a);
        sb.append(", sections=");
        sb.append(this.b);
        sb.append(", showOnlyOnline=");
        return rr4.m(", refreshing=", ")", sb, this.c, this.d);
    }
}
