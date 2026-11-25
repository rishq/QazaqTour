package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qgp implements ehp {
    public final String a;
    public final jx b;
    public final int c;

    public qgp(String str, jx jxVar, int i) {
        this.a = str;
        this.b = jxVar;
        this.c = i;
        bhp bhpVar = bhp.Gallery;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qgp)) {
            return false;
        }
        qgp qgpVar = (qgp) obj;
        return this.a.equals(qgpVar.a) && this.b.equals(qgpVar.b) && this.c == qgpVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String strS = tsi.S(this.a);
        String strH = d6e.h(this.c, "AlertCount(value=", ")");
        StringBuilder sb = new StringBuilder("Alert(title=");
        sb.append(strS);
        sb.append(", banner=");
        sb.append(this.b);
        sb.append(", alertCount=");
        return u.p(sb, strH, ")");
    }
}
