package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dnp implements jnp {
    public final gnp a;
    public final String b;
    public final String c;

    public dnp(String str, String str2) {
        gnp gnpVar = gnp.HoursSummary;
        gnpVar.getClass();
        this.a = gnpVar;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dnp)) {
            return false;
        }
        dnp dnpVar = (dnp) obj;
        return this.a == dnpVar.a && this.b.equals(dnpVar.b) && this.c.equals(dnpVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        String strS = tsi.S(this.b);
        String strS2 = ml6.S(this.c);
        StringBuilder sb = new StringBuilder("HoursSummary(sectionType=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(strS);
        sb.append(", description=");
        return u.p(sb, strS2, ")");
    }
}
