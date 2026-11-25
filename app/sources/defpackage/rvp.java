package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rvp {
    public static final rvp d;
    public final qvp a;
    public final String b;
    public final tfg c;

    static {
        qvp qvpVar = qvp.Hide;
        mx8 mx8Var = mx8.a;
        d = new rvp(qvpVar, "", isg.G(new pvp("", bx8.I, new ovp(new apy(""), new apy("")), new apy(""))));
    }

    public rvp(qvp qvpVar, String str, tfg tfgVar) {
        qvpVar.getClass();
        this.a = qvpVar;
        this.b = str;
        this.c = tfgVar;
    }

    public static rvp a(rvp rvpVar, qvp qvpVar, String str, int i) {
        if ((i & 2) != 0) {
            str = rvpVar.b;
        }
        tfg tfgVar = rvpVar.c;
        rvpVar.getClass();
        qvpVar.getClass();
        return new rvp(qvpVar, str, tfgVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rvp)) {
            return false;
        }
        rvp rvpVar = (rvp) obj;
        return this.a == rvpVar.a && this.b.equals(rvpVar.b) && this.c.equals(rvpVar.c);
    }

    public final int hashCode() {
        return this.c.b.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "PeriodMenu(state=" + this.a + ", selectedId=" + nvp.a(this.b) + ", items=" + this.c + ")";
    }
}
