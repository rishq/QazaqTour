package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hnp implements jnp {
    public final gnp a;
    public final String b;
    public final List c;

    public hnp(String str, List list) {
        gnp gnpVar = gnp.TextBlock;
        gnpVar.getClass();
        list.getClass();
        this.a = gnpVar;
        this.b = str;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hnp)) {
            return false;
        }
        hnp hnpVar = (hnp) obj;
        return this.a == hnpVar.a && this.b.equals(hnpVar.b) && this.c.equals(hnpVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        String strS = ml6.S(this.b);
        StringBuilder sb = new StringBuilder("TextBlock(sectionType=");
        sb.append(this.a);
        sb.append(", description=");
        sb.append(strS);
        sb.append(", links=");
        return u.l(")", sb, this.c);
    }
}
