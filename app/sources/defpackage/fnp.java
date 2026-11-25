package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fnp implements jnp {
    public final gnp a;
    public final String b;
    public final String c;
    public final List d;
    public final String e;

    public fnp(String str, String str2, String str3, List list) {
        gnp gnpVar = gnp.PassFee;
        gnpVar.getClass();
        list.getClass();
        this.a = gnpVar;
        this.b = str;
        this.c = str2;
        this.d = list;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fnp)) {
            return false;
        }
        fnp fnpVar = (fnp) obj;
        return this.a == fnpVar.a && this.b.equals(fnpVar.b) && this.c.equals(fnpVar.c) && this.d.equals(fnpVar.d) && this.e.equals(fnpVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.b(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        String strS = tsi.S(this.b);
        String strS2 = ml6.S(this.c);
        String strB = d6e.B("Cost(value=", this.e, ")");
        StringBuilder sb = new StringBuilder("PassFee(sectionType=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(strS);
        sb.append(", description=");
        yjx.w(sb, strS2, ", links=", this.d, ", cost=");
        return u.p(sb, strB, ")");
    }
}
