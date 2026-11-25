package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e6d {
    public final ixu a;
    public final ixu b;
    public final double c;

    public e6d(ixu ixuVar, ixu ixuVar2, double d) {
        this.a = ixuVar;
        this.b = ixuVar2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e6d)) {
            return false;
        }
        e6d e6dVar = (e6d) obj;
        return this.a.equals(e6dVar.a) && this.b.equals(e6dVar.b) && qt8.b(this.c, e6dVar.c);
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String strC = qt8.c(this.c);
        StringBuilder sb = new StringBuilder("FlagPosition(pin=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", roll=");
        return u.p(sb, strC, ")");
    }
}
