package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xkt {
    public final boolean a;
    public final boolean b;
    public final omt c;

    public xkt(boolean z, boolean z2, omt omtVar) {
        omtVar.getClass();
        this.a = z;
        this.b = z2;
        this.c = omtVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xkt)) {
            return false;
        }
        xkt xktVar = (xkt) obj;
        return this.a == xktVar.a && this.b == xktVar.b && this.c == xktVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("ReviewItemConfig(hideTranslation=", this.a, ", hideRelatedTrail=", this.b, ", reviewListHost=");
        sbE.append(this.c);
        sbE.append(")");
        return sbE.toString();
    }
}
