package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ysf implements zsf {
    public final tfg a;
    public final tfg b;
    public final boolean c;
    public final boolean d;

    public ysf(tfg tfgVar, tfg tfgVar2, boolean z, boolean z2) {
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = z;
        this.d = z2;
    }

    public static ysf a(ysf ysfVar, boolean z) {
        return new ysf(ysfVar.a, ysfVar.b, ysfVar.c, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ysf)) {
            return false;
        }
        ysf ysfVar = (ysf) obj;
        return this.a.equals(ysfVar.a) && this.b.equals(ysfVar.b) && this.c == ysfVar.c && this.d == ysfVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(fbu.b(this.a.b.hashCode() * 31, 31, this.b.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(upcoming=");
        sb.append(this.a);
        sb.append(", past=");
        sb.append(this.b);
        sb.append(", hasNextPage=");
        return rr4.m(", isLoadingMore=", ")", sb, this.c, this.d);
    }
}
